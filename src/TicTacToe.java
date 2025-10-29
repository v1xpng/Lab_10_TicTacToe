import java.util.Scanner;

public class TicTacToe {

    private static final int ROW = 3;
    private static final int COL = 3;
    private static String[][] board = new String[ROW][COL];
    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        boolean playAgain;
        String player;

        do {
            clearBoard();
            player = "X";
            int moveCount = 0;
            boolean gameOver = false;

            while (!gameOver) {
                display();

                int row = SafeInput.getRangedInt(in, player + " enter your ROW", 1, 3) - 1;
                int col = SafeInput.getRangedInt(in, player + " enter your COL", 1, 3) - 1;

                while (!isValidMove(row, col)) {
                    System.out.println("This spot is taken! Try again...");
                    row = SafeInput.getRangedInt(in, player + " enter your ROW", 1, 3) - 1;
                    col = SafeInput.getRangedInt(in, player + " enter your COL", 1, 3) - 1;
                }

                board[row][col] = player;
                moveCount++;

                if (moveCount >= 5 && isWin(player)) {
                    display();
                    System.out.println(player + " wins!");
                    gameOver = true;
                } else if (moveCount == 9) {
                    display();
                    System.out.println("Its a tie!");
                    gameOver = true;
                } else {
                    player = (player.equals("X")) ? "O" : "X";
                }
            }
            playAgain = SafeInput.getYNConfirm(in, "Play again?");
        }
        while (playAgain);
        System.out.println("Thank you for playing!");
    }

    private static void clearBoard() {
        for (int r = 0; r < ROW; r++) {
            for (int c = 0; c < COL; c++) {
                board[r][c] = " ";
            }
        }
    }

    private static void display() {
        System.out.println();
        for (int r = 0; r < ROW; r++) {
            System.out.print(" ");
            for (int c = 0; c < COL; c++) {
                System.out.print(board[r][c]);
                if (c < COL - 1) System.out.print(" | ");
            }
            System.out.println();
            if (r < ROW - 1) System.out.println("---+---+---");
        }
        System.out.println();
    }

    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }

    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
    }

    private static boolean isRowWin(String player) {
        for (int r = 0; r < ROW; r++) {
            if (board[r][0].equals(player) && board[r][1].equals(player) && board[r][2].equals(player))
                return true;
        }
        return false;
    }

    private static boolean isColWin(String player) {
        for (int c = 0; c < COL; c++) {
            if (board[0][c].equals(player) && board[1][c].equals(player) && board[2][c].equals(player))
                return true;
        }
        return false;
    }

    private static boolean isDiagonalWin(String player) {
        return (board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player)) ||
                (board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player));
    }
}

