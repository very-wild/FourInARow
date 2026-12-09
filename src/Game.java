import GUIComponents.BoardButton;

import java.util.Random;
import javax.swing.*;

public class Game {
    private final GameGUI gui;
    private final GameData data;
    BoardButton[] buttons;

    public Game() {
        gui = new GameGUI();
        data = new GameData();

        setBoardSize(7, 6);

        gui.getBoardSizeSmall().addActionListener(e -> setBoardSize(6, 5));
        gui.getBoardSizeStandard().addActionListener(e -> setBoardSize(7, 6));
        gui.getBoardSizeBig().addActionListener(e -> setBoardSize(10, 8));
        gui.getResetMenuItem().addActionListener(e -> setBoardSize(gui.getCols(), gui.getRows()));
    }

    // used to set and reset the game board with given sizes
    private void setBoardSize(int cols, int rows) {
        gui.setBoardSize(cols, rows);
        data.setArraySize(cols, rows);
        data.setAmounntOfTurns(0);
        data.setCurrentPlayer(true);

        for (int i = 0; i < cols; i++) {
            int x = i;

            buttons = gui.getButtons();
            buttons[i].addActionListener(a -> {
                turn(x);
                for (BoardButton b : buttons) {
                    b.setArrowColour(data.getCurrentPlayer() ? GameData.PLAYER_ONE_COLOUR : GameData.PLAYER_TWO_COLOUR); // on button press - change button colour to accentuate current player turn order
                }
            });
        }
    }

    // handles turn logic - sets player tiles, counts turns and checks for winner
    // only called on player button press
    private void turn(int x) {
        boolean currentPlayer = data.getCurrentPlayer();
        int y = data.getMinY(x, gui.getRows());


        if (data.checkForColumn(x, gui.getRows())) {
            data.setFieldValue(x, y, currentPlayer);
            setFieldColor(x, y, currentPlayer);

            data.setCurrentPlayer(!currentPlayer);

            data.setAmounntOfTurns(data.getAmountOfTurns() + 1);

            if (data.getAmountOfTurns() % 10 == 0) {
                fiveRoundsRule();
            }

            checkForTheWinner();
        }
    }

    // changes a random taken tile to the opposing colour on each 5th turn ( 10th taken tile )
    // cant lead to an instant win
    private void fiveRoundsRule() {
        Random random = new Random();
        int x;
        int minY;

        // gets a random not empty column
        do {
            x = random.nextInt(gui.getCols());
            minY = data.getMinY(x, gui.getRows());
        } while (minY == gui.getRows() - 1);

        int interval = gui.getRows() - 1 - minY;
        int y = minY + 1 + random.nextInt(interval);

        boolean opponent = !data.getTilePlayer(x, y);

        data.setFieldValue(x, y, opponent);
        setFieldColor(x, y, opponent);

        // if it leads to a win, try again
        int winner = data.getWinner(gui.getRows(), gui.getCols());
        if (winner != 0) {
            data.setFieldValue(x, y, !opponent);
            setFieldColor(x, y, !opponent);
            fiveRoundsRule();
        }
    }

    // checks for winner
    // adds points and calls to reset the game board if needed
    private void checkForTheWinner() {
        int winner = data.getWinner(gui.getRows(), gui.getCols());

        if (winner == 1) {
            // yellow wins
            data.addPlayerPoint(!data.getCurrentPlayer());
            gui.getScoreMenu().setText(data.getPunktestand());

            gui.celebrateWinner(GameData.PLAYER_ONE_COLOUR);
            setBoardSize(gui.getCols(), gui.getRows());
        } else if (winner == 2) {
            // red wins
            data.addPlayerPoint(!data.getCurrentPlayer());
            gui.getScoreMenu().setText(data.getPunktestand());

            gui.celebrateWinner(GameData.PLAYER_TWO_COLOUR);
            setBoardSize(gui.getCols(), gui.getRows());
        } else if (data.getAmountOfTurns() > 6 * 7) {
            // no more empty tiles on the game board - restart
            setBoardSize(gui.getCols(), gui.getRows());
        }
    }

    // colours the desired tile in respective player colour
    private void setFieldColor(int x, int y, boolean currentPlayer) {
        if (currentPlayer) {
            gui.boardFields[y][x].animateCircle(GameData.PLAYER_ONE_COLOUR);
        } else {
            gui.boardFields[y][x].animateCircle(GameData.PLAYER_TWO_COLOUR);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Game::new);
    }
}