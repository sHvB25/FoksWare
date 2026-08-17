package foksware.wtf.client.Commands.api;

import net.minecraft.client.Minecraft;

public abstract class Command {
    protected final Minecraft mc = Minecraft.getInstance();
    
    private String name;
    private String description;
    private String syntax;
    
    public Command(String name, String description, String syntax) {
        this.name = name;
        this.description = description;
        this.syntax = syntax;
    }
    
    public abstract void execute(String[] args);
    
    public String getName() {
        return name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public String getSyntax() {
        return syntax;
    }
    
    protected void sendMessage(String message) {
        if (mc.player != null) {
            mc.player.sendSystemMessage(net.minecraft.network.chat.Component.literal("§8[§cFoksWare§8] §7" + message));
        }
    }
    
    protected void sendSyntax() {
        sendMessage("Использование: " + syntax);
    }
}
