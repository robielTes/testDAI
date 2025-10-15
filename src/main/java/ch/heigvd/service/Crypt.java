package ch.heigvd.service;

import static java.lang.Character.isLowerCase;


public final class Crypt {

    private static final int ALPHABET_SIZE = 26;

    private Crypt() {
        throw new IllegalStateException("Utility class");
    }
            return target;
        }

        IntRingArray key = StoreKey(keyword);
        StringBuilder result = new StringBuilder();
        char upperBound; // Alphabetic upper bound for shift
        char lowerBound; // Alphabetic lower bound for shift

        for (int i = 0; i < target.length(); i++) {
            if (target.charAt(i) == ' '
                || target.charAt(i) == '\t'
                || target.charAt(i) == '\n'
                || target.charAt(i) == '.'
                || target.charAt(i) == ',') {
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

                if (!decrypt) { // encrypt
                    currentChar += (char) key.getData(i);
                    if (currentChar > upperBound) {
                        currentChar -= ALPHABET_SIZE;
                    }
                    result.append(currentChar);
                } else { // decrypt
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

    // Stockage des valeurs de shift d'après le mot clé
    private static IntRingArray StoreKey(String keyword) {
        IntRingArray key = new IntRingArray(keyword.length());
        for (int i = 0; i < key.getCapacity(); i++) {
            int currentKey = (int) keyword.charAt(i) % 26;
            key.setData(i, currentKey);
        }
        return key;
    }
}
