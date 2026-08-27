lexer grammar MiniLangLexer;

IF: 'if';
ELSE: 'else';
WHILE: 'while';
FOR: 'for';
PRINT: 'print';

EQ: '==';
NEQ: '!=';
LE: '<=';
GE: '>=';
AND: '&&';
OR: '||';

ASSIGN: '=';
LT: '<';
GT: '>';
NOT: '!';
PLUS: '+';
MINUS: '-';
MUL: '*';
DIV: '/';
MOD: '%';

SEMI: ';';
LPAREN: '(';
RPAREN: ')';
LBRACE: '{';
RBRACE: '}';

ID: [a-zA-Z] [a-zA-Z0-9]*;
INT: [0-9]+;
STRING : '"' (~["\r\n])* '"' ;
CHAR   : '\'' . '\'' ;

COMMENT: '//' ~[\r\n]* -> skip;
WS: [ \t\r\n]+ -> skip;