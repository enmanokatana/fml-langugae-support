package org.example.fmllanguagesupport.fml;
import com.intellij.lexer.FlexAdapter;
import com.intellij.lexer.Lexer;
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors;
import com.intellij.openapi.editor.colors.TextAttributesKey;
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase;
import com.intellij.psi.tree.IElementType;
import org.jetbrains.annotations.NotNull;

import static com.intellij.openapi.editor.colors.TextAttributesKey.createTextAttributesKey;

public class FMLSyntaxHighlighter extends SyntaxHighlighterBase {

    public static final TextAttributesKey KEYWORD =
            createTextAttributesKey("FML_KEYWORD", DefaultLanguageHighlighterColors.KEYWORD);

    public static final TextAttributesKey TYPE_KEYWORD =
            createTextAttributesKey("FML_TYPE_KEYWORD", DefaultLanguageHighlighterColors.KEYWORD);

    public static final TextAttributesKey COMMAND_KEYWORD =
            createTextAttributesKey("FML_COMMAND_KEYWORD", DefaultLanguageHighlighterColors.KEYWORD);

    public static final TextAttributesKey STRING =
            createTextAttributesKey("FML_STRING", DefaultLanguageHighlighterColors.STRING);

    public static final TextAttributesKey CHAR =
            createTextAttributesKey("FML_CHAR", DefaultLanguageHighlighterColors.STRING);

    public static final TextAttributesKey NUMBER =
            createTextAttributesKey("FML_NUMBER", DefaultLanguageHighlighterColors.NUMBER);

    public static final TextAttributesKey BOOLEAN =
            createTextAttributesKey("FML_BOOLEAN", DefaultLanguageHighlighterColors.KEYWORD);

    public static final TextAttributesKey NULL =
            createTextAttributesKey("FML_NULL", DefaultLanguageHighlighterColors.KEYWORD);

    public static final TextAttributesKey COMMENT =
            createTextAttributesKey("FML_COMMENT", DefaultLanguageHighlighterColors.LINE_COMMENT);

    public static final TextAttributesKey DOC_COMMENT =
            createTextAttributesKey("FML_DOC_COMMENT", DefaultLanguageHighlighterColors.DOC_COMMENT);

    public static final TextAttributesKey IDENTIFIER =
            createTextAttributesKey("FML_IDENTIFIER", DefaultLanguageHighlighterColors.IDENTIFIER);

    public static final TextAttributesKey UPPER_IDENTIFIER =
            createTextAttributesKey("FML_UPPER_IDENTIFIER", DefaultLanguageHighlighterColors.CLASS_NAME);

    public static final TextAttributesKey CONSTANT_IDENTIFIER =
            createTextAttributesKey("FML_CONSTANT_IDENTIFIER", DefaultLanguageHighlighterColors.CONSTANT);

    public static final TextAttributesKey OPERATOR =
            createTextAttributesKey("FML_OPERATOR", DefaultLanguageHighlighterColors.OPERATION_SIGN);

    public static final TextAttributesKey SEPARATOR =
            createTextAttributesKey("FML_SEPARATOR", DefaultLanguageHighlighterColors.PARENTHESES);

    public static final TextAttributesKey BAD_CHARACTER =
            createTextAttributesKey("FML_BAD_CHARACTER", DefaultLanguageHighlighterColors.INVALID_STRING_ESCAPE);
    public static final TextAttributesKey BRACE =
            createTextAttributesKey("FML_BRACE", DefaultLanguageHighlighterColors.BRACES);

    public static final TextAttributesKey BRACKET =
            createTextAttributesKey("FML_BRACKET", DefaultLanguageHighlighterColors.BRACKETS);

    public static final TextAttributesKey PAREN =
            createTextAttributesKey("FML_PAREN", DefaultLanguageHighlighterColors.PARENTHESES);

    private static final TextAttributesKey[] BRACE_KEYS = new TextAttributesKey[]{BRACE};
    private static final TextAttributesKey[] BRACKET_KEYS = new TextAttributesKey[]{BRACKET};
    private static final TextAttributesKey[] PAREN_KEYS = new TextAttributesKey[]{PAREN};
    private static final TextAttributesKey[] BAD_CHAR_KEYS = new TextAttributesKey[]{BAD_CHARACTER};
    private static final TextAttributesKey[] KEYWORD_KEYS = new TextAttributesKey[]{KEYWORD};
    private static final TextAttributesKey[] TYPE_KEYWORD_KEYS = new TextAttributesKey[]{TYPE_KEYWORD};
    private static final TextAttributesKey[] COMMAND_KEYWORD_KEYS = new TextAttributesKey[]{COMMAND_KEYWORD};
    private static final TextAttributesKey[] STRING_KEYS = new TextAttributesKey[]{STRING};
    private static final TextAttributesKey[] CHAR_KEYS = new TextAttributesKey[]{CHAR};
    private static final TextAttributesKey[] NUMBER_KEYS = new TextAttributesKey[]{NUMBER};
    private static final TextAttributesKey[] BOOLEAN_KEYS = new TextAttributesKey[]{BOOLEAN};
    private static final TextAttributesKey[] NULL_KEYS = new TextAttributesKey[]{NULL};
    private static final TextAttributesKey[] COMMENT_KEYS = new TextAttributesKey[]{COMMENT};
    private static final TextAttributesKey[] DOC_COMMENT_KEYS = new TextAttributesKey[]{DOC_COMMENT};
    private static final TextAttributesKey[] IDENTIFIER_KEYS = new TextAttributesKey[]{IDENTIFIER};
    private static final TextAttributesKey[] UPPER_IDENTIFIER_KEYS = new TextAttributesKey[]{UPPER_IDENTIFIER};
    private static final TextAttributesKey[] CONSTANT_IDENTIFIER_KEYS = new TextAttributesKey[]{CONSTANT_IDENTIFIER};
    private static final TextAttributesKey[] OPERATOR_KEYS = new TextAttributesKey[]{OPERATOR};
    private static final TextAttributesKey[] SEPARATOR_KEYS = new TextAttributesKey[]{SEPARATOR};
    private static final TextAttributesKey[] EMPTY_KEYS = new TextAttributesKey[0];

    @NotNull
    @Override
    public Lexer getHighlightingLexer() {
        return new FlexAdapter(new FMLLexer(null));
    }

    @NotNull
    @Override
    public TextAttributesKey[] getTokenHighlights(IElementType tokenType) {
        if (tokenType.equals(FMLTokenTypes.KEYWORD)) {
            return KEYWORD_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.TYPE_KEYWORD)) {
            return TYPE_KEYWORD_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.COMMAND_KEYWORD)) {
            return COMMAND_KEYWORD_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.STRING)) {
            return STRING_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.CHAR)) {
            return CHAR_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.NUMBER)) {
            return NUMBER_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.BOOLEAN)) {
            return BOOLEAN_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.NULL)) {
            return NULL_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.COMMENT)) {
            return COMMENT_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.DOC_COMMENT)) {
            return DOC_COMMENT_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.IDENTIFIER)) {
            return IDENTIFIER_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.UPPER_IDENTIFIER)) {
            return UPPER_IDENTIFIER_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.CONSTANT_IDENTIFIER)) {
            return CONSTANT_IDENTIFIER_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.OPERATOR)) {
            return OPERATOR_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.SEPARATOR)) {
            return SEPARATOR_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.BAD_CHARACTER)) {
            return BAD_CHAR_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.LBRACE) || tokenType.equals(FMLTokenTypes.RBRACE)) {
            return BRACE_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.LBRACKET) || tokenType.equals(FMLTokenTypes.RBRACKET)) {
            return BRACKET_KEYS;
        } else if (tokenType.equals(FMLTokenTypes.LPAREN) || tokenType.equals(FMLTokenTypes.RPAREN)) {
            return PAREN_KEYS;
        }else {
            return EMPTY_KEYS;
        }
    }
}