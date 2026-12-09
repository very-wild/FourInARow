import java.awt.*;

public class GameData {
    private int[][] fieldData; // tracks which field has been taken by which player ( 1 = p1, 2 = p2 )
    private int amountOfTurns = 0;
    private boolean currentPlayer = true; // tracks which player has the current turn ( true = p1, false = p2 )

    // player colours complementary to the game board fitting the original game ( matte yellow / red )
    public static final Color PLAYER_ONE_COLOUR = Color.decode("#F5A623");
    public static final Color PLAYER_TWO_COLOUR = Color.decode("#E84A5F");

    private int playerOnePoints;
    private int playerTwoPoints;

    // initiates @param fieldData.
    // also used to reset tracked tiles in case of a win or reset
    public void setArraySize(int cols, int rows) {
        fieldData = new int[cols][rows];
    }


    // returns the lowest free position
    public int getMinY(int x, int rows) {
        for (int i = rows - 1; i >= 0; i--) {
            if (fieldData[x][i] == 0) {
                return i;
            }
        }
        return 0;
    }

    // saves taken fields in @param fieldData[][] - 1 = p1, 2 = p2
    public void setFieldValue(int x, int y, boolean currentPlayer) {
        if (currentPlayer) {
            fieldData[x][y] = 1;
        } else {
            fieldData[x][y] = 2;
        }
    }

    // checks and returns for the winner - 0 = no winner yet, 1 = p1 won, 2 = p2 won
    public int getWinner(int rows, int cols) {
        for (int x = 0; x < cols; x++) {
            for (int y = 0; y < rows; y++) {
                if (fieldData[x][y] == 0) {
                    continue;
                }
                // Horizontal
                if (x <= cols - 4 &&
                        fieldData[x + 1][y] == fieldData[x][y] &&
                        fieldData[x + 2][y] == fieldData[x][y] &&
                        fieldData[x + 3][y] == fieldData[x][y]) {
                    return fieldData[x][y];
                }
                // Vertical
                if (y <= rows - 4 &&
                        fieldData[x][y + 1] == fieldData[x][y] &&
                        fieldData[x][y + 2] == fieldData[x][y] &&
                        fieldData[x][y + 3] == fieldData[x][y]) {
                    return fieldData[x][y];
                }
                // Diagonal /
                if (x <= cols - 4 && y >= 3 &&
                        fieldData[x + 1][y - 1] == fieldData[x][y] &&
                        fieldData[x + 2][y - 2] == fieldData[x][y] &&
                        fieldData[x + 3][y - 3] == fieldData[x][y]) {
                    return fieldData[x][y];
                }
                // Diagonal \
                if (x <= cols - 4 && y <= rows - 4 &&
                        fieldData[x + 1][y + 1] == fieldData[x][y] &&
                        fieldData[x + 2][y + 2] == fieldData[x][y] &&
                        fieldData[x + 3][y + 3] == fieldData[x][y]) {
                    return fieldData[x][y];
                }
            }
        }

        return 0;
    }

    // checks to see if there is an available free tile in column
    public boolean checkForColumn(int x, int rows) {
        for (int i = rows - 1; i >= 0; i--) {
            if (fieldData[x][i] == 0) {
                return true;
            } else if (i == 0) {
                return false;
            }
        }

        return true;
    }

    public void addPlayerPoint(boolean p) {
        if (p) {
            playerOnePoints++;
        } else {
            playerTwoPoints++;
        }
    }

    public String getPunktestand() {
        return "Spielstand: " + playerOnePoints + " | " + playerTwoPoints;
    }

    public boolean getCurrentPlayer() {
        return currentPlayer;
    }

    // returns which player has taken over the tile at @param x, y similar to @param currentPlayer
    public boolean getTilePlayer(int x, int y) {
        return fieldData[x][y] == 1;
    }

    public int getAmountOfTurns() {
        return amountOfTurns;
    }

    public void setAmounntOfTurns(int i) {
        amountOfTurns = i;
    }

    public void setCurrentPlayer(boolean player) {
        currentPlayer = player;
    }
}
