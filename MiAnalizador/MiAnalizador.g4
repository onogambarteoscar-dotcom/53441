grammar MiAnalizador;

program
    : statement* EOF
    ;

statement
    : doWhileStatement
    | assignmentStatement
    | consoleStatement
    ;

doWhileStatement
    : DO block WHILE LPAREN expression RPAREN SEMICOLON
    ;
    
assignmentStatement
    : Identifier ASSIGN expression SEMICOLON
    ;
consoleStatement
    : CONSOLE DOT LOG LPAREN expression RPAREN SEMICOLON
    ;

block
    : LBRACE statement* RBRACE
    ;
expression
    : term ((PLUS | MINUS | MULT | DIV) term)*
    ;

term
    : Identifier
    | Number
    | '(' expression ')'
    ;
   DO : 'do';
WHILE : 'while';
CONSOLE : 'console';
LOG : 'log';

Identifier
    : LETTER (LETTER | DIGIT | '_')*
    ;

Number
    : DIGIT+
    ;

fragment LETTER
    : [a-zA-Z]
    ;

fragment DIGIT
    : [0-9]
    ;

WS
    : [ \t\r\n]+ -> skip
    ;

ASSIGN : '=';
SEMICOLON : ';';
LPAREN : '(';
RPAREN : ')';
LBRACE : '{';
RBRACE : '}';
PLUS : '+';
MINUS : '-';
MULT : '*';
DIV : '/';
DOT : '.';
