import java.util.Scanner;

public class Game2048 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== 2048 ===");
        System.out.print("Select board size (1 = 4x4, 2 = 3x3): ");
        int choice = input.nextInt();
        int size = (choice == 2) ? 3 : 4;
        int targetTile = 2048;

        int[][] board = new int[size][size];
        int score = 0;

        int[][] prevBoard = new int[size][size];
        int prevScore = 0;
        boolean canUndo = false;

        spawnTile(board);
        spawnTile(board);

        while (true) {
            System.out.println();
            System.out.println("Board: " + size + "x" + size + " | Score: " + score);
            showTable(board);

            if (hasTargetTile(board, targetTile)) {
                System.out.println("YOU WIN! You reached " + targetTile + "! Final Score: " + score);
                break;
            }

            if (!canMove(board)) {
                System.out.println("GAME OVER! No moves possible in any direction.");
                break;
            }

            System.out.print("Enter move (W=Up, A=Left, S=Down, D=Right, U=Undo, Q=Quit): ");
            char move = Character.toUpperCase(input.next().charAt(0));

            if (move == 'Q') {
                System.out.println("Game ended. Final Score: " + score);
                break;
            }

            if (move == 'U') {
                if (canUndo) {
                    board = copyBoard(prevBoard);
                    score = prevScore;
                    canUndo = false;
                    System.out.println("Undid last move.");
                } else {
                    System.out.println("Cannot undo right now.");
                }
                continue;
            }

            int[][] backupBoard = copyBoard(board);
            int backupScore = score;
            int pointsGained = 0;

            switch (move) {
                case 'A':
                    pointsGained = slideLeft(board);
                    break;
                case 'D':
                    pointsGained = slideRight(board);
                    break;
                case 'W':
                    pointsGained = slideUp(board);
                    break;
                case 'S':
                    pointsGained = slideDown(board);
                    break;
                default:
                    System.out.println("Invalid key! Use W, A, S, D, U, or Q.");
                    continue;
            }

            if (!areBoardsEqual(backupBoard, board)) {
                score += pointsGained;
                prevBoard = backupBoard;
                prevScore = backupScore;
                canUndo = true;
                spawnTile(board);
            } else {
                System.out.println("Nothing moved in that direction. Try another move.");
            }
        }

        input.close();
    }