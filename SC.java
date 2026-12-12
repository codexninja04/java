import java.io.*;
import java.util.*;
public class SC {
    static boolean horizontal(char ch) {
        return ch == '-' || ch == '+';
    }
    static boolean vertical(char ch) {
        return ch == '|' || ch == '+';
    }
    public static void main(String[] args) throws IOException {
        BufferedReader sc = new BufferedReader(
                new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(sc.readLine());
        int S = Integer.parseInt(st.nextToken());
        int P = Integer.parseInt(st.nextToken());
        char[][] h = new char[S][];
        for (int x = 0; x < S; x++) {
            h[x] = sc.readLine().toCharArray();
        }
        int[][] down = new int[S + 1][P];
        for (int x = S - 1; x >= 0; x--) {
            for (int y = 0; y < P; y++) {
                if (vertical(h[x][y])) {
                    down[x][y] = 1 + down[x + 1][y];
                }
            }
        }
        int[][] diff = new int[S + 1][P + 1];
        for (int top = 0; top + 4 < S; top++) {
            for (int bottom = top + 4; bottom < S; bottom++) {
                int first = -1;
                int last = -1;
                int height = bottom - top + 1;
                for (int y = 0; y <= P; y++) {
                    if (y == P || !horizontal(h[top][y])
                               || !horizontal(h[bottom][y])) {
                        if (first != -1 && last - first >= 4) {
                            int x1 = top + 1;
                            int x2 = bottom - 2;
                            int y1 = first + 2;
                            int y2 = last - 1;
                            diff[x1][y1]++;
                            diff[x1][y2]--;
                            diff[x2][y1]--;
                            diff[x2][y2]++;
                        }
                        first = -1;
                        last = -1;
                    } else if (h[top][y] == '+'
                            && h[bottom][y] == '+'
                            && down[top][y] >= height) {
                        if (first == -1) {
                            first = y;
                        }
                        last = y;
                    }
                }
            }
        }
        int answer = 0;
        for (int x = 0; x < S; x++) {
            for (int c = 0; c < P; c++) {
                if (x > 0) {
                    diff[x][c] += diff[x - 1][c];
                }
                if (c > 0) {
                    diff[x][c] += diff[x][c - 1];
                }
                if (x > 0 && c > 0) {
                    diff[x][c] -= diff[x - 1][c - 1];
                }
                if (h[x][c] == 'O' && diff[x][c] > 0) {
                    answer++;
                }
            }
        }
        System.out.print(answer);
    }
}
