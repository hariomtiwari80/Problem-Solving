class Solution {
    boolean dfs(int[] mat, int ind, int side, int[] s) {
        if (ind >= mat.length) return s[0] == s[1] && s[2] == s[3];
        for (int i = 0; i < 4; i++) {
            if (s[i] + mat[ind] <= side) {
                s[i] += mat[ind];
                if (dfs(mat, ind + 1, side, s)) return true;
                s[i] -= mat[ind];
            }
        }
        return false;
    }

    public boolean makesquare(int[] mat) {
        if (mat.length < 4) return false;
        int sum = 0;
        for (int x : mat) sum += x;
        if (sum % 4 != 0) return false;
        Arrays.sort(mat);
        for (int l = 0, r = mat.length - 1; l < r; l++, r--) {
            int t = mat[l];
            mat[l] = mat[r];
            mat[r] = t;
        }
        int side = sum / 4;
        int[] s = new int[4];
        return dfs(mat, 0, side, s);
    }
}