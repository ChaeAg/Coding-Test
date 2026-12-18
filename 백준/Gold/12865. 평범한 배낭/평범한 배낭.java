import java.io.*;
import java.util.*;
public class Main {
    static int N; // 물품 수
    static int K; // 들 수 있는 최대 무게
    static int[][] arr;
    static int[][] memo;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] input = br.readLine().split(" ");
        N = Integer.parseInt(input[0]);
        K = Integer.parseInt(input[1]);
        arr = new int[N][2];
        for (int i = 0; i < N; i++) {
            String[] ex = br.readLine().split(" ");
            arr[i][0] = Integer.parseInt(ex[0]);
            arr[i][1] = Integer.parseInt(ex[1]);
        }
        memo = new int[N][K + 1];
        for (int[] a : memo) {
            Arrays.fill(a, -1);
        }
        System.out.println(getMax(0, 0));
    }

    public static int getMax(int nowWeight, int bagIdx) {
        if (bagIdx >= N) {
            return 0;
        }
        if (memo[bagIdx][nowWeight] != -1) {
            return memo[bagIdx][nowWeight];
        }
        int best = getMax(nowWeight, bagIdx + 1); // 안 넣는 경우
        if (nowWeight + arr[bagIdx][0] <= K) {
            best = Math.max(best,
                arr[bagIdx][1] + getMax(nowWeight + arr[bagIdx][0], bagIdx + 1));   // 넣는 경우
        }
        return memo[bagIdx][nowWeight] = best;
    }
}