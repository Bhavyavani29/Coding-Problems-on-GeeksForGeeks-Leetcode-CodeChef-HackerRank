class Solution {
    public int[] dupLastIndex(int[] arr) {
        // Complete the function
        int[] result = new int[2];
        result[0] = -1;
        result[1] = -1;
        int n = arr.length;
        for(int i = n - 1;i >= 1;i--){
            if(arr[i] == arr[i - 1]){
                result[0] = i;
                result[1] = arr[i];
                break;
            }
        }
        return result;
    }
}
