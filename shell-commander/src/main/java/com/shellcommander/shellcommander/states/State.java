package com.shellcommander.shellcommander.states;

import com.shellcommander.shellcommander.commands.Command;

public interface State {
    StateType handle(Command command);
}
