import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> indexMap = new HashMap<>();
        
        // Step 1: Store initial value -> index mappings
        for (int i = 0; i < nums.length; i++) {
            indexMap.put(nums[i], i);
        }
        
        // Step 2: Process each replacement in O(1) time
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            
            int idx = indexMap.get(oldVal);
            nums[idx] = newVal;
            
            // Update map with the new value's position
            indexMap.remove(oldVal);
            indexMap.put(newVal, idx);
        }
        
        return nums;
    }
}
