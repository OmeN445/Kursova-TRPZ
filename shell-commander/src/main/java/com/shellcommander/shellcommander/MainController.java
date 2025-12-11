package com.shellcommander.shellcommander;

import com.shellcommander.shellcommander.commands.Command;
import com.shellcommander.shellcommander.commands.HelpCommand;
import com.shellcommander.shellcommander.commands.SearchCommand;
import com.shellcommander.shellcommander.commands.factory.CommandFactory;
import com.shellcommander.shellcommander.commands.interpreter.Expression;
import com.shellcommander.shellcommander.commands.interpreter.ExpressionParser;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import java.util.List;
import java.util.Map;

public class MainController {

    @FXML private TextArea consoleOutput;
    @FXML private TextField commandInput;

    @FXML private FilePanelController filePanelController;

    private final ShellContext shellContext;
    private final Map<String, CommandFactory> commandFactories;

    public MainController(ShellContext shellContext, Map<String, CommandFactory> commandFactories) {
        this.shellContext = shellContext;
        this.commandFactories = commandFactories;
    }

    public void onStart() {
        log("Ласкаво просимо! Введіть команду (view, search, del, copy...).");
        if (filePanelController != null) filePanelController.refresh();
    }

    @FXML
    public void handleEnterPressed(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            String line = commandInput.getText();
            if (line != null && !line.isBlank()) {
                processCommand(line);
                commandInput.clear();
            }
        }
    }

    private void processCommand(String commandLine) {
        log("> " + commandLine);
        String[] parts = commandLine.trim().split("\\s+");
        String commandName = parts[0].toLowerCase();

        if ("help".equals(commandName)) {
            HelpCommand helpCommand = new HelpCommand();
            log(helpCommand.getHelpResult());
            return;
        }

        if ("search".equals(commandName)) {
            handleSearch(parts);
            return;
        }

        if ("exit".equalsIgnoreCase(commandName)) {
            javafx.application.Platform.exit();
            return;
        }

        ExpressionParser parser = new ExpressionParser(shellContext, commandFactories);
        try {
            Expression expression = parser.parse(commandLine);
            boolean result = expression.interpret();

            if (result) {
                log("Успішно.");
            } else {
                log("Виконання перервано або виникла помилка.");
            }

            if (filePanelController != null) {
                filePanelController.refresh();
            }

            log("Виконано.");
        } catch (Exception e) {
            log("Помилка: " + e.getMessage());
        }
    }

    private void handleSearch(String[] args) {
        try {
            CommandFactory factory = commandFactories.get("search");
            if (factory == null) {
                log("Команда 'search' не знайдена.");
                return;
            }

            Command command = factory.createCommand(args);

            command.setContext(shellContext);


            if (command instanceof SearchCommand searchCommand) {
                log("Пошук виконується...");
                searchCommand.execute();

                List<String> results = searchCommand.getResults();

                if (results.isEmpty()) {
                    log("Нічого не знайдено.");
                    filePanelController.displayResults(List.of("Нічого не знайдено"));
                } else {
                    log("Знайдено " + results.size() + " елементів.");
                    filePanelController.displayResults(results);
                }
            }
        } catch (Exception e) {
            log("Помилка пошуку: " + e.getMessage());
        }
    }

    private void log(String message) {
        consoleOutput.appendText(message + "\n");
    }
}