package com.shellcommander.shellcommander.commands;

public class HelpCommand extends AbstractCommand {

    private static final String HELP_RESULT = """
            Доступні наступні команди:
            view <шлях> - перегляд вмісту за даним шляхом
            switch <диск> - перемкнутися на конкретний диск
            search <назва папки або файлу> - пошук файлів та папок
            move <шлях переносу> <шлях призначення> - перемістити папку або файл
            delete <шлях або назва файлу> - видалити файл або папку
            copy <шлях переносу> <шлях призначення> - скопіювати файл
            """;

    @Override
    protected void doExecute() {
    }

    public String getHelpResult() {
        return HELP_RESULT;
    }
}
