package sanam.arrays;

public class MinMovesToMakesArrayEleEqual {

    public static void main(String[] args) {
        MinMovesToMakesArrayEleEqual obj = new MinMovesToMakesArrayEleEqual();
        int[] nums = {1,1000000000};
        //[1,1000000000]
        System.out.println(obj.minMoves(nums));
    }

    public int minMovesOptimal(int[] nums) {
        int sum = 0;
        int n = nums.length;
        int min = Integer.MAX_VALUE;
        for(int num : nums){
            min = Math.min(min,num);
            sum += num;
        }

        return sum - (n * min);
    }


    public int minMoves(int[] nums) {
        int moves = 0;
        while(!arrayElementsEqual(nums)){
            int maxEleIdx = fetchMaxIdx(nums);
            nums[maxEleIdx]--;
            moves++;
        }
        return moves;
    }

    private int fetchMaxIdx(int[] nums){
        int n = nums.length;
        int max = nums[0];
        int idx = 0;
        for(int i=0;i<n;i++){
            if(nums[i] > max){
                max = nums[i];
                idx = i;
            }
        }
        return idx;
    }

    private boolean arrayElementsEqual(int[] nums){
        int ele = nums[0];
        for(int num : nums){
            if(num != ele){
                return false;
            }
        }
        return true;
    }
}
