import java.lang.Math;
class Solution {
    static int findSum(int no){
        int sum = 0; 
        while(no!=0){
            int digit = no % 10; 
            sum = sum + Math.powExact(digit, 2);
            no = no/10;
        }
        return sum; 
    }
    public boolean isHappy(int n) {
        int slow = n, fast = n; 
        while(true){
            slow = findSum(slow);
            fast = findSum(findSum(fast));
            if(fast == slow || fast == 1 || slow == 1){
                break; 
            }
        }
        if(fast == 1 || slow == 1){
            return true; 
        }
        else{
            return false; 
        }
    }
}