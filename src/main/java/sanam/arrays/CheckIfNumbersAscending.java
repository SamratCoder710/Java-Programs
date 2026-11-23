package sanam.arrays;

public class CheckIfNumbersAscending {
    public static void main(String[] args) {
        CheckIfNumbersAscending checker = new CheckIfNumbersAscending();
        boolean result = checker.areNumbersAscending("1 count 2 legs 3 4 5");
        System.out.println(result); // Output: true
    }

    public boolean areNumbersAscending(String s) {
        int pos = 0;
        for(String str: s.split(" ")){
            if(Character.isDigit(str.charAt(0))){
                int val = Integer.parseInt(str);
                if(val <= pos){
                    return false;
                }
                pos = val;
            }
        }
        return true;
    }
}
