package sanam.arrays;

public class CheckIfArraysSortedAndRotated {
    
    public static void main(String[] args) {
        CheckIfArraysSortedAndRotated checker = new CheckIfArraysSortedAndRotated();
        int[] nums = {3, 4, 5, 1, 2};
        boolean result = checker.check(nums);
        System.out.println(result); // Output: true
    }
    
    
    public boolean check(int[] nums) {
        int n = nums.length;
        int count = 0;
        for(int i=1;i<n;i++){
            if(nums[i] < nums[i-1]){
                if(count == 1){
                    return false;
                }
                if(nums[n-1] > nums[0]){
                    return false;
                }
                count++;
            }
        }
        return true;
    }
}
