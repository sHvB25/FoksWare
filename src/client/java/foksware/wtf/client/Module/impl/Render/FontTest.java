package foksware.wtf.client.Module.impl.Render;

import foksware.wtf.client.Events.Subscribe;
import foksware.wtf.client.Events.impl.Render2DEvent;
import foksware.wtf.client.FoksWareClient;
import foksware.wtf.client.Module.api.Module;
import foksware.wtf.client.Module.api.ModuleAnnotation;
import foksware.wtf.client.Module.api.impl.BooleanSetting;
import foksware.wtf.client.Module.api.impl.SliderSetting;
import foksware.wtf.client.Utils.Font.FontManager;
import foksware.wtf.client.Utils.Font.FontRenderer;

import static foksware.wtf.client.Module.api.ModuleColoumn.Render;
import static foksware.wtf.client.Utils.Client.IMinecraft.mc;

/**
 * Пример модуля демонстрирующий использование системы шрифтов
 */
@ModuleAnnotation(name = "FontTest", desc = "Тест системы шрифтов", type = Render)
public class FontTest extends Module {
    
    private final BooleanSetting customFont = new BooleanSetting("Custom Font", true);
    private final SliderSetting fontSize = new SliderSetting("Font Size", 12.0f, 8.0f, 32.0f, 1.0f);
    private final BooleanSetting showInfo = new BooleanSetting("Show Info", true);
    
    public FontTest() {
        addSetting(customFont);
        addSetting(fontSize);
        addSetting(showInfo);
    }
    
    @Override
    public void onEnable() {
        FoksWareClient.eventBus.register(this);
    }
    
    @Override
    public void onDisable() {
        FoksWareClient.eventBus.unregister(this);
    }
    
    @Subscribe
    public void onRender2D(Render2DEvent event) {
        if (mc.player == null || mc.getOverlayWidth() == 0) return;
        
        // Получаем шрифт из менеджера
        FontRenderer fontToUse = FontManager.getInstance().getFontOrDefault(FontManager.NORMAL);
        
        // Если включен кастомный шрифт, создаём его с нужным размером
        if (customFont.getValue()) {
            fontToUse = FontManager.getInstance().createCustomFont(
                "fonttest_custom",
                fontSize.getValue(),
                true
            );
        }
        
        int y = 10;
        int lineHeight = (int) fontToUse.getFontHeight() + 4;
        
        if (showInfo.getValue()) {
            // Рендерим информацию о FPS
            String fpsText = "FPS: " + mc.getCurrentFps();
            fontToUse.drawString(fpsText, 10, y, 0xFFFFFFFF, event.getDrawContext());
            y += lineHeight;
            
            // Рендерим информацию о игроке
            if (mc.player != null) {
                String coordsText = String.format("XYZ: %.2f, %.2f, %.2f", 
                    mc.player.getX(), mc.player.getY(), mc.player.getZ());
                fontToUse.drawString(coordsText, 10, y, 0xFFFFFFFF, event.getDrawContext());
                y += lineHeight;
                
                String healthText = String.format("Health: %.1f / %.1f", 
                    mc.player.getHealth(), mc.player.getMaxHealth());
                fontToUse.drawString(healthText, 10, y, 0xFFFFFFFF, event.getDrawContext());
                y += lineHeight;
            }
            
            // Центрированный текст
            String centeredText = "Font System Test";
            float screenWidth = mc.getOverlayWidth();
            fontToUse.drawCenteredString(centeredText, screenWidth / 2, 10, 0xFF00FF00, event.getDrawContext());
            
            // Пример обрезки текста
            String longText = "Это очень длинный текст который будет обрезан если не поместится";
            float maxWidth = screenWidth - 20;
            String trimmedText = fontToUse.trimStringToWidth(longText, maxWidth);
            int screenHeight = mc.getOverlayHeight();
            fontToUse.drawString(trimmedText, 10, screenHeight - 20, 0xFFFFAA00, event.getDrawContext());
        }
    }
}
