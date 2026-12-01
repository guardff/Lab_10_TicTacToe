import java.util.Scanner;

public class TicTacToe {

    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String[][] board = new String[ROWS][COLS];

    private static void clearBoard() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                board[r][c] = " ";
            }
        }
    }

    private static void printBoard() {
        System.out.println(" Current Board:");
        for (int r = 0; r < ROWS; r++) {
            System.out.println(" " + board[r][0] + " | " + board[r][1] + " | " + board[r][2]);
            if (r < ROWS - 1) System.out.println("---+---+---");
        }
        System.out.println();
    }

    private static boolean isValidMove(int row, int col) {
        return row >= 0 && row < ROWS &&
                col >= 0 && col < COLS &&
                board[row][col].equals(" ");
    }

    private static boolean isWin(String p) {
        return isRowWin(p) || isColWin(p) || isDiagonalWin(p);
    }

    private static boolean isRowWin(String p) {
        for (int r = 0; r < ROWS; r++) {
            if (board[r][0].equals(p) &&
                    board[r][1].equals(p) &&
                    board[r][2].equals(p)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isColWin(String p) {
        for (int c = 0; c < COLS; c++) {
            if (board[0][c].equals(p) &&
                    board[1][c].equals(p) &&
                    board[2][c].equals(p)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagonalWin(String p) {
        if (board[0][0].equals(p) &&
                board[1][1].equals(p) &&
                board[2][2].equals(p)) {
            return true;
        }
        if (board[0][2].equals(p) &&
                board[1][1].equals(p) &&
                board[2][0].equals(p)) {
            return true;
        }
        return false;
    }

    private static boolean isBoardFull() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (board[r][c].equals(" ")) return false;
            }
        }
        return true;
    }

    private static int[] getValidInput(Scanner sc) {
        while (true) {
            System.out.print("Enter row (0-2): ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
                continue;
            }
            int row = sc.nextInt();

            System.out.print("Enter column (0-2): ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
                continue;
            }
            int col = sc.nextInt();

            if (!isValidMove(row, col)) {
                System.out.println("Invalid move! Cell is taken or out of range.");
                continue;
            }

            return new int[]{row, col};
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        clearBoard();

        String currentPlayer = "X";

        while (true) {
            printBoard();
            System.out.println("Player " + currentPlayer + "'s turn.");

            int[] move = getValidInput(sc);
            board[move[0]][move[1]] = currentPlayer;

            if (isWin(currentPlayer)) {
                printBoard();
                System.out.println("Player " + currentPlayer + " wins!");
                break;
            }

            if (isBoardFull()) {
                printBoard();
                System.out.println("It's a draw!");
                break;
            }

            currentPlayer = currentPlayer.equals("X") ? "O" : "X";
        }

        sc.close();
    }
}
