package foksware.wtf.client.Utils.Font;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;

import java.awt.*;
import java.util.HashMap;

/**
 * Простая система шрифтов для рендеринга текста
 */
public class FontRenderer {
    
    private final float fontSize;
    private final boolean antiAlias;
    private final HashMap<String, Float> charWidths = new HashMap<>();
    
    public FontRenderer(float fontSize, boolean antiAlias) {
        this.fontSize = fontSize;
        this.antiAlias = antiAlias;
        initializeCharWidths();
    }
    
    private void initializeCharWidths() {
        // Инициализация ширины символов (упрощённо)
        for (char c = 32; c < 127; c++) {
            charWidths.put(String.valueOf(c), fontSize * 0.6f);
        }
    }
    
    /**
     * Рендерит строку текста в указанных координатах
     * @param text текст для отображения
     * @param x позиция X
     * @param y позиция Y
     * @param color цвет в формате ARGB
     * @param drawContext контекст отрисовки Minecraft
     */
    public void drawString(String text, float x, float y, int color, DrawContext drawContext) {
        MatrixStack matrices = drawContext.getMatrices();
        matrices.push();
        matrices.translate(x, y, 0);
        matrices.scale(fontSize / 9.0f, fontSize / 9.0f, 1.0f);
        
        drawContext.drawText(getMinecraftFont(), text, 0, 0, color, antiAlias);
        
        matrices.pop();
    }
    
    /**
     * Рендерит строку текста с кастомным цветом
     */
    public void drawString(String text, float x, float y, Color color, DrawContext drawContext) {
        int argb = (color.getAlpha() << 24) | (color.getRed() << 16) | 
                   (color.getGreen() << 8) | color.getBlue();
        drawString(text, x, y, argb, drawContext);
    }
    
    /**
     * Получает ширину строки текста
     */
    public float getStringWidth(String text) {
        float width = 0;
        for (char c : text.toCharArray()) {
            String key = String.valueOf(c);
            width += charWidths.getOrDefault(key, fontSize * 0.6f);
        }
        return width;
    }
    
    /**
     * Получает высоту шрифта
     */
    public float getFontHeight() {
        return fontSize;
    }
    
    /**
     * Центрирует текст относительно указанной X позиции
     */
    public void drawCenteredString(String text, float x, float y, int color, DrawContext drawContext) {
        float width = getStringWidth(text);
        drawString(text, x - width / 2, y, color, drawContext);
    }
    
    /**
     * Обрезает текст до максимальной ширины, добавляя многоточие
     */
    public String trimStringToWidth(String text, float maxWidth) {
        StringBuilder result = new StringBuilder();
        float currentWidth = 0;
        
        for (char c : text.toCharArray()) {
            String key = String.valueOf(c);
            float charWidth = charWidths.getOrDefault(key, fontSize * 0.6f);
            
            if (currentWidth + charWidth > maxWidth) {
                if (currentWidth + (fontSize * 0.6f * 3) <= maxWidth) {
                    result.append("...");
                }
                break;
            }
            
            result.append(c);
            currentWidth += charWidth;
        }
        
        return result.toString();
    }
    
    private net.minecraft.client.font.TextRenderer getMinecraftFont() {
        return net.minecraft.client.MinecraftClient.getInstance().textRenderer;
    }
}
