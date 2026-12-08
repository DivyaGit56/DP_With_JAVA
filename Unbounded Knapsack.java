//Recursive Approach

class Solution {
    private static int solve(int val[], int wt[],int i, int capacity,int n){
        if( i == n || capacity == 0 ){
            return 0;
        }
        
        // take and stay at i
        int take = 0;
        if(wt[i]<=capacity){
        take = val[i]+solve(val,wt,i, capacity-wt[i], n);
        }
        
        int nontake = solve(val, wt, i+1, capacity,n);
        
        return Math.max(take, nontake);
    }
    public int knapSack(int val[], int wt[], int capacity) {
        // code here
        int n = val.length;
        
        return solve(val, wt,0,capacity, n);
    }
}

//Top-down (Memoization) Approach

class Solution {
    private static int solve(int val[], int wt[],int i, int capacity,int n,int[][]dp){
        if( i == n || capacity == 0 ){
            return 0;
        }
        
        if(dp[i][capacity] != -1){
            return dp[i][capacity];
        }
        // take and stay at i
        int take = 0;
        if(wt[i]<=capacity){
        take = val[i]+solve(val,wt,i, capacity-wt[i], n,dp);
        }
        
        int nontake = solve(val, wt, i+1, capacity,n,dp);
        
        return dp[i][capacity] = Math.max(take, nontake);
    }
    public int knapSack(int val[], int wt[], int capacity) {
        // code here
        int n = val.length;
        int [][]dp = new int[n+1][capacity+1];
        for(int i= 0; i<n; i++){
            Arrays.fill(dp[i],-1);
        }
        
        return solve(val, wt,0,capacity, n,dp);
    }
}


// Bottom up Approach

class Solution {
    public int knapSack(int val[], int wt[], int capacity) {
        // code here
        int n = wt.length;
        int [][]t = new int [n+1][capacity+1];
        // initialization
        for(int i = 0; i<=n;i++){
            for(int j = 0; j<= capacity; j++){
                if (i == 0 || j == 0) {
                    t[i][j] = 0;
                }
            }
        }
        for(int i = 1; i<=n;i++){
            for(int j = 1; j<= capacity; j++){
                if(wt[i-1]<=j){
                    int include = val[i-1]+t[i][j-wt[i-1]];
                    int exclude = t[i-1][j];
                    t[i][j] = Math.max(include,exclude);
                }else{
                    t[i][j] = t[i-1][j];
                }
                
            }
        }
                return t[n][capacity];
    }
}
