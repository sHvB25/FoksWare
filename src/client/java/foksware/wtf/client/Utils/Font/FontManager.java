package foksware.wtf.client.Utils.Font;

import java.awt.*;
import java.util.HashMap;

/**
 * Менеджер шрифтов - управляет различными экземплярами FontRenderer
 * Позволяет легко переключаться между разными размерами и стилями шрифтов
 */
public class FontManager {
    
    private static FontManager instance;
    
    private final HashMap<String, FontRenderer> fonts = new HashMap<>();
    
    // Предопределённые размеры шрифтов
    public static final String SMALL = "small";
    public static final String NORMAL = "normal";
    public static final String MEDIUM = "medium";
    public static final String LARGE = "large";
    public static final String XLARGE = "xlarge";
    
    private FontManager() {
        // Инициализация стандартных шрифтов
        registerFont(SMALL, new FontRenderer(8.0f, true));
        registerFont(NORMAL, new FontRenderer(9.0f, true));
        registerFont(MEDIUM, new FontRenderer(12.0f, true));
        registerFont(LARGE, new FontRenderer(16.0f, true));
        registerFont(XLARGE, new FontRenderer(24.0f, true));
    }
    
    public static FontManager getInstance() {
        if (instance == null) {
            instance = new FontManager();
        }
        return instance;
    }
    
    /**
     * Регистрирует новый шрифт с указанным именем
     */
    public void registerFont(String name, FontRenderer font) {
        fonts.put(name, font);
    }
    
    /**
     * Получает шрифт по имени
     * @param name имя шрифта
     * @return FontRenderer или null если не найден
     */
    public FontRenderer getFont(String name) {
        return fonts.get(name);
    }
    
    /**
     * Получает шрифт по имени или возвращает шрифт по умолчанию если не найден
     */
    public FontRenderer getFontOrDefault(String name) {
        FontRenderer font = fonts.get(name);
        return font != null ? font : fonts.get(NORMAL);
    }
    
    /**
     * Создаёт и регистрирует кастомный шрифт
     * @param name имя для регистрации
     * @param fontSize размер шрифта
     * @param antiAlias сглаживание
     */
    public FontRenderer createCustomFont(String name, float fontSize, boolean antiAlias) {
        FontRenderer font = new FontRenderer(fontSize, antiAlias);
        registerFont(name, font);
        return font;
    }
    
    /**
     * Удаляет зарегистрированный шрифт
     */
    public void unregisterFont(String name) {
        if (!SMALL.equals(name) && !NORMAL.equals(name) && 
            !MEDIUM.equals(name) && !LARGE.equals(name) && !XLARGE.equals(name)) {
            fonts.remove(name);
        }
    }
    
    /**
     * Проверяет是否存在ние шрифта
     */
    public boolean hasFont(String name) {
        return fonts.containsKey(name);
    }
}
