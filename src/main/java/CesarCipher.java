public class CesarCipher {
    public static String encrypt(String text, int key) {
        return cesarCipher(text, key);
    }

    public static String decrypt(String text, int key) {
        return cesarCipher(text, -key);
    }

    private static String cesarCipher(String text, int key) {
        String ALPHABET = FileUtils.getAlphabet();
        int ALPHABET_SIZE = FileUtils.getAlphabetSize();

        StringBuilder result = new StringBuilder();

        for (char character : text.toCharArray()) {
            char lowerChar = Character.toLowerCase(character);
            int index = ALPHABET.indexOf(lowerChar);

            if (index != -1) {
                int newIndex = (index + key) % ALPHABET_SIZE;
                if (newIndex < 0) {
                    newIndex += ALPHABET_SIZE;
                }

                char encryptedChar = ALPHABET.charAt(newIndex);

                if (Character.isUpperCase(character)) {
                    encryptedChar = Character.toUpperCase(encryptedChar);
                }
                result.append(encryptedChar);

            } else {
                result.append(character);
            }
        }
        return result.toString();
    }
}