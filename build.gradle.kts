plugins {
    id("java")
    id("org.jetbrains.kotlin.jvm") version "1.9.24"
    id("org.jetbrains.intellij") version "1.17.3"
    id("org.jetbrains.grammarkit") version "2022.3.2.2"
}

group = "org.example"
version = "1.0.0"

repositories {
    mavenCentral()
}

intellij {
    version.set("2023.2.6")
    type.set("IC")
    plugins.set(listOf())
}

tasks {
    // Set JVM compatibility
    withType<JavaCompile> {
        sourceCompatibility = "17"
        targetCompatibility = "17"
    }

    withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
        kotlinOptions.jvmTarget = "17"
    }

    // Generate Lexer
    generateLexer {
        sourceFile.set(file("src/main/java/org/example/fmllanguagesupport/fml/FML.flex"))
        targetOutputDir.set(file("src/main/gen/org/example/fmllanguagesupport/fml"))
        purgeOldFiles.set(true)
    }

    // Generate Parser
    generateParser {
        sourceFile.set(file("src/main/grammar/FML.bnf"))
        targetRootOutputDir.set(file("src/main/gen"))
        pathToParser.set("/org/example/fmllanguagesupport/fml/parser/FMLParser.java")
        pathToPsiRoot.set("/org/example/fmllanguagesupport/fml/psi")
        purgeOldFiles.set(true)
        dependsOn(generateLexer)
    }

    // ✅ Separate task to fix token types (configuration cache safe)
    register("fixTokenTypes") {
        dependsOn(generateParser)

        doLast {
            val fmlTypesFile = file("src/main/gen/org/example/fmllanguagesupport/fml/psi/FMLTypes.java")

            if (!fmlTypesFile.exists()) {
                println("⚠️ FMLTypes.java not found - skipping token fix")
                return@doLast
            }

            println("🔧 Fixing token types in FMLTypes.java...")

            var content = fmlTypesFile.readText()

            // Add import if not present
            if (!content.contains("import org.example.fmllanguagesupport.fml.FMLTokenTypes;")) {
                content = content.replace(
                    "import org.example.fmllanguagesupport.fml.psi.impl.*;",
                    """import org.example.fmllanguagesupport.fml.psi.impl.*;
import org.example.fmllanguagesupport.fml.FMLTokenTypes;"""
                )
            }

            // Replace ALL generated token type definitions
            val tokenPattern = """IElementType\s+(\w+)\s*=\s*new\s+FMLTokenType\("(\w+)"\);""".toRegex()
            content = content.replace(tokenPattern) { matchResult ->
                val tokenName = matchResult.groupValues[1]

                // Known token types from FMLTokenTypes
                val knownTokens = setOf(
                    "IDENTIFIER", "UPPER_IDENTIFIER", "CONSTANT_IDENTIFIER",
                    "KEYWORD", "TYPE_KEYWORD", "COMMAND_KEYWORD",
                    "STRING", "CHAR", "NUMBER", "BOOLEAN", "NULL",
                    "COMMENT", "DOC_COMMENT", "OPERATOR", "SEPARATOR",
                    "LPAREN", "RPAREN", "LBRACE", "RBRACE", "LBRACKET", "RBRACKET",
                    "WHITE_SPACE", "BAD_CHARACTER"
                )

                if (knownTokens.contains(tokenName)) {
                    "IElementType $tokenName = FMLTokenTypes.$tokenName;"
                } else {
                    matchResult.value // Keep element types as-is
                }
            }

            fmlTypesFile.writeText(content)
            println("✅ Token types fixed!")
        }
    }

    // Make compileJava depend on fixTokenTypes
    compileJava {
        dependsOn("fixTokenTypes")
    }

    patchPluginXml {
        sinceBuild.set("232")
        untilBuild.set("242.*")
    }

    signPlugin {
        certificateChain.set(System.getenv("CERTIFICATE_CHAIN"))
        privateKey.set(System.getenv("PRIVATE_KEY"))
        password.set(System.getenv("PRIVATE_KEY_PASSWORD"))
    }

    publishPlugin {
        token.set(System.getenv("PUBLISH_TOKEN") ?: project.findProperty("publishToken") as String? ?: "")
    }

    buildSearchableOptions {
        enabled = true
    }
}

sourceSets {
    main {
        java {
            srcDirs("src/main/java", "src/main/gen")
        }
    }
}