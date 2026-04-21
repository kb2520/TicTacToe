import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    // Game state variables (UC2)
    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;

    // Board (UC1)
    static char[][] board = new char[3][3];

    public static void main(String[] args) {

        initializeBoard();     // UC1
        printBoard();          // UC1

        tossAndAssignSymbols(); // UC2
        displayTossResult();    // UC2

        int slot = getUserSlot(); // UC3
        System.out.println("Slot entered: " + slot);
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
        int slot = sc.nextInt();

        return slot;
    }
}