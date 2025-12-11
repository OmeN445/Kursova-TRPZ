package com.shellcommander.shellcommander.commands.interpreter;

import com.shellcommander.shellcommander.ShellContext;
import com.shellcommander.shellcommander.commands.factory.CommandFactory;
import java.util.Map;
import java.util.Stack;

public class ExpressionParser {
    private final ShellContext shellContext;
    private final Map<String, CommandFactory> commandFactories;

    public ExpressionParser(ShellContext shellContext, Map<String, CommandFactory> commandFactories) {
        this.shellContext = shellContext;
        this.commandFactories = commandFactories;
    }

    public Expression parse(String commandLine) {
        Stack<Expression> expressionStack = new Stack<>();
        String[] tokens = commandLine.trim().split("\\s+");
        int index = 0;

        expressionStack.push(getNextExpression(tokens, index));
        index = skipArguments(tokens, index);

        while (index < tokens.length) {
            String token = tokens[index];

            if ("&&".equals(token)) {
                Expression left = expressionStack.pop();
                index++;
                Expression right = getNextExpression(tokens, index);
                expressionStack.push(new AndExpression(left, right));
            } else if ("||".equals(token)) {
                Expression left = expressionStack.pop();
                index++;
                Expression right = getNextExpression(tokens, index);
                expressionStack.push(new OrExpression(left, right));
            } else {
                index++;
            }
            index = skipArguments(tokens, index);
        }

        return expressionStack.pop();
    }

    private Expression getNextExpression(String[] tokens, int startIndex) {
        if (startIndex >= tokens.length) return null;

        int endIndex = findNextOperator(tokens, startIndex);

        String[] args = new String[endIndex - startIndex];
        System.arraycopy(tokens, startIndex, args, 0, args.length);

        CommandFactory factory = commandFactories.get(args[0].toLowerCase());
        if (factory == null) {
            throw new IllegalArgumentException("Невідома команда: " + args[0]);
        }

        return new CommandExpression(args, shellContext, factory);
    }

    private int findNextOperator(String[] tokens, int startIndex) {
        for (int i = startIndex; i < tokens.length; i++) {
            if ("&&".equals(tokens[i]) || "||".equals(tokens[i])) {
                return i;
            }
        }
        return tokens.length;
    }

    private int skipArguments(String[] tokens, int index) {
        return findNextOperator(tokens, index);
    }
}