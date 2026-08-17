package foksware.wtf.client.Module.api;

import foksware.wtf.client.Commands.api.CommandManager;
import foksware.wtf.client.Module.impl.Movement.Sprint;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientChatMessageEvents;
import net.minecraft.client.Minecraft;

import java.util.ArrayList;
import java.util.List;


public class ModuleRepo {
    List<Module> modules = new ArrayList<>();
    private final Minecraft mc = Minecraft.getInstance();

    public void init() {
        modules.add(new Sprint());
        
        // Инициализация команд
        CommandManager.init();
        
        // Регистрация обработчика сообщений чата для команд
        ClientChatMessageEvents.ALLOW_CLIENT.register((message) -> {
            if (message.startsWith(".")) {
                CommandManager.executeCommand(message.substring(1)); // Убираем точку
                return false; // Отменяем отправку сообщения в чат
            }
            return true;
        });
    }

    public Module getModuleByName(String name) {
        for (Module module : modules) {
            if (module.getName().equalsIgnoreCase(name)) {
                return module;
            }
        }
        return null;
    }


    @SuppressWarnings("unchecked")
    public <T extends Module> T getModule(Class<T> clazz) {
        for (Module module : modules) {
            if (module.getClass().equals(clazz)) {
                return (T) module;
            }
        }
        return null;
    }



    public List<Module> getModules() {
        return modules;
    }
    //здесь тоже вроед ворк
    //бля панчур ну ты даун нахуй ты все в одном файле написал сука я спастить не могу без негатива
    //СУПЕР БОЛЬШАЯ ОБНОВА КОТОРУЮ Я БЛАГОПОЛУЧНО СПАСТИЛ У КВЕН 3.7 ПЛЮС
}
