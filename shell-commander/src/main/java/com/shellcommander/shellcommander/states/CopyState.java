package com.shellcommander.shellcommander.states;

import com.shellcommander.shellcommander.commands.Command;
import com.shellcommander.shellcommander.commands.CopyCommand;

import java.util.logging.Logger;

public class CopyState implements State {
    private static final Logger logger = Logger.getLogger(CopyState.class.getName());

    @Override
    public StateType handle(Command command) {
        if (command instanceof CopyCommand) {
            command.execute();
            logger.info("Повернення до стану за замовчуванням.");
            return StateType.DEFAULT;

        } else {
            logger.warning("Команда '" + command.getClass().getSimpleName() + "' не підтримується в стані CopyState.");
            return StateType.COPY;
        }
    }
}
