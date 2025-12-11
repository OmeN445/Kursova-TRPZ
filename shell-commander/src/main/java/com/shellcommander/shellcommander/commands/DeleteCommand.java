package com.shellcommander.shellcommander.commands;

import com.shellcommander.shellcommander.commands.utils.PathResolver;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.logging.Logger;

public class DeleteCommand extends AbstractCommand {
    private static final Logger logger = Logger.getLogger(DeleteCommand.class.getName());
    private String pathStr;

    public DeleteCommand(String path) {
        this.pathStr = path;
    }

    public DeleteCommand(DeleteCommand deleteCommand) {
        this.pathStr = deleteCommand.pathStr;
    }

    @Override
    protected void doExecute() {
        Path targetPath = PathResolver.resolvePath(pathStr, context);

        logger.info("Видалення об'єкта: " + targetPath.toAbsolutePath());

        if (!Files.exists(targetPath)) {
            throw new RuntimeException("Файл або папку не знайдено: " + targetPath);
        }

        try {
            if (Files.isDirectory(targetPath)) {
                deleteRecursively(targetPath);
            } else {
                Files.delete(targetPath);
            }

            logger.info("Успішно видалено: " + targetPath);

        } catch (IOException e) {
            throw new RuntimeException("Помилка при видаленні: " + e.getMessage(), e);
        }
    }

    private void deleteRecursively(Path rootPath) throws IOException {
        Files.walkFileTree(rootPath, new SimpleFileVisitor<>() {

            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                Files.delete(file);
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException {
                if (exc != null) {
                    throw exc;
                }
                Files.delete(dir);
                return FileVisitResult.CONTINUE;
            }
        });
    }

    @Override
    public Command clone() {
        super.clone();
        return new DeleteCommand(this);
    }

    public void setPath(String path) {
        this.pathStr = path;
    }
}