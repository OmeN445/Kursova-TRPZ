package com.shellcommander.shellcommander.commands;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.logging.Logger;

public class SwitchDiskCommand extends AbstractCommand{
    private static final Logger logger = Logger.getLogger(SwitchDiskCommand.class.getName());

    private String diskName;

    public SwitchDiskCommand(String diskName) {
        this.diskName = diskName.toUpperCase().trim();
    }

    @Override
    public void doExecute() {
        logger.info("Перемикання на диск: '{" + diskName + "}'");
        Path newPath = Paths.get(diskName + ":\\");
        if (newPath.toFile().exists()) {
            System.setProperty("user.dir", newPath.toAbsolutePath().toString());
            context.setCurrentDirectory(newPath);
            logger.info("Перемикання успішно виконано.");
        } else {
            logger.severe("Диск '{" + diskName + "}' не знайдено.");
        }
    }

    @Override
    public Command clone() {
        return super.clone();
    }

    public void setDiskName(String diskName) {
        this.diskName = diskName;
    }
}