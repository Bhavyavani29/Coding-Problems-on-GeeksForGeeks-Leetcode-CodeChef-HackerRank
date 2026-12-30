class Solution {
    public ArrayList<ArrayList<Integer>> arrayOfPairs(int[] arr) {
        // code here
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        int left = 0, right = arr.length - 1;
        while(left <= right){
            ArrayList<Integer> al = new ArrayList<>();
            al.add(arr[left]);
            al.add(arr[right]);
            result.add(al);
            left++;
            right--;
        }
        return result;
    }
}