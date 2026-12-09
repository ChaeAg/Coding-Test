import java.io.*;

public class Main {
    static boolean[][] map;
    static int N;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        map = new boolean[N][2 * N - 1];
        draw(N - 1, 0, N);
        print();
    }

    static void draw(int x, int y, int n) {
        if (n == 3) {
            map[y][x] = true;                 // 1단
            map[y + 1][x - 1] = true;
            map[y + 1][x + 1] = true;         // 2단
            for (int i = 0; i < 5; i++) {     // 3단
                map[y + 2][x - 2 + i] = true;
            }
            return;
        }
        int half = n / 2;
        draw(x, y, half);                     // 위
        draw(x - half, y + half, half);       // 왼쪽 아래
        draw(x + half, y + half, half);       // 오른쪽 아래
    }

    static void print() {
        StringBuilder sb = new StringBuilder();
        for (boolean[] arr : map) {
            for (boolean b : arr) {
                sb.append(b ? '*' : ' ');
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }
}