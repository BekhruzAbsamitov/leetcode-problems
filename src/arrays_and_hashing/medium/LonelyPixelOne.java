package arrays_and_hashing.medium;

public class LonelyPixelOne {

    public static void main(String[] args) {

    }

    public int findLonelyPixel(char[][] picture) {
        int m = picture.length;
        int n = picture[0].length;

        int[] rowsCount = new int[m];
        int[] colsCount = new int[n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (picture[i][j] == 'B') {
                    rowsCount[i]++;
                    colsCount[j]++;
                }

            }
        }

        int lonelyPixelCount = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (picture[i][j] == 'B' && rowsCount[i] == 1 && colsCount[j] == 1) {
                    lonelyPixelCount++;
                }
            }
        }

        return lonelyPixelCount;
    }
}
