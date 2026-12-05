class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character, Integer> map = new LinkedHashMap<>();
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (Map.Entry<Character, Integer> mp : map.entrySet()) {
            if (mp.getValue() == 1) {
                return s.indexOf(mp.getKey());
            }
        }
        return -1;
    }
}