class Solution {
    public boolean validUtf8(int[] data) {
        int i = 0;
        while (i < data.length) {
            int val = data[i];
            int numBytes = 0;

            if (val > 255) {
                return false;
            } else if ((val & 128) == 0) {
                numBytes = 1;
            } else if ((val & 224) == 192) {
                numBytes = 2;
            } else if ((val & 240) == 224) {
                numBytes = 3;
            } else if ((val & 248) == 240) {
                numBytes = 4;
            } else {
                return false;
            }

            for (int j = 1; j < numBytes; j++) {
                if (i + j >= data.length || (data[i + j] & 192) != 128) {
                    return false;
                }
            }

            i += numBytes;
        }
        return true;
    }
}