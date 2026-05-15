import antlr4 from 'antlr4';
import fs from 'fs';

import MiAnalizadorLexer from './MiAnalizadorLexer.js';
import MiAnalizadorParser from './MiAnalizadorParser.js';

import CustomMiAnalizadorVisitor from './CustomMiAnalizadorVisitor.js';

const input = fs.readFileSync('input.txt', 'utf8');

const chars = new antlr4.InputStream(input);

const lexer = new MiAnalizadorLexer(chars);

const tokens = new antlr4.CommonTokenStream(lexer);

tokens.fill();

console.log("Verificando tokens generados por el lexer...\n");

console.log("---------------------------------------------");
console.log("| Lexema            | Token                |");
console.log("---------------------------------------------");

tokens.tokens.forEach(token => {

    if (token.type !== -1) {

        const tokenName =
            MiAnalizadorLexer.symbolicNames[token.type] || `UNKNOWN (${token.type})`;
        console.log(
            `| ${String(token.text).padEnd(18)} | ${tokenName.padEnd(20)} |`
        );
    }
});

console.log("---------------------------------------------\n");

const parser = new MiAnalizadorParser(tokens);

parser.buildParseTrees = true;

const tree = parser.program();

if (parser._syntaxErrors > 0) {

    console.log("Se encontraron errores sintácticos.");

} else {

    console.log("Código válido.\n");

    console.log("Árbol de derivación:\n");

    console.log(tree.toStringTree(parser.ruleNames));

    console.log("\nCódigo generado:\n");

    const visitor = new CustomMiAnalizadorVisitor();

    const resultado = visitor.visit(tree);

    console.log(resultado);
}