class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        ArrayList<String> answer = new ArrayList<>();
        HashMap<String, List<String>> tracker = new HashMap<>();

        for(String str : strs){
            int[] chars = new int[26];

            for(char c : str.toCharArray()){
                chars[c - 'a']++;
            }

            String temp = Arrays.toString(chars);

            if(!tracker.containsKey(temp)){
                tracker.put(temp, new ArrayList<String>());
            }
            tracker.get(temp).add(str);
        }
        return new ArrayList<>(tracker.values());
    }
}
