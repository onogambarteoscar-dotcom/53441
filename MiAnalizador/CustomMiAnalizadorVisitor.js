import MiAnalizadorVisitor from './MiAnalizadorVisitor.js';

export default class CustomMiAnalizadorVisitor extends MiAnalizadorVisitor {

    visitProgram(ctx) {

        return ctx.statement()
            .map(stmt => this.visit(stmt))
            .join('\n');
    }

    visitStatement(ctx) {

        if (ctx.assignmentStatement()) {
            return this.visit(ctx.assignmentStatement());
        }

        if (ctx.consoleStatement()) {
            return this.visit(ctx.consoleStatement());
        }

        if (ctx.doWhileStatement()) {
            return this.visit(ctx.doWhileStatement());
        }

        return '';
    }

    visitAssignmentStatement(ctx) {

        const id = ctx.Identifier().getText();

        const expr = this.visit(ctx.expression());

        return `let ${id} = ${expr};`;
    }

    visitConsoleStatement(ctx) {

        const expr = this.visit(ctx.expression());

        return `console.log(${expr});`;
    }

    visitDoWhileStatement(ctx) {

        const block = this.visit(ctx.block());

        const expr = this.visit(ctx.expression());

        return `do {\n${block}\n} while (${expr});`;
    }

    visitBlock(ctx) {

        return ctx.statement()
            .map(stmt => this.visit(stmt))
            .join('\n');
    }

    visitExpression(ctx) {

        let result = this.visit(ctx.term(0));

        for (let i = 1; i < ctx.term().length; i++) {

            const operator = ctx.getChild((i * 2) - 1).getText();

            result += ` ${operator} ${this.visit(ctx.term(i))}`;
        }

        return result;
    }

    visitTerm(ctx) {

    if (ctx.Identifier()) {
        return ctx.Identifier().getText();
    }

    if (ctx.Number()) {
        return ctx.Number().getText();
    }

    return this.visit(ctx.expression());
    

}
}