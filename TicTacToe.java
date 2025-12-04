import java.util.Scanner;
import java.util.Random;

public class TicTacToe {

    // ANSI Colors
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String CYAN = "\u001B[36m";
    public static final String RESET = "\u001B[0m";

    static char[][] board = new char[3][3];
    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();
    static int difficulty = 2; // default Medium

    public static void main(String[] args) {
        showTitleScreen();

        boolean playAgain = true;
        while (playAgain) {
            selectDifficulty();
            resetBoard();
            playGame();
            playAgain = askReplay();
        }

        System.out.println(CYAN + "Thanks for playing!" + RESET);
    }

    // -----------------------------
    // Start / Title Screen
    // -----------------------------
    public static void showTitleScreen() {
        System.out.println(CYAN + "========================================" + RESET);
        System.out.println(CYAN + "          TIC TAC TOE - JAVA            " + RESET);
        System.out.println(CYAN + "        Player vs Computer              " + RESET);
        System.out.println(CYAN + "========================================" + RESET);
        System.out.println("Instructions:");
        System.out.println("- Enter row and column numbers (1-3)");
        System.out.println("- Choose a difficulty level");
        System.out.println("- Press Enter to start the game...");
        sc.nextLine(); // Wait for Enter
        sc.nextLine(); // Consume leftover newline
    }

    // -----------------------------
    // Select Difficulty
    // -----------------------------
    public static void selectDifficulty() {
        System.out.println("Select difficulty:");
        System.out.println("1 - Easy");
        System.out.println("2 - Medium");
        System.out.println("3 - Hard (Unbeatable)");
        int choice = 0;
        while (true) {
            System.out.print("Enter choice (1-3): ");
            choice = sc.nextInt();
            if (choice >= 1 && choice <= 3) break;
            System.out.println(RED + "Invalid choice. Try again." + RESET);
        }
        difficulty = choice;
        System.out.println(CYAN + "Difficulty set to: " +
                (difficulty == 1 ? "Easy" : difficulty == 2 ? "Medium" : "Hard") + RESET);
    }

    // -----------------------------
    // Main Game Loop
    // -----------------------------
    public static void playGame() {
        boolean playerTurn = true;

        while (true) {
            printBoard();

            if (playerTurn) {
                playerMove();
                if (hasWon('X')) {
                    printBoard();
                    System.out.println(GREEN + "You WIN!" + RESET);
                    break;
                }
            } else {
                computerMove();
                if (hasWon('O')) {
                    printBoard();
                    System.out.println(RED + "Computer WINS!" + RESET);
                    break;
                }
            }

            if (isBoardFull()) {
                printBoard();
                System.out.println(CYAN + "It's a DRAW!" + RESET);
                break;
            }

            playerTurn = !playerTurn;
        }
    }

    // -----------------------------
    // Replay Option
    // -----------------------------
    public static boolean askReplay() {
        System.out.print("Play again? (y/n): ");
        String answer = sc.next().toLowerCase();
        return answer.equals("y");
    }

    // -----------------------------
    // Reset Board
    // -----------------------------
    public static void resetBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = ' ';
    }

    // -----------------------------
    // Print Board with Coordinates
    // -----------------------------
    public static void printBoard() {
        System.out.println("\n   1   2   3"); // Column numbers
        for (int i = 0; i < 3; i++) {
            System.out.print((i + 1) + "  "); // Row number
            for (int j = 0; j < 3; j++) {
                System.out.print(color(board[i][j]));
                if (j < 2) System.out.print(" | ");
            }
            System.out.println();
            if (i < 2) System.out.println("  ---+---+---"); // Row separator
        }
        System.out.println();
    }

    public static String color(char c) {
        if (c == 'X') return GREEN + c + RESET;
        if (c == 'O') return RED + c + RESET;
        return " ";
    }

    // -----------------------------
    // Player Move
    // -----------------------------
    public static void playerMove() {
        int row, col;
        while (true) {
            System.out.print("Enter your move (row and column: 1-3 1-3): ");
            row = sc.nextInt() - 1;
            col = sc.nextInt() - 1;

            if (row >= 0 && row < 3 && col >= 0 && col < 3) {
                if (board[row][col] == ' ') {
                    board[row][col] = 'X';
                    break;
                }
            }
            System.out.println(RED + "Invalid move. Try again." + RESET);
        }
    }

    // -----------------------------
    // Computer Move (Difficulty)
    // -----------------------------
    public static void computerMove() {
        switch (difficulty) {
            case 1: // Easy
                easyMove();
                break;
            case 2: // Medium
                if (!tryToWinOrBlock('O') && !tryToWinOrBlock('X')) {
                    easyMove();
                }
                break;
            case 3: // Hard
                int[] bestMove = minimaxMove();
                board[bestMove[0]][bestMove[1]] = 'O';
                break;
        }
    }

    public static void easyMove() {
        int row, col;
        while (true) {
            row = rand.nextInt(3);
            col = rand.nextInt(3);
            if (board[row][col] == ' ') {
                board[row][col] = 'O';
                break;
            }
        }
    }

    public static boolean tryToWinOrBlock(char symbol) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    board[i][j] = symbol;
                    if (hasWon(symbol)) {
                        if (symbol == 'X') board[i][j] = 'O'; // block player
                        return true;
                    }
                    board[i][j] = ' ';
                }
            }
        }
        return false;
    }

    // -----------------------------
    // Win Check
    // -----------------------------
    public static boolean hasWon(char symbol) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) return true;
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol) return true;
        }
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) return true;
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) return true;
        return false;
    }

    // -----------------------------
    // Check if board is full
    // -----------------------------
    public static boolean isBoardFull() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ') return false;
        return true;
    }

    // -----------------------------
    // Minimax Algorithm (Hard AI)
    // -----------------------------
    public static int[] minimaxMove() {
        int bestScore = Integer.MIN_VALUE;
        int[] move = new int[2];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    board[i][j] = 'O';
                    int score = minimax(false);
                    board[i][j] = ' ';
                    if (score > bestScore) {
                        bestScore = score;
                        move[0] = i;
                        move[1] = j;
                    }
                }
            }
        }
        return move;
    }

    public static int minimax(boolean isMaximizing) {
        if (hasWon('O')) return 1;
        if (hasWon('X')) return -1;
        if (isBoardFull()) return 0;

        if (isMaximizing) {
            int bestScore = Integer.MIN_VALUE;
            for (int i = 0; i < 3; i++)
                for (int j = 0; j < 3; j++)
                    if (board[i][j] == ' ') {
                        board[i][j] = 'O';
                        int score = minimax(false);
                        board[i][j] = ' ';
                        bestScore = Math.max(score, bestScore);
                    }
            return bestScore;
        } else {
            int bestScore = Integer.MAX_VALUE;
            for (int i = 0; i < 3; i++)
                for (int j = 0; j < 3; j++)
                    if (board[i][j] == ' ') {
                        board[i][j] = 'X';
                        int score = minimax(true);
                        board[i][j] = ' ';
                        bestScore = Math.min(score, bestScore);
                    }
            return bestScore;
        }
    }
}
