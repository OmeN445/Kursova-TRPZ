package com.shellcommander.shellcommander.commands;

import com.shellcommander.shellcommander.commands.utils.PathResolver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.logging.Logger;

public class MoveCommand extends AbstractCommand {
    private static final Logger logger = Logger.getLogger(MoveCommand.class.getName());

    private String source;
    private String destination;

    public MoveCommand(String source, String destination) {
        this.source = source;
        this.destination = destination;
    }

    @Override
    public void doExecute() {
        logger.info("Переміщення з '{" + source + "}' до '{" + destination + "}'");

        Path sourcePath = PathResolver.resolvePath(source, context);
        Path destinationPath = PathResolver.resolvePath(destination, context);

        try {
            Files.move(sourcePath, destinationPath, StandardCopyOption.REPLACE_EXISTING);
            logger.info("Переміщення завершено успішно.");
        } catch (IOException e) {
            logger.severe("Помилка при переміщенні файлів: " + e.getMessage());
            throw new RuntimeException("Помилка при переміщенні файлів: " + e.getMessage());
        }
    }

    @Override
    public Command clone() {
        return super.clone();
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }
}
