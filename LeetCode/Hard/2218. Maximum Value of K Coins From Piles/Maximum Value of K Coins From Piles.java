class Solution {
    int k, pileLen;
    int[][] piles;
    int[][] sums;
    int[][] memo;

    public int maxValueOfCoins(List<List<Integer>> pileList, int k) {
        this.k = k;
        pileLen = pileList.size();
        piles = new int[pileLen][];
        sums = new int[pileLen][];
        for (int i = 0; i < pileLen; i++) {
            int size = pileList.get(i).size();
            piles[i] = new int[size];
            sums[i] = new int[size + 1];
            for (int j = 0; j < size; j++) {
                piles[i][j] = pileList.get(i).get(j);
                sums[i][j + 1] = sums[i][j] + piles[i][j];
            }
        }
        memo = new int[pileLen][k + 1];
        for (int[] row : memo) Arrays.fill(row, -1);
        return getMax(0, 0);
    }

    int getMax(int gaugeCnt, int pileIdx) {
        if (gaugeCnt >= k || pileIdx >= pileLen) {
            return 0;
        }
        if (memo[pileIdx][gaugeCnt] != -1) return memo[pileIdx][gaugeCnt];
        int best = 0;
        for (int cnt = 0; cnt <= Math.min(k - gaugeCnt, piles[pileIdx].length); cnt++) {
            best = Math.max(best, getMax(gaugeCnt + cnt, pileIdx + 1) + sums[pileIdx][cnt]);
        }
        return memo[pileIdx][gaugeCnt] = best;
    }
}