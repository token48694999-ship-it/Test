class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int i = 0;
        int length = flowerbed.length;
        while ( i  < length) {
            if ( flowerbed[i] == 1 ) {
                i += 2;
                continue;
            } else {
                boolean left = i == 0 || flowerbed[i - 1 ] == 0;
                boolean right = i == length - 1 || flowerbed[i + 1] == 0;
                if ( left && right && flowerbed[i] == 0 ) {
                    flowerbed[i] = 1;
                    i += 2;
                    n--;
                } else {
                    i ++;
                }
            }
            if ( n == 0 ) {
                return true;
            }
        }
        return n <= 0;
    }
}