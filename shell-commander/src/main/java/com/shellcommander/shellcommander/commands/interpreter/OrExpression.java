package com.shellcommander.shellcommander.commands.interpreter;

public class OrExpression implements Expression {
    private final Expression leftExpression;
    private final Expression rightExpression;

    public OrExpression(Expression left, Expression right) {
        this.leftExpression = left;
        this.rightExpression = right;
    }

    @Override
    public boolean interpret() {
        return leftExpression.interpret() || rightExpression.interpret();
    }
}
