package com.shellcommander.shellcommander;

import com.shellcommander.shellcommander.commands.AbstractCommand;
import com.shellcommander.shellcommander.commands.Command;
import com.shellcommander.shellcommander.commands.ViewCommand;
import com.shellcommander.shellcommander.commands.factory.CommandFactory;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class FilePanelController {

    @FXML private ListView<String> fileListView;

    private final ShellContext shellContext;
    private final CommandFactory viewCommandFactory;

    public FilePanelController(ShellContext shellContext, CommandFactory viewCommandFactory) {
        this.shellContext = shellContext;
        this.viewCommandFactory = viewCommandFactory;
    }

    @FXML
    public void initialize() {
        fileListView.setOnMouseClicked(this::handleMouseClick);
        refresh();
    }

    public void displayResults(List<String> items) {
        fileListView.setItems(FXCollections.observableArrayList(items));
    }

    public void refresh() {
        refresh(null);
    }

    public void refresh(String path) {
        String[] args = (path == null || path.isBlank()) ? new String[]{"view"} : new String[]{"view", path};

        try {
            Command command = viewCommandFactory.createCommand(args);
            command.setContext(shellContext);

            if (command instanceof ViewCommand viewCommand) {
                command.execute();
                displayResults(viewCommand.getFileList());
            }
        } catch (Exception e) {
            displayResults(List.of("Помилка: " + e.getMessage()));
        }
    }

    private void handleMouseClick(MouseEvent event) {
        if (event.getClickCount() == 2) {
            String selectedItem = fileListView.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                navigate(selectedItem);
            }
        }
    }

    private void navigate(String folderName) {
        Path newPath;

        Path potentialAbsolutePath = Paths.get(folderName);

        if (potentialAbsolutePath.isAbsolute() && Files.isDirectory(potentialAbsolutePath)) {
            newPath = potentialAbsolutePath;
        } else if ("..".equals(folderName)) {
            newPath = shellContext.getCurrentDirectory().getParent();
        } else {
            newPath = shellContext.getCurrentDirectory().resolve(folderName);
        }

        if (newPath != null && Files.isDirectory(newPath)) {
            shellContext.setCurrentDirectory(newPath);
            refresh(newPath.toAbsolutePath().toString());
        }
    }
}