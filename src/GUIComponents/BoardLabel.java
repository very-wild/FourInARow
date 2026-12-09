package GUIComponents;

import javax.swing.*;
import java.awt.*;

public class BoardLabel extends JLabel {
    private int width;
    private int height;
    private int circleWidth;
    private Color circleColour = Color.decode("#3E5973");

    public BoardLabel() {
        this.setPreferredSize(new Dimension(80, 80));
        this.setBackground(Color.decode("#36454F"));                                            // charcoal background
        this.setBorder(BorderFactory.createLineBorder(Color.decode("#536D84"), 1));     // palette lighter blue border

        this.setOpaque(true);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); // smooth line edges

        width = this.getWidth();
        height = this.getHeight();
        circleWidth = getCircleWidth();

        int x = (width - circleWidth) / 2;
        int y = (height - circleWidth) / 2;

        g2d.setColor(circleColour);
        g2d.fillOval(x, y, circleWidth, circleWidth);
    }

    public void animateCircle(Color color) {
        int cWidth = circleWidth;
        circleColour = color;

        // animation thread - smaller circle to base
        new Thread(() -> {
            try {
                for (double i = 5; i > 0; i--) {
                    circleWidth = cWidth / (int) i;
                    revalidate();
                    repaint();
                    Thread.sleep(20);
                }

                circleWidth = cWidth;
                revalidate();
                repaint();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }

    private int getCircleWidth() {
        return (circleWidth == 0) ? (int) (Math.min(width, height) * 0.75) : circleWidth;
    }
}