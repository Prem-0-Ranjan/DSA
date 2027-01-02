class Solution {
     public List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {


        ArrayList<Integer> list = new ArrayList<>();

        PrintF(list,nums,0,nums.length);
        return ans;
    }
     void PrintF(ArrayList<Integer> list, int[] arr, int i, int n){
        if(i==n){
            ans.add(new ArrayList<>(list));
            
            return;
        }
        
        list.add(arr[i]);
        PrintF(list,arr,i+1,n);
        list.remove(list.size() - 1);
        PrintF(list,arr,i+1,n);
}
}