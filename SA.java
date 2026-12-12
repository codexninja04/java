import java.io.*;
import java.util.*;
public class SA {
    static BufferedReader bm = new BufferedReader(
            new InputStreamReader(System.in)
    );
    static StringTokenizer sr;
    static int nextInt() throws IOException {
        while (sr == null || !sr.hasMoreTokens()) {
            String line = bm.readLine();
            if (line == null) return -1;
            sr = new StringTokenizer(line);
        }
        return Integer.parseInt(sr.nextToken());
    }
    public static void main(String[] args) throws Exception {
        int A = nextInt();
        int B = nextInt();
        int C = nextInt();
        int[][] demand = new int[A + 1][C];
        for (int j = 0; j < B; j++) {
            int prev = 0;
            for (int t = 0; t < C; t++) {
                int current = nextInt();
                if (current == 0) continue;
                if (prev != 0 && prev != current) {
                    demand[prev][t]++;
                    if (t + 1 < C) {
                        demand[current][t + 1]--;
                    }
                }
                prev = current;
            }
        }
        long answer = 0;
        for (int b = 1; b <= A; b++) {
            long bal = 0;
            long max = 0;
            for (int t = 0; t < C; t++) {
                bal += demand[b][t];
                max = Math.max(max, bal);
            }
            answer += max;
        }
        System.out.print(answer);
    }
}