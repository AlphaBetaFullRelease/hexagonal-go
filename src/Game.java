import java.util.Arrays;

public class Game {
    private int[][] board;
    private int sideLength;
    private int player; // 1 or 2

    public Game(Size size) {
        // setting up the board
        this.sideLength = switch(size) {
            case SMALL -> 5;
            case MEDIUM -> 8;
            case LARGE -> 11;
        };

        board = new int[2 * sideLength - 1][2 * sideLength - 1];

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (i < sideLength - 1) {
                    if (j >= sideLength + i) {
                        board[i][j] = -1; // -1 denoting an out of bounds intersection
                    }
                } else if (i >= sideLength) {
                    if (j <= i - sideLength) {
                        board[i][j] = -1;
                    }
                }
            }
        }

        player = 1;
    }

    public int getStone(int row, int col) {
        return board[row][col];
    }

    public boolean placeStone(int row, int col) {
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false;
        }

        if (board[row][col] == 0) {
            board[row][col] = player;
            swapPlayer();

            // TODO: Check liberties
            // If a group of stones is killed after a move, the group must be adjacent to the most recently placed stone.
            // Thus, we only need to check the liberties of the up to 6 groups adjacent to the last stone
            return true;
        } else {
            return false;
        }
    }

    private void swapPlayer() {
        player = (player == 1) ? 2 : 1;
    }

    public int getSideLength() {
        return sideLength;
    }

    public enum Size {
        SMALL,
        MEDIUM,
        LARGE
    }
}
