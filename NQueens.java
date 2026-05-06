public class NQueens {

    static int N;
    static int[] board;

    static boolean isSafe(int row, int col) {
        for (int i = 0; i < row; i++) {
            if (board[i] == col ||
                    Math.abs(board[i] - col) == Math.abs(i - row))
                return false;
        }
        return true;
    }

    static boolean solve(int row) {
        if (row == N) {
            printBoard();
            return true;
        }
        for (int col = 0; col < N; col++) {
            if (isSafe(row, col)) {
                board[row] = col;
                if (solve(row + 1))
                    return true;
                board[row] = -1;
            }
        }
        return false;
    }

    static void printBoard() {
        System.out.println("Solution:");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(board[i] == j ? " Q " : " . ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        N = 4;
        board = new int[N];
        java.util.Arrays.fill(board, -1);

        System.out.println(N + "-Queens Problem Solution:");
        if (!solve(0))
            System.out.println("No solution exists.");
    }
}