map.get(val).add(i);
        }

        long res = 0;

        for (int i = 0; i < n; i++) {
            int val = sumDigits(nums[i]);

            int idx = Collections.binarySearch(map.get(val), i + d);

            if (idx < 0) idx = -idx - 1;

            res += 1L * map.get(val).size() - idx;
        }

        return res;
    }

    private int sumDigits(int n) {
        int res = 0;

        while (n > 0) {
            res += n % 10;
            n /= 10;
        }

        return res;
    }
}