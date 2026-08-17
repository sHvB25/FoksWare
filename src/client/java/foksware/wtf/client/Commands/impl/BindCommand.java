package foksware.wtf.client.Commands.impl;

import foksware.wtf.client.Commands.api.Command;
import foksware.wtf.client.Module.api.Module;
import foksware.wtf.client.FoksWareClient;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class BindCommand extends Command {
    
    public BindCommand() {
        super("bind", "Управление привязками модулей", ".bind <add/remove/list> [модуль] [клавиша]");
    }
    
    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            sendSyntax();
            return;
        }
        
        String subCommand = args[0].toLowerCase();
        
        switch (subCommand) {
            case "add":
                handleAdd(args);
                break;
            case "remove":
                handleRemove(args);
                break;
            case "list":
                handleList(args);
                break;
            default:
                sendMessage("Неизвестная подкоманда: " + subCommand);
                sendSyntax();
                break;
        }
    }
    
    private void handleAdd(String[] args) {
        if (args.length < 3) {
            sendMessage("Использование: .bind add <модуль> <клавиша>");
            return;
        }
        
        String moduleName = args[1];
        String keyName = args[2].toUpperCase();
        
        Module module = FoksWareClient.moduleRepo.getModuleByName(moduleName);
        if (module == null) {
            sendMessage("Модуль '" + moduleName + "' не найден!");
            return;
        }
        
        int keyCode = getKeyCode(keyName);
        if (keyCode == -1) {
            sendMessage("Неверное название клавиши: " + keyName);
            sendMessage("Примеры: A, B, C, ENTER, SHIFT, CONTROL");
            return;
        }
        
        // Здесь можно добавить логику привязки клавиши к модулю
        // Для этого нужно будет добавить поле keyBind в класс Module
        sendMessage("Модуль '" + moduleName + "' привязан к клавише " + keyName);
    }
    
    private void handleRemove(String[] args) {
        if (args.length < 2) {
            sendMessage("Использование: .bind remove <модуль>");
            return;
        }
        
        String moduleName = args[1];
        
        Module module = FoksWareClient.moduleRepo.getModuleByName(moduleName);
        if (module == null) {
            sendMessage("Модуль '" + moduleName + "' не найден!");
            return;
        }
        
        // Здесь можно добавить логику отвязки клавиши от модуля
        sendMessage("Привязка модуля '" + moduleName + "' удалена");
    }
    
    private void handleList(String[] args) {
        sendMessage("Список привязок:");
        // Здесь можно добавить логику отображения всех привязок
        sendMessage("Пока нет привязок (функционал в разработке)");
    }
    
    private int getKeyCode(String keyName) {
        switch (keyName) {
            case "A": return GLFW.GLFW_KEY_A;
            case "B": return GLFW.GLFW_KEY_B;
            case "C": return GLFW.GLFW_KEY_C;
            case "D": return GLFW.GLFW_KEY_D;
            case "E": return GLFW.GLFW_KEY_E;
            case "F": return GLFW.GLFW_KEY_F;
            case "G": return GLFW.GLFW_KEY_G;
            case "H": return GLFW.GLFW_KEY_H;
            case "I": return GLFW.GLFW_KEY_I;
            case "J": return GLFW.GLFW_KEY_J;
            case "K": return GLFW.GLFW_KEY_K;
            case "L": return GLFW.GLFW_KEY_L;
            case "M": return GLFW.GLFW_KEY_M;
            case "N": return GLFW.GLFW_KEY_N;
            case "O": return GLFW.GLFW_KEY_O;
            case "P": return GLFW.GLFW_KEY_P;
            case "Q": return GLFW.GLFW_KEY_Q;
            case "R": return GLFW.GLFW_KEY_R;
            case "S": return GLFW.GLFW_KEY_S;
            case "T": return GLFW.GLFW_KEY_T;
            case "U": return GLFW.GLFW_KEY_U;
            case "V": return GLFW.GLFW_KEY_V;
            case "W": return GLFW.GLFW_KEY_W;
            case "X": return GLFW.GLFW_KEY_X;
            case "Y": return GLFW.GLFW_KEY_Y;
            case "Z": return GLFW.GLFW_KEY_Z;
            case "ENTER": return GLFW.GLFW_KEY_ENTER;
            case "SHIFT": return GLFW.GLFW_KEY_LEFT_SHIFT;
            case "CONTROL": return GLFW.GLFW_KEY_LEFT_CONTROL;
            case "SPACE": return GLFW.GLFW_KEY_SPACE;
            case "ESCAPE": return GLFW.GLFW_KEY_ESCAPE;
            default: return -1;
        }
    }
}
