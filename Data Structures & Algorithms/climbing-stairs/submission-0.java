class Solution {
    public int climbStairs(int n) {
        int[] t = new int[n+1];
        Arrays.fill(t, -1);
        return solve(t, n);
    }
    private int solve(int[] t, int n){
        if(n<=2){
            return n;
        }
        if(t[n]!=-1){
            return t[n];
        }else{
            t[n] = solve(t, n-2) + solve(t, n-1);
            return t[n];
        }
    }

}
