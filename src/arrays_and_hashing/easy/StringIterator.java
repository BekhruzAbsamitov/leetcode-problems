package arrays_and_hashing.easy;

class StringIterator {
    private String compressed;
    private int index;
    private char currentChar;
    private int count;

    public StringIterator(String compressedString) {
        this.compressed = compressedString;
        this.index = 0;
        this.currentChar = ' ';
        this.count = 0;
    }

    public char next() {
        if (!hasNext()) {
            return ' ';
        }

        // If we exhausted the current character, parse the next char and its full count
        if (count == 0) {
            currentChar = compressed.charAt(index++);

            // Parse all digits belonging to the count
            while (index < compressed.length() && Character.isDigit(compressed.charAt(index))) {
                count = count * 10 + (compressed.charAt(index++) - '0');
            }
        }

        count--;
        return currentChar;
    }

    public boolean hasNext() {
        return count > 0 || index < compressed.length();
    }
}
