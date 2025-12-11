package com.shellcommander.shellcommander.commands;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class SearchCommand extends AbstractCommand {
    private static final Logger logger = Logger.getLogger(SearchCommand.class.getName());

    private String query;
    private List<String> results = new ArrayList<>();

    public SearchCommand(String query) {
        this.query = query;
    }

    @Override
    public void doExecute() {
        logger.info("Пошук файлів за запитом: '{" + query +"}'");
        try {
            results = performSearch(query);
        } catch (IOException e) {
            logger.severe("Помилка при пошуку файлів: " + e.getMessage());
            throw new RuntimeException("Помилка при пошуку файлів: "  + e.getMessage());
        }
    }

    @Override
    public Command clone() {
        return super.clone();
    }

    private List<String> performSearch(String query) throws IOException {
        List<String> foundItems = new ArrayList<>();
        Path startPath = context.getCurrentDirectory();

        Files.walk(startPath)
                .filter(path -> path.getFileName().toString().contains(query))
                .forEach(path -> foundItems.add(path.toString()));

        return foundItems;
    }

    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public List<String> getResults() {
        return results;
    }

    public void setResults(List<String> results) {
        this.results = results;
    }
}
