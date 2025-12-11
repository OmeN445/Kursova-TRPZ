package com.shellcommander.shellcommander.commands.factory;


import com.shellcommander.shellcommander.commands.Command;
import com.shellcommander.shellcommander.commands.SearchCommand;

import java.util.logging.Logger;

public class SearchCommandFactory implements CommandFactory {

    private static final Logger logger = Logger.getLogger(SearchCommandFactory.class.getName());
    private final SearchCommand prototype = new SearchCommand("");

    @Override
    public Command createCommand(String[] args) {
        SearchCommand command = (SearchCommand) prototype.clone();
        logger.info("Клонування прототипу SearchCommand");

        if (args.length > 1) {
            command.setQuery(args[1]);
            return command;
        } else {
            System.out.println("Будь ласка, вкажіть запит для пошуку.");
            throw new IllegalArgumentException("Будь ласка, вкажіть запит для пошуку.");
        }
    }
}
