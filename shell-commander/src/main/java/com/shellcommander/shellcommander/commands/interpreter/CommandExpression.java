package com.shellcommander.shellcommander.commands.interpreter;

import com.shellcommander.shellcommander.ShellContext;
import com.shellcommander.shellcommander.commands.AbstractCommand;
import com.shellcommander.shellcommander.commands.Command;
import com.shellcommander.shellcommander.commands.factory.CommandFactory;

import java.util.logging.Level;
import java.util.logging.Logger;

public class CommandExpression implements Expression {
    private static final Logger logger = Logger.getLogger(CommandExpression.class.getName());

    private final String[] args;
    private final ShellContext context;
    private final CommandFactory commandFactory;

    public CommandExpression(String[] args, ShellContext shellContext, CommandFactory commandFactory) {
        this.args = args;
        this.context = shellContext;
        this.commandFactory = commandFactory;
    }

    @Override
    public boolean interpret() {
        String action = args[0].toLowerCase();
        try {
            Command command = commandFactory.createCommand(args);
            if (command == null) {
                logger.warning("Команда не знайдена: " + action);
                return false;
            }

            if (command instanceof AbstractCommand abstractCommand) {
                abstractCommand.setContext(context);
            }

            logger.info("Виконання команди: " + action);

            command.execute();

            return true;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Помилка виконання команди '" + action + "': " + e.getMessage());
            return false;
        }
    }
}