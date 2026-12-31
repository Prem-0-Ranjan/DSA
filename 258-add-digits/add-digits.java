import java.util.Scanner;
class Solution {
    public static int addDigits(int num) {
        
       while(num/10 >= 1){
        num = digsum(num);
       }
       return num;
    }
    static int digsum(int n){
        if(n < 1) return 0;
        return n%10 + digsum(n/10);
    }
    
   
}