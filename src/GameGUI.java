import GUIComponents.BoardButton;
import GUIComponents.BoardLabel;
import GUIComponents.CelebrationFrame;
import GUIComponents.WinnerFrame;

import javax.swing.*;
import java.awt.*;

public class GameGUI extends JFrame {
    // standard four in a row game board size
    private int rows = 6;
    private int cols = 7;

    // menu bar components
    private JMenuItem boardSizeSmall;
    private JMenuItem boardSizeStandard;
    private JMenuItem boardSizeBig;
    private JMenuItem resetMenuItem;
    private JLabel scoreMenu;

    private BoardButton[] boardButtons; // buttons to occupy tiles for the player
    private JPanel boardButtonsPanel;

    BoardLabel[][] boardFields; // valid tiles for players to occupy
    private JPanel boardFieldsPanel;

    public GameGUI() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

        this.setTitle("Jetzt spielen: Vier Gewinnt");
        this.setSize(screenSize.width / 3, screenSize.width / 3);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
        this.setUndecorated(true);

        setupMenubar();
        setupBoardButtons();
        setupBoardFields();

        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    // creates the menu bar along with its components
    private void setupMenubar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu settingsMenu = new JMenu("Optionen");

        JMenu boardSizeMenu = new JMenu("Spielfeldgröße");
        settingsMenu.add(boardSizeMenu);

        boardSizeSmall = new JMenuItem("6x5");
        boardSizeStandard = new JMenuItem("7x6");
        boardSizeBig = new JMenuItem("10x8");

        boardSizeMenu.add(boardSizeSmall);
        boardSizeMenu.add(boardSizeStandard);
        boardSizeMenu.add(boardSizeBig);

        resetMenuItem = new JMenuItem("Spiel zurücksetzen");
        settingsMenu.add(resetMenuItem);

        JMenuItem exitMenuItem = new JMenuItem("Schließen");
        exitMenuItem.addActionListener(e -> System.exit(0));
        settingsMenu.add(exitMenuItem);

        scoreMenu = new JLabel("Spielstand: 0 | 0");

        JButton exitButton = new JButton("X");
        exitButton.setFocusPainted(false);
        exitButton.setBorderPainted(false);
        exitButton.setContentAreaFilled(false);
        exitButton.addActionListener(e -> System.exit(0));

        menuBar.add(settingsMenu);
        menuBar.add(Box.createHorizontalGlue()); // takes up the middle part so the following items will be on the right
        menuBar.add(scoreMenu);
        menuBar.add(exitButton);
        this.setJMenuBar(menuBar);
    }

    private void setupBoardButtons() {
        boardButtonsPanel = new JPanel();
        boardButtonsPanel.setLayout(new GridLayout(1, cols));
        boardButtonsPanel.setBackground(Color.GRAY);

        boardButtons = new BoardButton[cols];
        for (int col = 0; col < cols; col++) {
            boardButtons[col] = new BoardButton();
            boardButtonsPanel.add(boardButtons[col]);
        }

        this.add(boardButtonsPanel, BorderLayout.NORTH);
    }

    private void setupBoardFields() {
        boardFieldsPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;

                GradientPaint gradient = new GradientPaint(0, 0, Color.decode("#3E5973"), 0, getHeight(), Color.decode("#536D84"));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        boardFieldsPanel.setLayout(new GridLayout(rows, cols, 8, 8));
        boardFieldsPanel.setBorder(BorderFactory.createEmptyBorder(7, 4, 4, 4));
        boardFieldsPanel.setBackground(Color.decode("#536d84"));

        boardFields = new BoardLabel[rows][cols];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                boardFields[row][col] = new BoardLabel();
                boardFieldsPanel.add(boardFields[row][col]);
            }
        }

        this.add(boardFieldsPanel, BorderLayout.CENTER);
    }

    public void resetBoard() {
        this.remove(boardFieldsPanel);
        this.remove(boardButtonsPanel);
        setupBoardButtons();
        setupBoardFields();

        this.revalidate();
        this.repaint();
    }

    public void setBoardSize(int c, int r) {
        cols = c;
        rows = r;

        resetBoard();
    }

    // creates a new thread for a small victory animation
    // 4 windows in each corner and one atop the game board to announce the winner
    public void celebrateWinner(Color color) {
        new Thread(() -> {
            try {
                int timer = 600;
                JFrame celebrationFrameTL = new CelebrationFrame(0, color);
                Thread.sleep(timer);
                JFrame celebrationFrameTR = new CelebrationFrame(1, color);
                Thread.sleep(timer);
                JFrame celebrationFrameBL = new CelebrationFrame(2, color);
                Thread.sleep(timer);
                JFrame celebrationFrameBR = new CelebrationFrame(3, color);
                Thread.sleep((long) (timer * 1.5));
                JFrame winnerFrame = new WinnerFrame(color);

                Thread.sleep(timer * 5);
                celebrationFrameTL.dispose();
                celebrationFrameTR.dispose();
                celebrationFrameBL.dispose();
                celebrationFrameBR.dispose();
                winnerFrame.dispose();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }

    public BoardButton[] getButtons() {
        return boardButtons;
    }

    public int getCols() {
        return cols;
    }

    public int getRows() {
        return rows;
    }

    public JMenuItem getBoardSizeSmall() {
        return boardSizeSmall;
    }

    public JMenuItem getBoardSizeStandard() {
        return boardSizeStandard;
    }

    public JMenuItem getBoardSizeBig() {
        return boardSizeBig;
    }

    public JMenuItem getResetMenuItem() {
        return resetMenuItem;
    }

    public JLabel getScoreMenu() {
        return scoreMenu;
    }
}
