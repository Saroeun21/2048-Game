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

    public static void showTable(int[][] board) {
        int size = board.length;


        for (int k = 0; k < size; k++) {
            System.out.print("-----------");
        }
        System.out.println("-");

        for (int i = 0; i < size; i++) {

            for (int pad = 0; pad < 2; pad++) {
                System.out.print("|");
                for (int j = 0; j < size; j++) {
                    System.out.print("          |");
                }
                System.out.println();
            }


            System.out.print("|");
            for (int j = 0; j < size; j++) {
                if (board[i][j] == 0) {
                    System.out.print("          |");
                } else {
                    System.out.printf("  %6d  |", board[i][j]);
                }
            }
            System.out.println();


            for (int pad = 0; pad < 2; pad++) {
                System.out.print("|");
                for (int j = 0; j < size; j++) {
                    System.out.print("          |");
                }
                System.out.println();
            }

            for (int k = 0; k < size; k++) {
                System.out.print("-----------");
            }
            System.out.println("-");
        }
    }

    public static int[] slideAndMergeRow(int[] row, int[] pointsEarned) {
        int size = row.length;
        int[] out = new int[size];


        int index = 0;
        for (int i = 0; i < size; i++) {
            if (row[i] != 0) {
                out[index++] = row[i];
            }
        }


        for (int i = 0; i < size - 1; i++) {
            if (out[i] != 0 && out[i] == out[i + 1]) {
                out[i] *= 2;
                pointsEarned[0] += out[i];
                out[i + 1] = 0;
                i++;
            }
        }

        int[] finalOut = new int[size];
        index = 0;
        for (int i = 0; i < size; i++) {
            if (out[i] != 0) {
                finalOut[index++] = out[i];
            }
        }
        return finalOut;
    }

    public static int slideLeft(int[][] board) {
        int[] points = {0};
        for (int r = 0; r < board.length; r++) {
            board[r] = slideAndMergeRow(board[r], points);
        }
        return points[0];
    }

    public static int slideRight(int[][] board) {
        int[] points = {0};
        for (int r = 0; r < board.length; r++) {
            board[r] = reverseArray(slideAndMergeRow(reverseArray(board[r]), points));
        }
        return points[0];
    }

    public static int slideUp(int[][] board) {
        int size = board.length;
        int[] points = {0};
        for (int c = 0; c < size; c++) {
            int[] col = new int[size];
            for (int r = 0; r < size; r++) {
                col[r] = board[r][c];
            }
            int[] slidCol = slideAndMergeRow(col, points);
            for (int r = 0; r < size; r++) {
                board[r][c] = slidCol[r];
            }
        }
        return points[0];
    }

    public static int slideDown(int[][] board) {
        int size = board.length;
        int[] points = {0};
        for (int c = 0; c < size; c++) {
            int[] col = new int[size];
            for (int r = 0; r < size; r++) {
                col[r] = board[r][c];
            }
            int[] finalCol = reverseArray(slideAndMergeRow(reverseArray(col), points));
            for (int r = 0; r < size; r++) {
                board[r][c] = finalCol[r];
            }
        }
        return points[0];
    }

    public static int[] reverseArray(int[] list) {
        int size = list.length;
        int[] result = new int[size];
        for (int i = 0, j = size - 1; i < size; i++, j--) {
            result[j] = list[i];
        }
        return result;
    }

    public static void spawnTile(int[][] board) {
        int size = board.length;
        int emptyCount = 0;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (board[r][c] == 0) {
                    emptyCount++;
                }
            }
        }
        if (emptyCount == 0) {
            return;
        }

        int randomSpot = (int) (Math.random() * emptyCount);
        int newValue = (Math.random() < 0.9) ? 2 : 4;

        int count = 0;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (board[r][c] == 0) {
                    if (count == randomSpot) {
                        board[r][c] = newValue;
                        return;
                    }
                    count++;
                }
            }
        }
    }

    public static boolean canMove(int[][] board) {
        int size = board.length;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (board[r][c] == 0) {
                    return true;
                }
                if (c < size - 1 && board[r][c] == board[r][c + 1]) {
                    return true;
                }
                if (r < size - 1 && board[r][c] == board[r + 1][c]) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean hasTargetTile(int[][] board, int target) {
        int size = board.length;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (board[r][c] >= target) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int[][] copyBoard(int[][] source) {
        int size = source.length;
        int[][] copy = new int[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                copy[r][c] = source[r][c];
            }
        }
        return copy;
    }

    public static boolean areBoardsEqual(int[][] board1, int[][] board2) {
        int size = board1.length;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (board1[r][c] != board2[r][c]) {
                    return false;
                }
            }
        }
        return true;
    }
}