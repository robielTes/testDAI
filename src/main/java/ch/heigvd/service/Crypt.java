package ch.heigvd.service;

import static java.lang.Character.isLowerCase;

/**
 * Java class for String encryption and decryption.
 */
public final class Crypt {

    private static final int ALPHABET_SIZE = 26;

    /**
     * Private constructor to avoid automatic constructor for
     * a non instantiated/utility class.
     */
    private Crypt() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Encrypts a target String through a modified Caesar
     * cipher method. Shifts the values of each char of
     * the target with the values of a given keyword.
     *
     * @param target        the target text
     * @param secretWord    the encrypting keyword
     * @param decrypt       false to encrypt, true to decrypt
     *
     * @return the resulting String, either encrypted or decrypted
     */
    public static String Crypt(String target, String secretWord, boolean decrypt) {
        if (secretWord.isEmpty()) {
            System.out.println("Invalid secret word! Content will remain unchanged in output.");
            return target;
        }

        IntRingArray key = StoreKey(secretWord);
        StringBuilder result = new StringBuilder();
        char upperBound; // Alphabetic upper bound for shift
        char lowerBound; // Alphabetic lower bound for shift

        for (int i = 0; i < target.length(); i++) { // Loop that parses through target and appends a new String with shifted values
            if (!Character.isAlphabetic(target.charAt(i))) { // Skips special characters
                result.append(target.charAt(i));
            } else {
                char currentChar = (target.charAt(i));

                if (isLowerCase(currentChar)) {
                    upperBound = 'z';
                    lowerBound = 'a';
                } else {
                    upperBound = 'Z';
                    lowerBound = 'A';
                }

                if (!decrypt) { // Encrypting
                    currentChar += (char) key.getData(i);
                    if (currentChar > upperBound) {
                        currentChar -= ALPHABET_SIZE;
                    }
                    result.append(currentChar);
                } else { // Decrypting
                    currentChar -= (char) key.getData(i);
                    if (currentChar < lowerBound) {
                        currentChar += ALPHABET_SIZE;
                    }
                    result.append(currentChar);
                }
            }
        }
        return result.toString();
    }

    /**
     * Stores reduced values of a given keyword in a
     * IntRingArray for looping.
     * @param secretWord    the encrypting keyword
     *
     * @return a IntRingArray containing all the
     * ASCII values of secretWord in int form
     */
    private static IntRingArray StoreKey(String secretWord) {
        IntRingArray key = new IntRingArray(secretWord.length());
        for (int i = 0; i < key.getCapacity(); i++) {
            int currentKey = secretWord.charAt(i) % ALPHABET_SIZE; // Range reduced from 0 to 25 for convenience
            key.setData(i, currentKey);
        }
        return key;
    }
}
