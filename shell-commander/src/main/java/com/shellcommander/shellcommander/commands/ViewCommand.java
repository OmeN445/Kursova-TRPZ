package com.shellcommander.shellcommander.commands;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class ViewCommand extends AbstractCommand {
    private final String directoryPath;
    private List<String> fileList;

    public ViewCommand() {
        this.directoryPath = null;
    }

    public ViewCommand(String directoryPath) {
        this.directoryPath = directoryPath;
    }

    @Override
    protected void doExecute() {
        Path targetPath;

        if (directoryPath != null && !directoryPath.isBlank()) {
            targetPath = Paths.get(directoryPath);
        } else {
            targetPath = context.getCurrentDirectory();
        }

        if (!Files.exists(targetPath) || !Files.isDirectory(targetPath)) {
            throw new RuntimeException("Шлях не знайдено або це не директорія: " + targetPath);
        }

        context.setCurrentDirectory(targetPath.toAbsolutePath());

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(targetPath)) {
            fileList = new ArrayList<>();

            if (targetPath.getParent() != null) {
                fileList.add("..");
            }

            for (Path path : stream) {
                if (Files.isDirectory(path)) {
                    fileList.add(".\\" + path.getFileName().toString());
                } else {
                    fileList.add(path.getFileName().toString());
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Помилка читання директорії: " + e.getMessage());
        }
    }

    public List<String> getFileList() {
        return fileList;
    }
}