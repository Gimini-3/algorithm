import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        int n = Integer.parseInt(br.readLine());
        boolean[][] board = new boolean[100][100];

        int sum = 0;

        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int baseX = Integer.parseInt(st.nextToken());
            int baseY = Integer.parseInt(st.nextToken());

            for (int x = baseX; x < baseX + 10; x++) {
                for (int y = baseY; y < baseY + 10; y++) {

                    if (!board[x][y]) {
                        board[x][y] = true;
                        sum++;
                    }
                }
            }
        }

        System.out.println(sum);
    }
}