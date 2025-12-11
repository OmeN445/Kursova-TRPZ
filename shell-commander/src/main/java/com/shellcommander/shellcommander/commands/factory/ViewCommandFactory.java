package com.shellcommander.shellcommander.commands.factory;

import com.shellcommander.shellcommander.commands.Command;
import com.shellcommander.shellcommander.commands.ViewCommand;

import java.util.logging.Logger;

public class ViewCommandFactory implements CommandFactory {
    private static final Logger logger = Logger.getLogger(ViewCommandFactory.class.getName());

    public ViewCommandFactory() {
        logger.info("ViewCommandFactory створено з прототипом ViewCommand");
    }

    @Override
    public Command createCommand(String[] args) {
        ViewCommand command;
        if (args.length < 2) {
            command = new ViewCommand();
            logger.info("Створено ViewCommand з поточною директорією");
        } else {
            String directoryPath = args[1];
            command = new ViewCommand(directoryPath);
            logger.info("Створено ViewCommand з шляхом до директорії: " + directoryPath);
        }
        return command;
    }
}
