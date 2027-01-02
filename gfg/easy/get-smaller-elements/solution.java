class Solution {
    public ArrayList<Integer> getSmaller(int arr[], int target) {
        // code here
        ArrayList<Integer> result = new ArrayList<>();
        for(int num : arr){
            if(num < target){
                result.add(num);
            }
        }
        return result;
    }
}