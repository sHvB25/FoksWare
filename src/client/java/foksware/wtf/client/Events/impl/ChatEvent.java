package foksware.wtf.client.Events.impl;

import foksware.wtf.client.Events.Event;

public class ChatEvent extends Event {
    private String message;
    private boolean cancelled;
    
    public ChatEvent(String message) {
        this.message = message;
        this.cancelled = false;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public boolean isCancelled() {
        return cancelled;
    }
    
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }
}
