package com.shellcommander.shellcommander.states;

import com.shellcommander.shellcommander.commands.*;

import java.util.logging.Logger;

public class DefaultState implements State {
    private static final Logger logger = Logger.getLogger(DefaultState.class.getName());

    @Override
    public StateType handle(Command command) {
        if (command instanceof ViewCommand || command instanceof SearchCommand ||
                command instanceof DeleteCommand || command instanceof MoveCommand ||
                command instanceof SwitchDiskCommand) {

            command.execute();
            return StateType.DEFAULT;

        } else if (command instanceof CopyCommand) {
            logger.info("Перехід до режиму копіювання.");
            return StateType.COPY;

        } else {
            logger.warning("Команда ' " + command.getClass().getSimpleName() + "' не підтримується в стані DefaultState.");
            return StateType.DEFAULT;
        }
    }
}