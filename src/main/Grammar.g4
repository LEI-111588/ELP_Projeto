grammar Grammar;

template : item* EOF;

item : text | simpleCommand | whenBlock | foreachBlock;

simpleCommand : OPEN SPACE* showCommand SPACE* CLOSE | OPEN SPACE* saveCommand SPACE* CLOSE;

whenBlock :OPEN SPACE* whenCommand SPACE* CLOSE item* otherwisePart? endCommand;

otherwisePart :OPEN SPACE* OTHERWISE SPACE* CLOSE item*;

foreachBlock : OPEN SPACE* foreachCommand SPACE* CLOSE item* endCommand;

endCommand :OPEN SPACE* END SPACE* CLOSE;

showCommand: SHOW SPACE+ expression;

saveCommand : SAVE SPACE+ ID SPACE* ASSIGN SPACE* expression;

whenCommand: WHEN SPACE+ expression;

foreachCommand :FOREACH SPACE+ ID SPACE+ IN SPACE+ expression;

expression : comparison;

comparison : additive (SPACE* relOp SPACE* additive)?;

additive : multiplicative (SPACE* addOp SPACE* multiplicative)*;

multiplicative : primary (SPACE* mulOp SPACE* primary)*;

primary : NUMBER| STRING | BOOLEAN  | variable| LPAREN SPACE* expression SPACE* RPAREN;

variable : ID (SPACE* DOT SPACE* ID)*;

relOp : GTE | LTE| EQ | NEQ | GT | LT;

addOp: PLUS| MINUS;

mulOp : TIMES | DIV;

text : textToken+;

textToken: TEXT| SPACE | ID | SHOW| SAVE | WHEN| OTHERWISE| FOREACH | IN | END
    | BOOLEAN | NUMBER  | STRING | PLUS| MINUS | TIMES| DIV
    | GT| LT | GTE| LTE| EQ| NEQ | ASSIGN| DOT
    | LPAREN| RPAREN;

OPEN: '{';
CLOSE: '}';

SHOW: 'show';
SAVE: 'save';
WHEN: 'when';
OTHERWISE: 'otherwise';
FOREACH: 'foreach';
IN: 'in';
END: 'end';

BOOLEAN: 'true' | 'false';

GTE: '>=';
LTE: '<=';
EQ: '==';
NEQ: '!=';
GT: '>';
LT: '<';

PLUS: '+';
MINUS: '-';
TIMES: '*';
DIV: '/';

ASSIGN: '=';
DOT: '.';
LPAREN: '(';
RPAREN: ')';

NUMBER: [0-9]+ ('.' [0-9]+)?;
STRING: '"' .*? '"';

ID: [a-zA-Z_][a-zA-Z0-9_]*;

SPACE: [ \t\r\n]+;

TEXT: ~[{} \t\r\na-zA-Z0-9_."()+\-*/=<>]+;