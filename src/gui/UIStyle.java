package gui;

import java.awt.*;
import javax.swing.*;

public class UIStyle {
    // Color Palette
    public static final Color COLOR_BG = new Color(0x12, 0x12, 0x12);       // Dark background
    public static final Color COLOR_CARD = new Color(0x1E, 0x1E, 0x1E);     // Panel/Card background
    public static final Color COLOR_ACCENT = new Color(0xBB, 0x86, 0xFC);   // Neon purple accent
    public static final Color COLOR_TEAL = new Color(0x03, 0xDA, 0xC6);     // Neon teal/green
    public static final Color COLOR_CORAL = new Color(0xCF, 0x66, 0x79);    // Pastel red/coral
    
    public static final Color COLOR_TEXT_HIGH = new Color(0xFF, 0xFF, 0xFF);
    public static final Color COLOR_TEXT_MID = new Color(0xB3, 0xB3, 0xB3);
    public static final Color COLOR_TEXT_LOW = new Color(0x75, 0x75, 0x75);
    
    // Fonts
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_LARGE_NUM = new Font("Segoe UI", Font.BOLD, 36);

    // Custom Rounded Panel
    public static class RoundedPanel extends JPanel {
        private final int cornerRadius;
        private final Color backgroundColor;

        public RoundedPanel(int radius, Color bgColor) {
            super();
            this.cornerRadius = radius;
            this.backgroundColor = bgColor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Dimension arcs = new Dimension(cornerRadius, cornerRadius);
            int width = getWidth();
            int height = getHeight();
            Graphics2D graphics = (Graphics2D) g;
            graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Draw panel background
            graphics.setColor(backgroundColor);
            graphics.fillRoundRect(0, 0, width - 1, height - 1, arcs.width, arcs.height);
        }
    }

    // Custom Styled Rounded Button
    public static class StyledButton extends JButton {
        private final Color normalColor;
        private final Color hoverColor;
        private final Color pressedColor;
        private boolean isHovered = false;

        public StyledButton(String text, Color baseColor) {
            super(text);
            this.normalColor = baseColor;
            this.hoverColor = lighten(baseColor, 0.15f);
            this.pressedColor = darken(baseColor, 0.15f);
            
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);
            setFont(FONT_BUTTON);
            setForeground(COLOR_TEXT_HIGH);
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    isHovered = true;
                    repaint();
                }
                @Override
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    isHovered = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            int width = getWidth();
            int height = getHeight();
            
            if (getModel().isPressed()) {
                g2.setColor(pressedColor);
            } else if (isHovered) {
                g2.setColor(hoverColor);
            } else {
                g2.setColor(normalColor);
            }
            
            g2.fillRoundRect(0, 0, width, height, 16, 16);
            
            // Draw Text
            FontMetrics fm = g2.getFontMetrics();
            int stringWidth = fm.stringWidth(getText());
            int stringHeight = fm.getAscent();
            g2.setColor(getForeground());
            g2.setFont(getFont());
            g2.drawString(getText(), (width - stringWidth) / 2, (height + stringHeight) / 2 - 2);
            
            g2.dispose();
        }
    }

    private static Color lighten(Color color, float fraction) {
        int r = Math.min((int)(color.getRed() * (1 + fraction)), 255);
        int g = Math.min((int)(color.getGreen() * (1 + fraction)), 255);
        int b = Math.min((int)(color.getBlue() * (1 + fraction)), 255);
        return new Color(r, g, b, color.getAlpha());
    }

    private static Color darken(Color color, float fraction) {
        int r = Math.max((int)(color.getRed() * (1 - fraction)), 0);
        int g = Math.max((int)(color.getGreen() * (1 - fraction)), 0);
        int b = Math.max((int)(color.getBlue() * (1 - fraction)), 0);
        return new Color(r, g, b, color.getAlpha());
    }
}
