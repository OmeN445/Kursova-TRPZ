package com.shellcommander.shellcommander.commands;

import com.shellcommander.shellcommander.commands.utils.PathResolver;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.logging.Logger;

public class CopyCommand extends AbstractCommand {
    private static final Logger logger = Logger.getLogger(CopyCommand.class.getName());

    private String source;
    private String destination;

    public CopyCommand(String source, String destination) {
        this.source = source;
        this.destination = destination;
    }

    @Override
    protected void doExecute() {
        logger.info("Копіювання з '{" + source + "}' до '{" + destination + "}'");

        Path sourcePath = PathResolver.resolvePath(source, context);
        Path destinationPath = PathResolver.resolvePath(destination, context);

        try {
            Files.copy(sourcePath, destinationPath, StandardCopyOption.REPLACE_EXISTING);
            logger.info("Копіювання завершено успішно.");
        } catch (Exception e) {
            throw new RuntimeException("Помилка при копіюванні файлів", e);
        }
    }

    @Override
    public Command clone() {
        logger.info("Клонування CopyCommand");
        return super.clone();
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }
}
