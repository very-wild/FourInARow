package GUIComponents;

import javax.swing.*;
import java.awt.*;

public class CelebrationFrame extends JFrame {
    private Dimension screenSize;

    /**
     * Creates a new undecorated single colour frame with given fixed position.
     *
     * @param pos   Position of the frame.
     *              0 = top left, 1 = top right, 2 = bottom left, 3 = bottom right, default = center
     * @param color The colour of the player who won the round.
     */
    public CelebrationFrame(int pos, Color color) {
        screenSize = Toolkit.getDefaultToolkit().getScreenSize();

        this.setSize(screenSize.width / 5, screenSize.width / 5);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setUndecorated(true);

        this.getContentPane().setBackground(color);
        putLocation(pos);

        this.setVisible(true);
    }

    private void putLocation(int pos) {
        switch (pos) {
            case 0:
                this.setLocation(0, 0);
                break;
            case 1:
                this.setLocation(screenSize.width - this.getWidth(), 0);
                break;
            case 2:
                this.setLocation(0, screenSize.height - this.getHeight());
                break;
            case 3:
                this.setLocation(screenSize.width - this.getWidth(), screenSize.height - this.getHeight());
                break;
            default:
                this.setLocationRelativeTo(null);
                break;
        }
    }
}
