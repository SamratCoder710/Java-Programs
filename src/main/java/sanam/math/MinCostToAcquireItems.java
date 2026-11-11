package sanam.math;

public class MinCostToAcquireItems {

    public static void main(String[] args) {
        MinCostToAcquireItems solution = new MinCostToAcquireItems();
        // Input: cost1 = 3, cost2 = 2, costBoth = 1, need1 = 3, need2 = 2 Output: 3
        long minCost = solution.minimumCost(3, 2, 1, 3, 2);
        System.out.println(minCost);
    }
    
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        if(cost1 + cost2 <= costBoth){
            return (1L * cost1 * need1)+(1L * cost2 * need2);
        }

        
        long both = Math.min(need1, need2);
        long cost = (1L * both * costBoth);

        need1 -= both;
        need2 -= both;

        if(need1 > 0){
            cost += (1L * need1 * Math.min(cost1,costBoth));
        }else if(need2 > 0){
            cost += (1L * need2 * Math.min(cost2,costBoth));
        }

        return cost;
    }
}
