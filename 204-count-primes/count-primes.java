class Solution {
    public int countPrimes(int n) {
        int count = 0;
        if(n <= 2) {
            return 0;
        }
        boolean[] isComposite = new boolean[n];
        for(int i = 2 ; i < n ; i++) {
            if(!isComposite[i]) {
                count++;
                // Now, marking multiples of prime number as true / composite
                for(long j = (long)i*i ; j < n ; j += i) {
                    isComposite[(int)j] = true;
                }
            }
        }
        return count;
    }
}