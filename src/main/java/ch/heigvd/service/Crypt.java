package ch.heigvd.service;

public class Crypt {

    // method -> 1 if encrypt, 0 if decrypt
    public static String Crypt(String target, String keyword, boolean method) {
        if (keyword.equals("")) {
            return target;
        }

        IntRingArray key = StoreKey(keyword);
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < target.length(); i++) {
            if (target.charAt(i) == ' ' || target.charAt(i) == '\t') {
                result.append(target.charAt(i));
            } else if (!method) {
                result.append((char)(target.charAt(i) - key.getData(i)));
            } else if (method) {
                result.append((char)(target.charAt(i) + key.getData(i)));
            }
        }

        return result.toString();
    }

    // Stockage des valeurs de shift d'après le mot clé
    private static IntRingArray StoreKey(String keyword) {
        IntRingArray key = new IntRingArray(keyword.length());
        for (int i = 0; i < key.getCapacity(); i++) {
            key.setData(i, (int) keyword.charAt(i));
        }
        return key;
    }
}
