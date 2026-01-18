# FML Language Support for IntelliJ IDEA

Complete IDE support for Flexo Modeling Language (FML) with intelligent editing features.

## Features

-  **Syntax Highlighting** - Beautiful color-coded syntax
-  **Smart Code Completion** - Auto-complete for keywords and constructs
-  **Live Templates** - Quick snippets (type `model` + Tab)
-  **Structure View** - Navigate models, concepts, and more
-  **Code Folding** - Collapse/expand code blocks
-  **Brace Matching** - Highlight matching brackets
-  **Smart Commenting** - Toggle comments with Ctrl+/

## Installation

### From JetBrains Marketplace

1. Open IntelliJ IDEA
2. Go to **Settings → Plugins**
3. Search for **"FML Language Support"**
4. Click **Install**
5. Restart IDE

### Manual Installation

1. Download the latest release from [Releases](https://github.com/enmanokatana/fml-language-support/releases)
2. In IntelliJ: **Settings → Plugins → ⚙️ → Install Plugin from Disk**
3. Select the downloaded `.zip` file
4. Restart IDE

## Quick Start

1. Create a new file with `.fml` extension
2. Start typing FML code - syntax highlighting activates automatically
3. Type `model` and press **Tab** to insert a model template
4. Press **Alt+7** to open Structure View
5. Use **Ctrl+/** to toggle comments

## Example
```fml
model MyModel {
    public concept Person {
        private String name;
        private int age;
        
        public create::initialize() {
            log "Person created";
        }
    }
    
    enum Status {
        ACTIVE,
        INACTIVE
    }
}
```

## Live Templates

Type these and press **Tab**:

- `model` - Model template
- `concept` - Concept template
- `create` - Constructor template
- `prop` - Property declaration
- `method` - Method template
- `enum` - Enumeration template

## Requirements

- IntelliJ IDEA 2023.2 or later
- Compatible with Community and Ultimate editions


## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Support

- [Report Issues](https://github.com/enmanokatana/fml-language-support/issues)
- [Documentation](https://github.com/enmanokatana/fml-language-support/wiki)

## Changelog

### 1.0.0 (2026-01-17)
- Initial release
- Syntax highlighting
- Code completion
- Live templates
- Structure view
- Code folding

