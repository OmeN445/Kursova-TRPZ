package com.shellcommander.shellcommander.commands.factory;

import com.shellcommander.shellcommander.commands.Command;
import com.shellcommander.shellcommander.commands.MoveCommand;

import java.util.logging.Logger;

public class MoveCommandFactory implements CommandFactory {

    private static final Logger logger = Logger.getLogger(MoveCommandFactory.class.getName());
    private final MoveCommand prototype = new MoveCommand("", "");

    @Override
    public Command createCommand(String[] args) {
        MoveCommand command = (MoveCommand) prototype.clone();
        logger.info("Клонування прототипу MoveCommand");

        if (args.length > 2) {
            command.setSource(args[1]);
            command.setDestination(args[2]);
            return command;
        } else {
            System.out.println("Будь ласка, вкажіть джерело та призначення.");
            throw new IllegalArgumentException("Будь ласка, вкажіть джерело та призначення.");
        }
    }
}