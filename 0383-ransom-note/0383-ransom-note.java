class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character, Integer> have = new HashMap<>();
        HashMap<Character, Integer> need = new HashMap<>();
        for (char ch : magazine.toCharArray()) {
            have.put(ch, have.getOrDefault(ch, 0) + 1);
        }
        for (char ch : ransomNote.toCharArray()) {
            need.put(ch, need.getOrDefault(ch, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : need.entrySet()) {
            char ch = entry.getKey();
            int required = entry.getValue();
            int available = have.getOrDefault(ch, 0);
            if (available < required) {
                return false;
            }

        }
        return true;

    }
}