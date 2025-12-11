package com.shellcommander.shellcommander.commands.factory;

import com.shellcommander.shellcommander.commands.Command;
import com.shellcommander.shellcommander.commands.CopyCommand;

import java.util.logging.Logger;

public class CopyCommandFactory implements CommandFactory {
    private static final Logger logger = Logger.getLogger(CopyCommandFactory.class.getName());

    private final CopyCommand prototype = new CopyCommand("", "");

    @Override
    public Command createCommand(String[] args) {
        CopyCommand command = (CopyCommand) prototype.clone();
        logger.info("Клонування прототипу CopyCommand");

        if (args.length > 2) {
            command.setSource(args[1]);
            command.setDestination(args[2]);
            return command;
        } else {
            throw new IllegalArgumentException("Будь ласка, вкажіть джерело та призначення.");
        }
    }
}
