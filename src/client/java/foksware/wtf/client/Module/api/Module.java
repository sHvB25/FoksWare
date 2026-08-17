package foksware.wtf.client.Module.api;

import foksware.wtf.client.FoksWareClient;
import foksware.wtf.client.Module.api.impl.Setting;

import java.util.ArrayList;
import java.util.List;

public class Module {
    private String name;
    private String desc;
    private ModuleColoumn coloumn;
    private boolean toggled;
    protected final List<Setting<?>> settings = new ArrayList<>();

    public void onEnable() {}
    public void onDisable() {}
    public void onTick() {}
    public void onRender2D() {}
    public void onRender3D() {}



    public Module() {
        if (this.getClass().isAnnotationPresent(ModuleAnnotation.class)) {
            ModuleAnnotation anno = this.getClass().getAnnotation(ModuleAnnotation.class);
            this.name = anno.name();
            this.desc = anno.desc();
            this.coloumn = anno.type();
        } else {
            System.out.println("Хуйня переделывай");
        }
    }

    protected void addSetting(Setting<?> setting) {
        settings.add(setting);
    }

    public void toggle() {
        this.toggled = !this.toggled;
        if (this.toggled) {
            onEnable();
        } else {
            onDisable();
        }
    }

    public void init() {
        FoksWareClient.eventBus.register(this);
    }
    public void destroy() {
        FoksWareClient.eventBus.unregister(this); //1944
    }

        public String getName() { return name; }
        public String getDesc() { return desc; }
        public ModuleColoumn getColoumn() { return coloumn; }
        public boolean isToggled() { return toggled; }
        public void setToggled(boolean toggled) { this.toggled = toggled; }
        public List<Setting<?>> getSettings() { return settings; }



}

