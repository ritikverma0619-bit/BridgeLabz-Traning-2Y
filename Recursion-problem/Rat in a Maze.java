
public class Main {
    static int n = 4;

    static boolean solveMaze(int[][] maze, int[][] path,
                             int row, int col) {
        if (row == n - 1 && col == n - 1) {
            path[row][col] = 1;
            return true;
        }

        if (row < 0 || col < 0 || row >= n || col >= n
            || maze[row][col] == 0 || path[row][col] == 1)
            return false;

        path[row][col] = 1;

        if (solveMaze(maze, path, row + 1, col)
            || solveMaze(maze, path, row, col + 1)
            || solveMaze(maze, path, row - 1, col)
            || solveMaze(maze, path, row, col - 1))
            return true;

        path[row][col] = 0;
        return false;
    }

    public static void main(String[] args) {
        int[][] maze = {
            {1, 0, 0, 0},
            {1, 1, 0, 1},
            {0, 1, 0, 0},
            {1, 1, 1, 1}
        };

        int[][] path = new int[n][n];

        if (solveMaze(maze, path, 0, 0)) {
            for (int[] row : path) {
                for (int cell : row)
                    System.out.print(cell + " ");

                System.out.println();
            }
        } else {
            System.out.println("No path found");
        }
    }
}
