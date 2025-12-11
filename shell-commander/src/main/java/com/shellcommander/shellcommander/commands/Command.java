package com.shellcommander.shellcommander.commands;

import com.shellcommander.shellcommander.ShellContext;

public interface Command extends Cloneable {
    void execute();
    Command clone();
    void setContext(ShellContext shellContext);
}
