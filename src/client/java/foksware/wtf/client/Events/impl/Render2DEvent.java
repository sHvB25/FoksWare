package foksware.wtf.client.Events.impl;

import net.minecraft.client.gui.DrawContext;

public class Render2DEvent {
    private final DrawContext drawContext;
    
    public Render2DEvent(DrawContext drawContext) {
        this.drawContext = drawContext;
    }
    
    public DrawContext getDrawContext() {
        return drawContext;
    }
}
