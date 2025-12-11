package com.shellcommander.shellcommander.commands.factory;

import com.shellcommander.shellcommander.commands.Command;

public interface CommandFactory {
    Command createCommand(String[] args);
}
