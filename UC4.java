import java.util.Random;
import java.util.Scanner;

public class UC4 {

    // Game state (UC2)
    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;

    // Board (UC1)
    static char[][] board = new char[3][3];

    public static void main(String[] args) {

        // UC1
        initializeBoard();
        printBoard();

        // UC2
        tossAndAssignSymbols();
        displayTossResult();

        // UC3
        int slot = getUserSlot();

        // UC4
        int[] position = convertSlotToIndex(slot);
        int row = position[0];
        int col = position[1];

        System.out.println("You selected -> Row: " + row + ", Column: " + col);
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
        System.out.println("Empty Tic-Tac-Toe Board:");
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
        int toss = rand.nextInt(2); // 0 or 1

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
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter a slot number (1-9): ");
        return sc.nextInt();
    }

    // UC4: Convert slot to row & column
    static int[] convertSlotToIndex(int slot) {
        int index = slot - 1; // convert to 0-based

        int row = index / 3;
        int col = index % 3;

        return new int[]{row, col};
    }
}