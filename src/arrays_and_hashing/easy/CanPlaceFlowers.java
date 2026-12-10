package arrays_and_hashing.easy;

public class CanPlaceFlowers {

    public static void main(String[] args) {

    }

    public static boolean canPlaceFlowers(int[] flowerbed, int n) {
        for (int i = 0; i < flowerbed.length; i++) {
            if (flowerbed[i] == 0) {

                boolean isEmptyLeft = i == 0 || flowerbed[i - 1] == 0;
                boolean isEmptyRight = i == flowerbed.length - 1 || flowerbed[i + 1] == 0;

                if (isEmptyLeft && isEmptyRight) {
                    flowerbed[i] = 1;
                    n--;

                    if (n <= 0) return true;
                }

            }
        }
        return n == 0;
    }
}
