import java.util.Scanner;
import java.util.Random;

public class Game2048 {

    public static final int SIZE = 4;
    public static final char MOVE_LEFT = 'A';
    public static final char MOVE_RIGHT = 'D';
    public static final char MOVE_UP = 'W';
    public static final char MOVE_DOW = 'S';


    private int board[][];
    private Random random;
    private Scanner scanner;
    private int score;

    public Game2048() {
        board = new int[SIZE][SIZE];
        random = new Random();
        scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Game2048 game = new Game2048();
        game.addRandomDigit();
        game.addRandomDigit();
        showBoard(game.board);

//        move
        while (true) {
            System.out.println("Score: " + game.score);
            System.out.print("Move (A to go left, Q to quit): ");
            String input = game.scanner.nextLine().trim().toUpperCase();
            if (input.equals("Q")) break;
            if (input.equals("A")) {
                if (game.moveLeft()) game.addRandomDigit();
            }
            showBoard(game.board);
        }

    }

    public static void showBoard(int[][] board) {
        for (int i = 0; i <= SIZE; i++) {
            for (int k = 0; k < SIZE; k++) {
                System.out.print("+------");
            }
            System.out.println("+");

            if (i < SIZE) {
                for (int j = 0; j < SIZE; j++) {
                    if (board[i][j] == 0) {
                        System.out.printf("| %4s ", " ");
                    } else {
                        System.out.printf("| %4d ", board[i][j]);
                    }
                }
                System.out.println("|");
            }
        }
    }


    public void addRandomDigit() {
        int i = random.nextInt(SIZE);
        int j = random.nextInt(SIZE);

        while (board[i][j] != 0) {
            i = random.nextInt(SIZE);
            j = random.nextInt(SIZE);
        }
        board[i][j] = random.nextDouble() <0.9 ? 2 : 4;
    }

    public boolean moveLeft() {
        boolean moved = false;
        for (int i = 0; i < SIZE; i++) {
            int[] original = board[i].clone();
//            clone is used to save the old row

            int[] row = new int[SIZE];
            int pos = 0;
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] != 0) row[pos++] = board[i][j];
            }

            for (int j = 0; j < SIZE - 1; j++) {
                if (row[j] != 0 && row[j] == row[j + 1]) {
                    row[j] *= 2;
                    score += row[j];
                    row[j + 1] = 0;
                }
            }

            int[] result = new int[SIZE];
            pos = 0;
            for (int j = 0; j < SIZE; j++) {
                if (row[j] != 0) result[pos++] = row[j];
            }

            board[i] = result;
            if (!java.util.Arrays.equals(original, result)) moved = true;
        }
        return moved;
    }


}

