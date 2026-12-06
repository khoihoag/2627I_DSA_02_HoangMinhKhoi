import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

class Cell {
    public int r, c;
    public Cell(int i, int j) {
        r = i;
        c = j;
    }
}

class ConnectedCellInAgrid {

    static int[][] grid;
    static boolean[][] visited;
    static int N, M;
    static int[] DR = {-1, -1, -1, 0, 0, 1, 1, 1};
    static int[] DC = {-1, 0, 1, -1, 1, -1, 0, -1};


    static int count_connected(int row, int col) {
        int cnt = 0;


        int rows = grid.length;
        int cols = grid[0].length;


        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                // Bắt đầu một đợt DFS mới khi gặp ô '1' chưa thăm
                if (grid[r][c] == 1 && !visited[r][c]) {
                    int size = dfs(r, c);
                    cnt = Math.max(cnt, size);
                }
            }
        }
        return cnt;
    }
    static int dfs(int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length
                || grid[r][c] == 0 || visited[r][c]) {
            return 0;
        }

        visited[r][c] = true;
        int count = 1;

        for (int i = 0; i < 8; i++) {
            count += dfs(r + DR[i], c + DC[i]);
        }

        return count;
    }

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner scanner = new Scanner(System.in);
        N = scanner.nextInt();
        M = scanner.nextInt();
        grid = new int[N][M];
        visited = new boolean[N][M];
        for (int i = 0; i < N; ++i) {
            for (int j = 0; j < M; ++j) {
                grid[i][j] = scanner.nextInt();
                visited[i][j] = false;
            }
        }
        int max = 0;
        for (int i = 0; i < N; ++i) {
            for (int j = 0; j < M; ++j) {
                if (grid[i][j] == 0 || visited[i][j]) continue;
                int cnt = count_connected(i, j);
                if (max < cnt) max = cnt;
            }
        }

        System.out.println(max);

    }
}