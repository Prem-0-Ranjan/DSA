class Solution {
    public int subtractProductAndSum(int n) {
        return pro(n) - sum(n);
    }
    int pro(int n){
        if(n<1) return 1;
        return n%10 *pro(n/10);
    }
    int sum(int n){
        if(n<1) return 0;
        return n%10 +sum(n/10);
    }
}