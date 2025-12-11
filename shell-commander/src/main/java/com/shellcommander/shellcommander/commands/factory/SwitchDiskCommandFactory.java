package com.shellcommander.shellcommander.commands.factory;

import com.shellcommander.shellcommander.commands.Command;
import com.shellcommander.shellcommander.commands.SwitchDiskCommand;

import java.util.logging.Logger;

public class SwitchDiskCommandFactory implements CommandFactory {

    private static final Logger logger = Logger.getLogger(SwitchDiskCommandFactory.class.getName());
    private final SwitchDiskCommand prototype = new SwitchDiskCommand("");

    @Override
    public Command createCommand(String[] args) {
        SwitchDiskCommand command = (SwitchDiskCommand) prototype.clone();
        logger.info("Клонування прототипу SwitchDiskCommand");

        if (args.length > 1) {
            command.setDiskName(args[1]);
            return command;
        } else {
            System.out.println("Будь ласка, вкажіть назву диска.");
            throw new IllegalArgumentException("Будь ласка, вкажіть назву диска.");
        }
    }
}
