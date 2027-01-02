class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> hs = new HashSet<>();
        char[] ch = s.toCharArray();
        for (char str : ch) {
            if (Character.isDigit(str)) {
                hs.add(str - '0');
            }
        }
        if (hs.size() < 2)
            return -1;
        int first = -1, second = -1;
        for (int num : hs) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second) {
                second = num;
            }
        }
        return second;
    }
}