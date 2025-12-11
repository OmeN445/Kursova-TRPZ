package com.shellcommander.shellcommander.commands;

import com.shellcommander.shellcommander.ShellContext;

import java.io.FileNotFoundException;
import java.util.logging.Logger;

public abstract class AbstractCommand implements Command {
    protected final Logger logger = Logger.getLogger(this.getClass().getName());
    protected ShellContext context;

    @Override
    public void setContext(ShellContext context) {
        this.context = context;
    }

    @Override
    public final void execute() {
        if (context == null) {
            throw new IllegalStateException("Context is not set for command: " + this.getClass().getSimpleName());
        }

        try {
            preExecute();
            doExecute();
            postExecute();
        } catch (Exception e) {
            handleError(e);
        }
    }

    protected void preExecute() {
        logger.info("Початок виконання команди {" + this.getClass().getSimpleName() + "}");
    }

    protected abstract void doExecute();

    protected void postExecute() {
        logger.info("Завершення виконання команди {" + this.getClass().getSimpleName() + "}");
    }

    protected void handleError(Exception e) {
        if (e instanceof IllegalArgumentException) {
            logger.severe("Некоректні аргументи: {" + e.getMessage() + "}");
        } else if (e instanceof FileNotFoundException) {
            logger.severe("Файл не знайдено: {" + e.getMessage() + "}");
        } else {
            logger.severe("Непередбачена помилка під час виконання команди {" + this.getClass().getSimpleName() + "}: "+ e);
        }
    }

    @Override
    public Command clone() {
        try {
            return (Command) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Клонування не підтримується", e);
        }
    }
}
