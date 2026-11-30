class Solution {
    public int primePalindrome(int n) {
      if (n <= 11) {
            if (n <= 2) return 2;
            if (n <= 3) return 3;
            if (n <= 5) return 5;
            if (n <= 7) return 7;
            return 11;
        }

        int low = n;

        while (true) {
            if (String.valueOf(low).length() % 2 != 0) {
                if (isprime(low) && ispal(low))
                    return low;
            }

            low++;

            if (String.valueOf(low).length() % 2 == 0)
                low = (int)Math.pow(10, String.valueOf(low).length());
      

    }}
    public boolean isprime(int n) {
    if (n <= 1)
        return false;

    for (int i = 2; i * i <= n; i++) {
        if (n % i == 0)
            return false;
    }
    return true;
}

public boolean ispal(int n) {
    if (n < 0)
        return false;

    int temp = n;
    int rev = 0;

    while (n > 0) {
        int rem = n % 10;
        rev = rev * 10 + rem;
        n /= 10;
    }

    return temp == rev;
}
}