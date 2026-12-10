class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int arr[] : operations) {
            int n1 = arr[0];
            int n2 = arr[1];
            map.put(n2, map.remove(n1));
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int key = entry.getKey();
            int value = entry.getValue();
            nums[value] = key;
        }

        return nums;
    }
}