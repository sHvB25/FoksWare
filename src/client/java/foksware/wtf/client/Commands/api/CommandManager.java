package foksware.wtf.client.Commands.api;

import foksware.wtf.client.Commands.impl.BindCommand;
import foksware.wtf.client.Commands.impl.HelpCommand;
import foksware.wtf.client.Commands.impl.ToggleCommand;
import foksware.wtf.client.Commands.impl.UnbindCommand;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CommandManager {
    
    private static final Map<String, Command> commands = new HashMap<>();
    
    public static void init() {
        registerCommand(new HelpCommand());
        registerCommand(new BindCommand());
        registerCommand(new UnbindCommand());
        registerCommand(new ToggleCommand());
        
        System.out.println("Команды загружены! Всего: " + commands.size());
    }
    
    public static void registerCommand(Command command) {
        commands.put(command.getName().toLowerCase(), command);
    }
    
    public static void executeCommand(String input) {
        if (input == null || input.trim().isEmpty()) {
            return;
        }
        
        String[] parts = input.split(" ");
        String commandName = parts[0].replace(".", "").toLowerCase();
        
        Command command = commands.get(commandName);
        if (command == null) {
            System.out.println("§8[§cFoksWare§8] §7Неизвестная команда: ." + commandName);
            System.out.println("§8[§cFoksWare§8] §7Введите .help для списка команд");
            return;
        }
        
        String[] args = new String[parts.length - 1];
        if (parts.length > 1) {
            System.arraycopy(parts, 1, args, 0, parts.length - 1);
        }
        
        try {
            command.execute(args);
        } catch (Exception e) {
            System.out.println("§8[§cFoksWare§8] §7Ошибка при выполнении команды: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static Command getCommand(String name) {
        return commands.get(name.toLowerCase());
    }
    
    public static List<Command> getCommands() {
        return new ArrayList<>(commands.values());
    }
}
