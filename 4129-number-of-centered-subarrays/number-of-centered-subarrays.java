class Solution {
    public int centeredSubarrays(int[] nums) {
        int ans = 0;

        for(int i = 1; i <= nums.length; i++) {
            ans += fn(nums, i);
        }

        return ans;
    }

    public int fn(int[] arr, int k) {
        int sum = 0, ans = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < k; i++) {
            sum += arr[i];
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        if(map.containsKey(sum)) ans++;

        for(int i = k; i < arr.length; i++) {
            sum += arr[i] - arr[i-k];

            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);

            map.put(arr[i-k], map.get(arr[i-k]) - 1);

            if(map.get(arr[i-k]) == 0) {
                map.remove(arr[i-k]);
            }

            if(map.containsKey(sum)) ans++;
        }

        return ans;
    }
}