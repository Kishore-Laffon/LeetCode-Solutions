class Solution {
    public int tribonacci(int n) {

        int E1 = 0, E2 = 1, E3 = 1;
        int sum = 0;

        if (n == 0)
            return E1;

        if (n == 1)
            return E2;

        if (n == 2)
            return E3;

        for (int i = 3; i <=n; i++) {

            sum = E1 + E2 + E3;
            E1 = E2;
            E2 = E3;
            E3 = sum;
        }
        return sum;
    }
}
        
    
