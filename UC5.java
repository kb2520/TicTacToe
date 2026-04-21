import java.util.Random;
import java.util.Scanner;

public class UC5 {

    // Game state (UC2)
    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;

    // Board (UC1)
    static char[][] board = new char[3][3];

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // UC1
        initializeBoard();
        printBoard();

        // UC2
        tossAndAssignSymbols();
        displayTossResult();

        // UC3 + UC4 + UC5 combined
        int slot;
        int row, col;

        while (true) {
            slot = getUserSlot();                 // UC3
            int[] pos = convertSlotToIndex(slot); // UC4

            row = pos[0];
            col = pos[1];

            if (isValidMove(row, col)) {          // UC5
                break;
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }

        // Place move (basic implementation)
        board[row][col] = humanSymbol;

        System.out.println("\nBoard after your move:");
        printBoard();
    }

    // UC1: Initialize board
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    // UC1: Print board
    static void printBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // UC2: Toss logic
    static void tossAndAssignSymbols() {
        Random rand = new Random();
        int toss = rand.nextInt(2);

        if (toss == 0) {
            isHumanTurn = true;
            humanSymbol = 'X';
            computerSymbol = 'O';
        } else {
            isHumanTurn = false;
            humanSymbol = 'O';
            computerSymbol = 'X';
        }
    }

    // UC2: Display toss result
    static void displayTossResult() {
        System.out.println("\nToss Result:");
        if (isHumanTurn) {
            System.out.println("Human starts first.");
        } else {
            System.out.println("Computer starts first.");
        }

        System.out.println("Human Symbol: " + humanSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
    }

    // UC3: Get user input
    static int getUserSlot() {
        System.out.print("\nEnter slot (1-9): ");
        return sc.nextInt();
    }

    // UC4: Convert slot → row, col
    static int[] convertSlotToIndex(int slot) {
        int index = slot - 1;
        int row = index / 3;
        int col = index % 3;
        return new int[]{row, col};
    }

    // UC5: Validate move
    static boolean isValidMove(int row, int col) {

        // boundary check
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // empty cell check
        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }
}