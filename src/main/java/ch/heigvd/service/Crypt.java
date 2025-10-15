package ch.heigvd.service;

import static java.lang.Character.isLowerCase;
import static java.lang.Character.isUpperCase;

public final class Crypt {

    // method -> 1 if encrypt, 0 if decrypt
    public static String Crypt(String target, String keyword, boolean method) {
        if (keyword.equals("")) {
    private static final int ALPHABET_SIZE = 26;

    private Crypt() {
        throw new IllegalStateException("Utility class");
    }
            return target;
        }

        IntRingArray key = StoreKey(keyword);
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < target.length(); i++) {
            if (target.charAt(i) == ' '
                || target.charAt(i) == '\t'
                || target.charAt(i) == '\n'
                || target.charAt(i) == '.'
                || target.charAt(i) == ',') {
                result.append(target.charAt(i));
            } else if (!method) { // encrypt
                char currentChar = (char) (target.charAt(i) + key.getData(i));
                if (isUpperCase(target.charAt(i))) {
                    if (currentChar > 'Z') {
                        currentChar -= 26;
                    }
                } else if (isLowerCase(target.charAt(i))) {
                    if (currentChar > 'z') {
                        currentChar -= 26;
                    }
                }
                result.append(currentChar);
            } else if (method) { // decrypt
                char currentChar = (char) (target.charAt(i) - key.getData(i));
                if (isUpperCase(target.charAt(i))) {
                    if (currentChar < 'A') {
                        currentChar += 26;
                    }
                } else if (isLowerCase(target.charAt(i))) {
                    if (currentChar < 'a') {
                        currentChar += 26;
                    }
                }
                result.append(currentChar);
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
