package org.example.fmllanguagesupport.fml;


import com.intellij.codeInsight.completion.*;
import com.intellij.codeInsight.lookup.LookupElementBuilder;
import com.intellij.patterns.PlatformPatterns;
import com.intellij.util.ProcessingContext;
import org.jetbrains.annotations.NotNull;

public class FMLCompletionContributor extends CompletionContributor {

    public FMLCompletionContributor() {
        extend(CompletionType.BASIC,
                PlatformPatterns.psiElement(),
                new CompletionProvider<CompletionParameters>() {
                    @Override
                    protected void addCompletions(@NotNull CompletionParameters parameters,
                                                  @NotNull ProcessingContext context,
                                                  @NotNull CompletionResultSet result) {

                        addKeyword(result, "model", "Define a new model");
                        addKeyword(result, "concept", "Define a new concept");
                        addKeyword(result, "abstract", "Make element abstract");
                        addKeyword(result, "public", "Public visibility");
                        addKeyword(result, "private", "Private visibility");
                        addKeyword(result, "protected", "Protected visibility");
                        addKeyword(result, "extends", "Extend another type");
                        addKeyword(result, "create", "Create action");
                        addKeyword(result, "delete", "Delete action");
                        addKeyword(result, "get", "Getter method");
                        addKeyword(result, "set", "Setter method");
                        addKeyword(result, "import", "Import statement");
                        addKeyword(result, "namespace", "Define namespace");
                        addKeyword(result, "use", "Use technology adapter");
                        addKeyword(result, "enum", "Enumeration type");
                        addKeyword(result, "event", "Event declaration");
                        addKeyword(result, "listen", "Listen to event");
                        addKeyword(result, "fire", "Fire an event");
                        addKeyword(result, "log", "Log expression");
                        addKeyword(result, "assert", "Assertion");
                        addKeyword(result, "if", "Conditional statement");
                        addKeyword(result, "else", "Else clause");
                        addKeyword(result, "for", "For loop");
                        addKeyword(result, "while", "While loop");
                        addKeyword(result, "do", "Do-while loop");
                        addKeyword(result, "return", "Return statement");
                        addKeyword(result, "new", "Create new instance");
                        addKeyword(result, "select", "Select action");
                        addKeyword(result, "where", "Where clause");
                        addKeyword(result, "from", "From clause");
                        addKeyword(result, "with", "With clause");
                        addKeyword(result, "as", "Alias keyword");
                        addKeyword(result, "in", "In keyword");
                        addKeyword(result, "instanceof", "Instance check");
                        addKeyword(result, "super", "Super reference");
                        addKeyword(result, "required", "Required parameter");
                        addKeyword(result, "unique", "Unique constraint");
                        addKeyword(result, "default", "Default value");
                        addKeyword(result, "typedef", "Type definition");
                        addKeyword(result, "inside", "Inside clause");
                        addKeyword(result, "using", "Using clause");
                        addKeyword(result, "values", "Values keyword");
                        addKeyword(result, "match", "Match action");
                        addKeyword(result, "begin", "Begin block");
                        addKeyword(result, "end", "End block");
                        addKeyword(result, "then", "Then clause");
                        addKeyword(result, "action", "Action definition");
                        addKeyword(result, "connect", "Connect action");
                        addKeyword(result, "notify", "Notify action");
                        addKeyword(result, "onfailure", "On failure handler");

                        addTypeKeyword(result, "int", "Integer type");
                        addTypeKeyword(result, "long", "Long integer type");
                        addTypeKeyword(result, "short", "Short integer type");
                        addTypeKeyword(result, "byte", "Byte type");
                        addTypeKeyword(result, "float", "Float type");
                        addTypeKeyword(result, "double", "Double type");
                        addTypeKeyword(result, "boolean", "Boolean type");
                        addTypeKeyword(result, "char", "Character type");
                        addTypeKeyword(result, "void", "Void type");

                        addLiteral(result, "true", "Boolean true");
                        addLiteral(result, "false", "Boolean false");
                        addLiteral(result, "null", "Null value");
                    }
                }
        );
    }


    private void addKeyword(CompletionResultSet result, String keyword, String description) {
        result.addElement(LookupElementBuilder.create(keyword)
                .withTypeText(description)
                .withBoldness(true)
                .withIcon(null));
    }

    private void addTypeKeyword(CompletionResultSet result, String type, String description) {
        result.addElement(LookupElementBuilder.create(type)
                .withTypeText(description)
                .withBoldness(true));
    }

    private void addLiteral(CompletionResultSet result, String literal, String description) {
        result.addElement(LookupElementBuilder.create(literal)
                .withTypeText(description));
    }
}