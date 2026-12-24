class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> hashMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            hashMap.put(nums[i], hashMap.getOrDefault(nums[i], 0) + 1);
        }

        int arr[] = new int[k];
        List<Integer> list = new ArrayList<>(hashMap.keySet());

        list.sort((a, b) -> Integer.compare(hashMap.get(b), hashMap.get(a)));
        for (int i = 0; i < k; i++) {
            arr[i] = list.get(i);
        }
        return arr;
    }
}