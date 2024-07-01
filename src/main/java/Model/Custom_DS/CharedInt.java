package Model.Custom_DS;

import Interfaces.CharedIntInterface;

import java.util.HashMap;

/**
 * This class encapsulates a non-negative integer and provides an Excel-like representation.
 */
public class CharedInt implements CharedIntInterface {

    private final static int ALPHABET_LENGTH = 26;

    private int value;
    private String string;

    public CharedInt(int value) {
        if (value < 0)
            throw new ArrayIndexOutOfBoundsException("Value of column cannot be negative!");

        this.value = value;

        this.string = this.buildString(value);
    }

    public CharedInt(String string) {
        if (string == null || !string.matches("[A-Z]+")) {
            throw new ArrayIndexOutOfBoundsException("Value of column cannot be null or not be a sequence of letters" +
                    " from A through Z");
        }

        this.value = this.buildValue(string);

        this.string = string;
    }

    private int buildValue(String string) {

        HashMap<Character, Integer> alphabetMap = new HashMap<>();
        char character = 'A';

        for (int i = 0; i < ALPHABET_LENGTH; i++) {
            alphabetMap.put(character, i - 1);
            character++;
        }

        int value = 0;

        char[] values = string.toCharArray();
        int index = 0;

        for (int i = values.length - 1; i >= 0; i--) {
            value += alphabetMap.get(values[i]) + (int) Math.pow(ALPHABET_LENGTH, index);
            index++;
        }

        // System.out.println(value);

        return value;
    }

    /**
     * Provides an Excel-like letter numbering, given num bigger than zero.
     * @param num To transform into letter. Starts from 0 
     * @return String
     */
    private String buildString(int num) {

        num += 1;
        StringBuffer buf = new StringBuffer();

        while (num > 0) {
            int remainder = (num - 1) % ALPHABET_LENGTH; // Adjust for 0-based indexing
            char ch = (char) (remainder + 'A');
            buf.insert(0, ch); // Prepend to maintain correct order
            num = (num - 1) / ALPHABET_LENGTH; // Update number
        }

        return buf.toString();
    }

    @Override
    public int getInteger() {
        return this.value;
    }
    @Override
    public String getString() {
        return this.string;
    }
    @Override
    public boolean equals(Object other) {
        if ( !(other instanceof CharedInt) ) return false;
        return this.value == ((CharedInt)other).getInteger();
    }
}
