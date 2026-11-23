package sanam.strings;

public class CheckIfAcomesBeforeB {
    public static void main(String[] args) {
        CheckIfAcomesBeforeB checker = new CheckIfAcomesBeforeB();
        boolean result = checker.checkString("aaabbb");
        System.out.println(result); // Output: true
    }

    public boolean checkString(String s) {
        int count = 0;
        for(char ch : s.toCharArray()){
            if(ch == 'a'){
                count++;
            }
        }
        for(int i=0;i<count;i++){
            if(s.charAt(i) == 'b'){
                return false;
            }
        }
        return true;
    }

    public boolean checkStringOptimized(String s) {
        return !s.contains("ba");
    }
}