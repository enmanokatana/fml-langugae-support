package org.example.fmllanguagesupport.fml;

import com.intellij.lexer.FlexLexer;
import com.intellij.psi.tree.IElementType;
import static org.example.fmllanguagesupport.fml.FMLTokenTypes.*;

%%

%class FMLLexer
%implements FlexLexer
%unicode
%function advance
%type IElementType
%eof{  return;
%eof}

// Character definitions
CRLF = \r\n | \n | \r
WHITE_SPACE = [ \t\f]+ | {CRLF}

// Letters and digits
LETTER = [a-zA-Z_$]
DIGIT = [0-9]
HEX_DIGIT = [0-9a-fA-F]
OCTAL_DIGIT = [0-7]

LOWERCASE = [a-z_]
UPPERCASE = [A-Z]

// Identifiers
LIDENTIFIER = {LOWERCASE}({LETTER}|{DIGIT})*
UIDENTIFIER = {UPPERCASE}({LETTER}|{DIGIT})*
CIDENTIFIER = {UPPERCASE}({UPPERCASE}|{DIGIT}|_)*

// Numeric literals
DECIMAL_NUM = 0 | [1-9]{DIGIT}*
HEX_NUM = 0[xX]{HEX_DIGIT}+
OCTAL_NUM = 0{OCTAL_DIGIT}+
INTEGER_SUFFIX = [lL]

EXPONENT = [eE][+\-]?{DIGIT}+
FLOAT_SUFFIX = [fFdD]

INTEGER_LITERAL = ({DECIMAL_NUM} | {HEX_NUM} | {OCTAL_NUM}){INTEGER_SUFFIX}?
FLOAT_LITERAL = ({DIGIT}+\.{DIGIT}*{EXPONENT}?{FLOAT_SUFFIX}?) |
                (\.{DIGIT}+{EXPONENT}?{FLOAT_SUFFIX}?) |
                ({DIGIT}+{EXPONENT}{FLOAT_SUFFIX}?) |
                ({DIGIT}+{EXPONENT}?{FLOAT_SUFFIX})

// String and character literals
ESCAPE_SEQ = \\[btnfr\"\'\\] | \\{OCTAL_DIGIT}{1,3}
STRING_CHAR = [^\r\n\"\\] | {ESCAPE_SEQ}
SINGLE_CHAR = [^\r\n\'\\] | {ESCAPE_SEQ}

STRING_LITERAL = \"({STRING_CHAR})*\"
CHAR_LITERAL = \'({SINGLE_CHAR})\'

// Comments
END_OF_LINE_COMMENT = "//" [^\r\n]*
TRADITIONAL_COMMENT = "/*" ~"*/"
DOC_COMMENT = "/**" ~"*/"

%%

// Comments (must be before keywords)
{END_OF_LINE_COMMENT}     { return COMMENT; }
{TRADITIONAL_COMMENT}     { return COMMENT; }
{DOC_COMMENT}             { return DOC_COMMENT; }

// Whitespace
{WHITE_SPACE}             { return WHITE_SPACE; }

// FML Keywords (alphabetically)
"abstract"    { return KEYWORD; }
"action"      { return KEYWORD; }
"as"          { return KEYWORD; }
"assert"      { return KEYWORD; }
"begin"       { return KEYWORD; }
"concept"     { return KEYWORD; }
"connect"     { return KEYWORD; }
"create"      { return KEYWORD; }
"default"     { return KEYWORD; }
"delete"      { return KEYWORD; }
"do"          { return KEYWORD; }
"else"        { return KEYWORD; }
"end"         { return KEYWORD; }
"enum"        { return KEYWORD; }
"event"       { return KEYWORD; }
"extends"     { return KEYWORD; }
"fire"        { return KEYWORD; }
"for"         { return KEYWORD; }
"from"        { return KEYWORD; }
"get"         { return KEYWORD; }
"if"          { return KEYWORD; }
"import"      { return KEYWORD; }
"in"          { return KEYWORD; }
"inside"      { return KEYWORD; }
"instanceof"  { return KEYWORD; }
"listen"      { return KEYWORD; }
"log"         { return KEYWORD; }
"match"       { return KEYWORD; }
"model"       { return KEYWORD; }
"namespace"   { return KEYWORD; }
"notify"      { return KEYWORD; }
"new"         { return KEYWORD; }
"onfailure"   { return KEYWORD; }
"private"     { return KEYWORD; }
"protected"   { return KEYWORD; }
"public"      { return KEYWORD; }
"required"    { return KEYWORD; }
"return"      { return KEYWORD; }
"select"      { return KEYWORD; }
"set"         { return KEYWORD; }
"super"       { return KEYWORD; }
"then"        { return KEYWORD; }
"typedef"     { return KEYWORD; }
"unique"      { return KEYWORD; }
"use"         { return KEYWORD; }
"using"       { return KEYWORD; }
"values"      { return KEYWORD; }
"where"       { return KEYWORD; }
"while"       { return KEYWORD; }
"with"        { return KEYWORD; }

// Type Keywords
"boolean"     { return TYPE_KEYWORD; }
"char"        { return TYPE_KEYWORD; }
"short"       { return TYPE_KEYWORD; }
"int"         { return TYPE_KEYWORD; }
"long"        { return TYPE_KEYWORD; }
"byte"        { return TYPE_KEYWORD; }
"float"       { return TYPE_KEYWORD; }
"double"      { return TYPE_KEYWORD; }
"void"        { return TYPE_KEYWORD; }

// Script/Command Keywords
"help"        { return COMMAND_KEYWORD; }
"history"     { return COMMAND_KEYWORD; }
"execute"     { return COMMAND_KEYWORD; }
"pwd"         { return COMMAND_KEYWORD; }
"ls"          { return COMMAND_KEYWORD; }
"cd"          { return COMMAND_KEYWORD; }
"services"    { return COMMAND_KEYWORD; }
"service"     { return COMMAND_KEYWORD; }
"activate"    { return COMMAND_KEYWORD; }
"resources"   { return COMMAND_KEYWORD; }
"open"        { return COMMAND_KEYWORD; }
"load"        { return COMMAND_KEYWORD; }
"more"        { return COMMAND_KEYWORD; }
"enter"       { return COMMAND_KEYWORD; }
"exit"        { return COMMAND_KEYWORD; }
"quit"        { return COMMAND_KEYWORD; }
"context"     { return COMMAND_KEYWORD; }

// Boolean Literals
"true"        { return BOOLEAN; }
"false"       { return BOOLEAN; }
"null"        { return NULL; }

// Operators (order matters: longest first)
">>>="        { return OPERATOR; }
">>>"         { return OPERATOR; }
"&&"          { return OPERATOR; }
"&="          { return OPERATOR; }
"||"          { return OPERATOR; }
"|="          { return OPERATOR; }
"^="          { return OPERATOR; }
"=="          { return OPERATOR; }
">="          { return OPERATOR; }
"<="          { return OPERATOR; }
"-="          { return OPERATOR; }
"--"          { return OPERATOR; }
"!="          { return OPERATOR; }
"%="          { return OPERATOR; }
"+="          { return OPERATOR; }
"++"          { return OPERATOR; }
"<<"          { return OPERATOR; }
"<<="         { return OPERATOR; }
">>"          { return OPERATOR; }
">>="         { return OPERATOR; }
"/="          { return OPERATOR; }
"*="          { return OPERATOR; }
"::"          { return OPERATOR; }
".."          { return OPERATOR; }
"..."         { return OPERATOR; }
"&"           { return OPERATOR; }
"="           { return OPERATOR; }
"|"           { return OPERATOR; }
"^"           { return OPERATOR; }
":"           { return OPERATOR; }
"!"           { return OPERATOR; }
">"           { return OPERATOR; }
"<"           { return OPERATOR; }
"-"           { return OPERATOR; }
"%"           { return OPERATOR; }
"+"           { return OPERATOR; }
"?"           { return OPERATOR; }
"/"           { return OPERATOR; }
"*"           { return OPERATOR; }
"~"           { return OPERATOR; }

// Separators
"@"           { return SEPARATOR; }
","           { return SEPARATOR; }
"$"           { return SEPARATOR; }
"."           { return SEPARATOR; }
";"           { return SEPARATOR; }

// Braces and brackets (specific tokens for brace matching)
"("           { return LPAREN; }
")"           { return RPAREN; }
"["           { return LBRACKET; }
"]"           { return RBRACKET; }
"{"           { return LBRACE; }
"}"           { return RBRACE; }

// Literals (after keywords)
{STRING_LITERAL}  { return STRING; }
{CHAR_LITERAL}    { return CHAR; }
{FLOAT_LITERAL}   { return NUMBER; }
{INTEGER_LITERAL} { return NUMBER; }

// Identifiers (order matters - most specific first)
{CIDENTIFIER}     { return CONSTANT_IDENTIFIER; }
{UIDENTIFIER}     { return UPPER_IDENTIFIER; }
{LIDENTIFIER}     { return IDENTIFIER; }

// Catch-all for bad characters
[^]               { return BAD_CHARACTER; }