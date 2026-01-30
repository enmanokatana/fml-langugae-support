package org.example.fmllanguagesupport.fml;

import com.intellij.psi.TokenType;
import com.intellij.psi.tree.IElementType;
import org.example.fmllanguagesupport.fml.psi.FMLTokenType;

public interface FMLTokenTypes {
    IElementType BAD_CHARACTER = TokenType.BAD_CHARACTER;
    IElementType WHITE_SPACE = TokenType.WHITE_SPACE;

    // Keywords
    IElementType KEYWORD = new FMLTokenType("KEYWORD");
    IElementType TYPE_KEYWORD = new FMLTokenType("TYPE_KEYWORD");
    IElementType COMMAND_KEYWORD = new FMLTokenType("COMMAND_KEYWORD");

    // Literals
    IElementType STRING = new FMLTokenType("STRING");
    IElementType CHAR = new FMLTokenType("CHAR");
    IElementType NUMBER = new FMLTokenType("NUMBER");
    IElementType BOOLEAN = new FMLTokenType("BOOLEAN");
    IElementType NULL = new FMLTokenType("NULL");

    // Identifiers
    IElementType IDENTIFIER = new FMLTokenType("IDENTIFIER");
    IElementType UPPER_IDENTIFIER = new FMLTokenType("UPPER_IDENTIFIER");
    IElementType CONSTANT_IDENTIFIER = new FMLTokenType("CONSTANT_IDENTIFIER");

    // Comments
    IElementType COMMENT = new FMLTokenType("COMMENT");
    IElementType DOC_COMMENT = new FMLTokenType("DOC_COMMENT");

    // Operators and Separators
    IElementType OPERATOR = new FMLTokenType("OPERATOR");
    IElementType SEPARATOR = new FMLTokenType("SEPARATOR");

    // Braces and Brackets
    IElementType LBRACE = new FMLTokenType("LBRACE");
    IElementType RBRACE = new FMLTokenType("RBRACE");
    IElementType LPAREN = new FMLTokenType("LPAREN");
    IElementType RPAREN = new FMLTokenType("RPAREN");
    IElementType LBRACKET = new FMLTokenType("LBRACKET");
    IElementType RBRACKET = new FMLTokenType("RBRACKET");
}