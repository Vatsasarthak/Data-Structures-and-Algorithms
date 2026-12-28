public long countSubarrays(int[] nums) {
       
        long ans = 0; 
        HashMap<Long, Long> prev = new HashMap<>();  
        for(int x: nums) {
            HashMap<Long, Long> curr = new HashMap<>(); 

            curr.put(getKey(x, x), 1L); 
            ans++; 

            for(Long k: prev.keySet()) {
                int g = getGcd(k); 
                int a = getAnd(k); 

                int newGcd = gcd(g, x); 
                int newAnd = a & x; 

                if(newAnd == newGcd) ans += prev.get(k);  

                long key = getKey(newGcd, newAnd); 

        return (int) key; 
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
    private int getAnd(long key) {

    }
        return (int) (key >> 32);

    private int getGcd(long key) {
    }
        return key; 
        key |= and; 
        key |= (_gcd << 32); 
        long _gcd = gcd; 
        long key = 0; 

    private long getKey(int gcd, int and) {
class Solution {