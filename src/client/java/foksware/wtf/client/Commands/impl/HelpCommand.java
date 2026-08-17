package foksware.wtf.client.Commands.impl;

import foksware.wtf.client.Commands.api.Command;
import foksware.wtf.client.Module.api.Module;
import foksware.wtf.client.FoksWareClient;

public class HelpCommand extends Command {
    
    public HelpCommand() {
        super("help", "Показать список всех команд", ".help");
    }
    
    @Override
    public void execute(String[] args) {
        sendMessage("Доступные команды:");
        sendMessage(".help - Показать этот список");
        sendMessage(".bind add <модуль> <клавиша> - Привязать модуль к клавише");
        sendMessage(".bind remove <модуль> - Отвязать модуль от клавиши");
        sendMessage(".bind list - Показать все привязки");
        sendMessage(".toggle <модуль> - Включить/выключить модуль");
    }
}
