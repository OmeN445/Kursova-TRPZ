package com.shellcommander.shellcommander;

import com.shellcommander.shellcommander.commands.factory.*;
import com.shellcommander.shellcommander.states.CopyState;
import com.shellcommander.shellcommander.states.DefaultState;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.Map;

public class ShellApplication extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        DefaultState defaultState = new DefaultState();
        CopyState copyState = new CopyState();
        ShellContext shellContext = new ShellContext(defaultState, copyState);

        Map<String, CommandFactory> commandFactories = new HashMap<>();
        commandFactories.put("search", new SearchCommandFactory());
        commandFactories.put("view", new ViewCommandFactory());
        commandFactories.put("switch", new SwitchDiskCommandFactory());
        commandFactories.put("move", new MoveCommandFactory());
        commandFactories.put("delete", new DeleteCommandFactory());
        commandFactories.put("copy", new CopyCommandFactory());
        commandFactories.put("help", new HelpCommandFactory());

        FXMLLoader loader = new FXMLLoader(getClass().getResource("main-view.fxml"));

        loader.setControllerFactory(type -> {
            if (type == MainController.class) {
                return new MainController(shellContext, commandFactories);
            }
            if (type == FilePanelController.class) {
                return new FilePanelController(shellContext, commandFactories.get("view"));
            }
            if (type == SearchController.class) {
                return new SearchController(shellContext, commandFactories.get("search"));
            }
            try {
                return type.getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        Parent root = loader.load();

        MainController controller = loader.getController();
        controller.onStart();

        primaryStage.setTitle("JavaFX Shell Commander");
        primaryStage.setScene(new Scene(root, 800, 600));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}