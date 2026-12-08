class Solution {
    
    private static double solve(int[] val, int[] wt,int i, int capacity, Integer[]idx){
        int n= val.length;
        if(i == n || capacity == 0){
            return 0.0;
        }
        
        int curr = idx[i];
        
        //take complete item
        if(wt[curr] <= capacity){
            return val[curr]+solve(val,wt,i+1,capacity-wt[curr],idx);
        }
        // Take fractional item
        return (double) val[curr] * capacity / wt[curr];
    }
    public double fractionalKnapsack(int[] val, int[] wt, int capacity) {
        // code here
        int n = val.length;
        Integer[] idx = new Integer[n];

        for (int i = 0; i < n; i++) {
            idx[i] = i;
        }

        Arrays.sort(idx, (a, b) ->
            Double.compare(
                (double) val[b] / wt[b],
                (double) val[a] / wt[a]
            )
        );
        
        return solve(val,wt,0,capacity,idx);
    }
}



//  Complexity	Answer
//  Time	O(N log N)
//  Auxiliary Space	O(N)
