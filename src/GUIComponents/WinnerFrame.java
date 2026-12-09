package GUIComponents;

import javax.swing.*;
import java.awt.*;

public class WinnerFrame extends JFrame {

    // final frame for the celebration announcing the winner
    public WinnerFrame(Color color) {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

        this.setSize(screenSize.width / 5, screenSize.width / 12);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setUndecorated(true);

        this.getContentPane().setBackground(color);

        int x = screenSize.width / 2 - this.getWidth() / 2;
        int y = screenSize.height / 9 - this.getHeight() / 2;

        setWinnerLabel(color);

        this.setLocation(x, y);
        this.setVisible(true);
    }

    // creates the label with our winning text
    private void setWinnerLabel(Color c) {
        JLabel winnerLabel = new JLabel("", SwingConstants.CENTER);
        Font labelFont = winnerLabel.getFont();
        String labelText = (c.getRGB() == Color.decode("#F5A623").getRGB()) ? "Diese Runde hat SPIELER 1 gewonnen!" : "Diese Runde hat.. SPIELER 2 gewonnen!";

        winnerLabel.setBackground(c);

        winnerLabel.setFont(new Font(labelFont.getName(), Font.BOLD, (int) Math.round(labelFont.getSize() * 1.4)));
        winnerLabel.setText(labelText);
        winnerLabel.setOpaque(true);
        this.add(winnerLabel);
    }
}
