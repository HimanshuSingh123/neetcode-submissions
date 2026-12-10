class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        int[] overallTracker = new int[26];

        for(char c : s.toCharArray()){
            overallTracker[c - 'a']++;
        }

        for(char c : t.toCharArray()){
            overallTracker[c - 'a']--;
        }

        for(int i : overallTracker){
            if(i != 0){
                return false;
            }
        }

        return true;

    }
}
