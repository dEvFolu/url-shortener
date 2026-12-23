package shortener;

import java.security.SecureRandom;

public class CodeGenerator {
    private static final String allowedCharacters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private final SecureRandom secureRandom = new SecureRandom();

    public String generate() {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < 7; i++) {
            int pos = secureRandom.nextInt(allowedCharacters.length());
            char ch = allowedCharacters.charAt(pos);
            stringBuilder.append(ch);
        }
        return stringBuilder.toString();
    }
}

