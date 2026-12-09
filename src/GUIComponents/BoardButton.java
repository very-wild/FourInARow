package GUIComponents;

import javax.swing.*;
import java.awt.*;

public class BoardButton extends JButton {
    private Color playerColour = Color.decode("#F5A623");

    public BoardButton() {
        this.setPreferredSize(new Dimension(80, 70));
        this.setBackground(Color.DARK_GRAY);
        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        this.setOpaque(true);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); // smooth line edges

        int width = getWidth();
        int height = getHeight();

        int[] xPoints = {width / 2, width / 5, width * 4 / 5};
        int[] xPoints2 = {width / 2, width / 5, (int) (width * 2.5 / 5)};
        int[] yPoints = {height * 4 / 5, height / 5, height / 5};

        g2d.setColor(playerColour);
        g2d.fillPolygon(xPoints, yPoints, 3);

        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fillPolygon(xPoints2, yPoints, 3);

        g2d.setColor(Color.BLACK);
        g2d.drawPolygon(xPoints, yPoints, 3);
    }

    public void setArrowColour(Color color) {
        playerColour = color;
        revalidate();
        repaint();
    }
}
