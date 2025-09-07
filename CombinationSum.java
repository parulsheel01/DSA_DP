class Solution {
    public static void findcomb(int i, int target, int[] arr, List<List<Integer>> ans,List<Integer> ds){
        if(i == arr.length){
            if(target == 0){
                ans.add(new ArrayList(ds));
            }
            return;
        }
        if(arr[i] <= target){
            ds.add(arr[i]);
            findcomb(i, target - arr[i], arr, ans, ds);
            ds.remove(ds.size() - 1);
        }
        findcomb(i+1, target, arr, ans, ds);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        findcomb(0, target, candidates, ans, ds);
        return ans;
    }
}