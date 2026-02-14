class Solution {
    public int minTime(int[] arr, int k) {
        int n = arr.length;
        
        long low = 0, high = 0;
        
        for (int i = 0; i < n; i++) {
            low = Math.max(low, arr[i]);
            high += arr[i];
        }
        
        long ans = high;
        
        while (low <= high) {
            long mid = low + (high - low) / 2;
            
            if (canPaint(arr, k, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        
        return (int) ans;
    }
    
    private boolean canPaint(int[] arr, int k, long maxTime) {
        int painters = 1;
        long sum = 0;
        
        for (int i = 0; i < arr.length; i++) {
            if (sum + arr[i] <= maxTime) {
                sum += arr[i];
            } else {
                painters++;
                sum = arr[i];
            }
        }
        
        return painters <= k;
    }
}
