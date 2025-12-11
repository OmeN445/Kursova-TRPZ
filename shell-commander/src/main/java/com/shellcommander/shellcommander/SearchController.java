package com.shellcommander.shellcommander;

import com.shellcommander.shellcommander.commands.Command;
import com.shellcommander.shellcommander.commands.SearchCommand;
import com.shellcommander.shellcommander.commands.factory.CommandFactory;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.List;

public class SearchController {

    @FXML private TextField searchInput;
    @FXML private ListView<String> resultsList;

    private final ShellContext shellContext;
    private final CommandFactory searchCommandFactory;

    public SearchController(ShellContext shellContext, CommandFactory searchCommandFactory) {
        this.shellContext = shellContext;
        this.searchCommandFactory = searchCommandFactory;
    }

    @FXML
    public void onSearchAction() {
        String query = searchInput.getText();
        if (query == null || query.isBlank()) return;

        String[] args = {"search", query};

        try {
            Command command = searchCommandFactory.createCommand(args);
            if (command instanceof SearchCommand searchCommand) {
                shellContext.handleCommand(command);
                List<String> results = searchCommand.getResults();

                if (results.isEmpty()) {
                    resultsList.setItems(FXCollections.observableArrayList("Нічого не знайдено"));
                } else {
                    resultsList.setItems(FXCollections.observableArrayList(results));
                }
            }
        } catch (Exception e) {
            resultsList.setItems(FXCollections.observableArrayList("Помилка: " + e.getMessage()));
        }
    }
}