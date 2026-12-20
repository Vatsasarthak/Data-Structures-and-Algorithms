}
        return res;
    }

    public int[] getNGR(int[] arr, int n) {
        int[] res = new int[n];
        Stack<Integer> st = new Stack<>();
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] < arr[i]) {
                st.pop();
            }
            res[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        return res;
    }

    public long sumSubarrayMaxs(int[] nums, int n) {
        int[] nextGreaterLeft = getNGL(nums, n);
        int[] nextGreaterRight = getNGR(nums, n);
        long sum = 0;
        
        for (int i = 0; i < n; i++) {
            long ls = i - nextGreaterLeft[i];
            long rs = nextGreaterRight[i] - i;
            
            long totalways = ls * rs;
            long totalsum = (long) nums[i] * totalways;
            
            sum = sum + totalsum;
        }
        
        return sum;
    }
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long sum =sumSubarrayMaxs(nums , n) - sumSubarrayMins(nums , n );
        return sum;
}
}