package com.shellcommander.shellcommander.commands.factory;

import com.shellcommander.shellcommander.commands.Command;
import com.shellcommander.shellcommander.commands.DeleteCommand;

import java.util.logging.Logger;

public class DeleteCommandFactory implements CommandFactory {
    private static final Logger logger = Logger.getLogger(DeleteCommandFactory.class.getName());

    private final DeleteCommand prototype = new DeleteCommand("");

    @Override
    public Command createCommand(String[] args) {
        DeleteCommand command = (DeleteCommand) prototype.clone();
        logger.info("Клонування прототипу DeleteCommand");

        if (args.length > 1) {
            command.setPath(args[1]);
            return command;
        } else {
            System.out.println("Будь ласка, вкажіть шлях до файлу або папки.");
            throw new IllegalArgumentException("Будь ласка, вкажіть шлях до файлу або папки.");
        }
    }
}
