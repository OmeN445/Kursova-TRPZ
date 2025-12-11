package com.shellcommander.shellcommander;

import com.shellcommander.shellcommander.commands.Command;
import com.shellcommander.shellcommander.states.CopyState;
import com.shellcommander.shellcommander.states.DefaultState;
import com.shellcommander.shellcommander.states.State;
import com.shellcommander.shellcommander.states.StateType;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.EnumMap;
import java.util.Map;

public class ShellContext {
    private final Map<StateType, State> states = new EnumMap<>(StateType.class);
    private State currentState;
    private Path currentDirectory;

    public ShellContext(DefaultState defaultState, CopyState copyState) {
        states.put(StateType.DEFAULT, defaultState);
        states.put(StateType.COPY, copyState);
        currentState = defaultState;
        this.currentDirectory = Paths.get("").toAbsolutePath();
    }

    public void handleCommand(Command command) {
        StateType nextStateType = currentState.handle(command);
        State nextState = states.get(nextStateType);

        if (nextState != null && nextState != currentState) {
            currentState = nextState;
            nextStateType = currentState.handle(command);
            nextState = states.get(nextStateType);
            if (nextState != null && nextState != currentState) {
                currentState = nextState;
            }
        }
    }

    public Path getCurrentDirectory() {
        return currentDirectory;
    }

    public void setCurrentDirectory(Path currentDirectory) {
        this.currentDirectory = currentDirectory;
    }
}
