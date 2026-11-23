package sanam.strings;

public class MinDelsToMakeStringBalanced {

    public static void main(String[] args) {
        MinDelsToMakeStringBalanced minDelsToMakeStringBalanced = new MinDelsToMakeStringBalanced();
        int result = minDelsToMakeStringBalanced.minimumDeletions("aababbab");
        System.out.println(result); // Output: 2
    }
    
    public int minimumDeletions(String s) {
        int n = s.length();
        int[] countBsLeftToRight = new int[n+1];
        int[] countAsRightToLeft = new int[n+1];
        countBsLeftToRight[0] = 0;
        countAsRightToLeft[n-1] = 0;

        int countB = 0;
        int countA = 0;
        for(int i=0;i<n;i++){
            if(s.charAt(i) == 'b'){
                countB++;
            }
            countBsLeftToRight[i+1] = countB;
        }

        for(int j=n-1;j>0;j--){
            if(s.charAt(j) == 'a'){
                countA++;
            }
            countAsRightToLeft[j-1] = countA;
        }

        int res = Integer.MAX_VALUE;
        for(int i=0;i<n+1;i++){
            res = Math.min(res, countAsRightToLeft[i] + countBsLeftToRight[i]);
        }
        return res;
    }

}
