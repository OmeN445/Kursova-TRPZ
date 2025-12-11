package com.shellcommander.shellcommander.commands.utils;

import com.shellcommander.shellcommander.ShellContext;

import java.nio.file.Path;
import java.nio.file.Paths;

public class PathResolver {

    public static Path resolvePath(String path, ShellContext context) {
        if (path == null || path.isBlank()) {
            throw new IllegalArgumentException("Не вказано шлях до файлу.");
        }

        Path targetPath;
        Path inputPath = Paths.get(path);

        if (inputPath.isAbsolute()) {
            targetPath = inputPath;
        } else {
            targetPath = context.getCurrentDirectory().resolve(inputPath);
        }

        return targetPath;
    }
}
