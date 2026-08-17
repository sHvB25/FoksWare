package foksware.wtf.client.Commands.impl;

import foksware.wtf.client.Commands.api.Command;
import foksware.wtf.client.Module.api.Module;
import foksware.wtf.client.FoksWareClient;

public class ToggleCommand extends Command {
    
    public ToggleCommand() {
        super("toggle", "Включить/выключить модуль", ".toggle <модуль>");
    }
    
    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            sendSyntax();
            return;
        }
        
        String moduleName = args[0];
        
        Module module = FoksWareClient.moduleRepo.getModuleByName(moduleName);
        if (module == null) {
            sendMessage("Модуль '" + moduleName + "' не найден!");
            return;
        }
        
        module.toggle();
        sendMessage("Модуль '" + moduleName + "' теперь " + (module.isToggled() ? "включен" : "выключен"));
    }
}
