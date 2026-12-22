class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        // code here

        Stack<Integer> stack = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        
        // Find next greater element for every number in nums2
        for (int i = nums2.length - 1; i >= 0; i--) {
            int curr = nums2[i];
            while (!stack.isEmpty() && stack.peek() <= curr) {
                stack.pop();
            }
            
            if (stack.isEmpty()) {
                map.put(curr, -1);
            } else {
                map.put(curr, stack.peek());
            }
            
            stack.push(curr);
        }
        
        // Build the result array specifically for nums1
        int[] ans = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            ans[i] = map.get(nums1[i]);
        }
        
        return ans;
    }
}

      
    