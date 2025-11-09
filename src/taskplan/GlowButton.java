package taskplan;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Custom rounded button with soft glow on hover.
 */
public class GlowButton extends JButton {
    private final Color base;
    private boolean hover = false;
    private final int arc = 22;

    public GlowButton(String text, Color base) {
        super(text);
        this.base = base;
        setContentAreaFilled(false);
        setFocusPainted(false);
        setForeground(new Color(30, 30, 30));
        setFont(new Font("Segoe UI", Font.PLAIN, 14));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setOpaque(false);
        setBorderPainted(false);
        setMargin(new Insets(8, 14, 8, 14));

        addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { hover = true; repaint(); }
            @Override public void mouseExited(MouseEvent e)  { hover = false; repaint(); }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        int w = getWidth(), h = getHeight();
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // subtle shadow / glow area (very low opacity)
        if (hover) {
            Color glow = new Color(base.getRed(), base.getGreen(), base.getBlue(), 30);
            g2.setPaint(new RadialGradientPaint(new Point(w/2, h/2),
                    Math.max(w,h)/1.2f,
                    new float[]{0f, 1f},
                    new Color[]{glow, new Color(255,255,255,0)}));
            g2.fillRoundRect(-6, -6, w+12, h+12, arc+8, arc+8);
        }

        // button body: gentle gradient
        Color top = base.brighter();
        Color bottom = base.darker();
        if (hover) {
            top = top.brighter();
            bottom = bottom.brighter();
        }
        g2.setPaint(new GradientPaint(0, 0, top, 0, h, bottom));
        g2.fillRoundRect(0, 0, w, h, arc, arc);

        // subtle inner border
        g2.setColor(new Color(255,255,255,50));
        g2.setStroke(new BasicStroke(1.2f));
        g2.drawRoundRect(0, 0, w-1, h-1, arc, arc);

        // draw text centered
        FontMetrics fm = g2.getFontMetrics();
        Rectangle r = new Rectangle(0,0,w,h);
        String text = getText();
        int tx = r.x + (r.width - fm.stringWidth(text)) / 2;
        int ty = r.y + ((r.height - fm.getHeight()) / 2) + fm.getAscent();
        g2.setColor(getForeground());
        g2.drawString(text, tx, ty);

        g2.dispose();
    }
}
