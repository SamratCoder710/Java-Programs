package sanam.dp;

public class ClimbingStairII {
    
    public static void main(String[] args) {
        ClimbingStairII climbingStairII = new ClimbingStairII();
        int n = 4; 
        int result = climbingStairII.climbStairs(n, new int[]{1,2,3,4}); // 13
        System.out.println(result);
    }

    private int totalSteps;
    private Integer[] memo;

    public int climbStairs(int n, int[] costs) {
        totalSteps = n;
        memo = new Integer[n + 1];
        return solve(0,costs);
    }

    private int solve(int step, int[] costs){
        if(step == totalSteps){
            return 0;
        }
        if (memo[step] != null) {
            return memo[step];
        }

        int jumpOneStep = (step + 1 <= totalSteps) ? (costs[step] + 1) + solve(step + 1, costs) 
            : Integer.MAX_VALUE;
        int jumpTwoStep = (step + 2 <= totalSteps) ? (costs[step + 1]+ 4) + solve(step + 2, costs) 
            : Integer.MAX_VALUE;
        int jumpThreeStep = (step + 3 <= totalSteps) ? (costs[step + 2] + 9) + solve(step + 3, costs) 
            : Integer.MAX_VALUE;

        int result = Math.min(jumpOneStep, Math.min(jumpTwoStep,jumpThreeStep));
        return memo[step] = result;
    }


}
