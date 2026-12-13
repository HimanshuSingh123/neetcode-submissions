class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> track = new HashMap<>();

        for(int num : nums){
            if(!track.containsKey(num)){
                track.put(num, 0);
            }
            track.put(num, track.get(num) + 1);
        }

        List<Integer>[] buckets = new ArrayList[nums.length + 1];
        for(int key : track.keySet()){
            int value = track.get(key);
            if(buckets[value] == null){
                buckets[value] = new ArrayList<>();
            }
            buckets[value].add(key);
        }

        int[] result = new int[k];
        int index = 0;

        for(int i = buckets.length - 1; i > 0; i--){
            if(buckets[i] != null){
                for(int j : buckets[i]){
                    result[index] = j;
                    index = index + 1;
                    if(index == k){
                        return result;
                    }
                }
            }
        }

        return result;
    }
}
