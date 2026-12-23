class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> hashMap = new HashMap<>();

        for(String str : strs){
            int[] word = new int[26];
            for(char c : str.toCharArray()){
                word[c-'a']++;
            }

            String wordConv = Arrays.toString(word);
            
            if(!hashMap.containsKey(wordConv)){
                hashMap.put(wordConv, new ArrayList<String>());
            }
            hashMap.get(wordConv).add(str);
        }

        return new ArrayList<>(hashMap.values());
    }
}
