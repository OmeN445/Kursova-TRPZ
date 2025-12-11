package com.shellcommander.shellcommander.commands.interpreter;

public class AndExpression implements Expression {
    private final Expression leftExpression;
    private final Expression rightExpression;

    public AndExpression(Expression left, Expression right) {
        this.leftExpression = left;
        this.rightExpression = right;
    }

    @Override
    public boolean interpret() {
        return leftExpression.interpret() && rightExpression.interpret();
    }
}
