parser grammar MiniLangParser;

options {
    tokenVocab = MiniLangLexer;
}

program
    : stmtList EOF
    ;

stmtList
    : stmt*
    ;

stmt
    : assignStmt SEMI
    | ifStmt
    | whileStmt
    | forStmt
    | printStmt SEMI
    | block
    ;

block
    : LBRACE stmtList RBRACE
    ;

assignStmt
    : ID ASSIGN expr
    ;

ifStmt
    : IF LPAREN expr RPAREN stmt elsePart
    ;

elsePart
    : ELSE stmt
    |
    ;

whileStmt
    : WHILE LPAREN expr RPAREN stmt
    ;

forStmt
    : FOR LPAREN assignStmt SEMI expr SEMI assignStmt RPAREN stmt
    ;

printStmt
    : PRINT LPAREN expr RPAREN
    ;

expr
    : orExpr
    ;

orExpr
    : andExpr (OR andExpr)*
    ;

andExpr
    : equalityExpr (AND equalityExpr)*
    ;

equalityExpr
    : relExpr ((EQ | NEQ) relExpr)?
    ;

relExpr
    : addExpr ((LT | LE | GT | GE) addExpr)?
    ;

addExpr
    : mulExpr ((PLUS | MINUS) mulExpr)*
    ;

mulExpr
    : unaryExpr ((MUL | DIV | MOD) unaryExpr)*
    ;

unaryExpr
    : NOT unaryExpr
    | primary
    ;

primary
    : ID
    | INT
    | STRING
    | CHAR
    | LPAREN expr RPAREN
    ;