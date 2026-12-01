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
