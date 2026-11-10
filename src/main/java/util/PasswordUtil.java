package util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    // Хеширование пароля
    public static String hashPassword(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt(12));
    }

    // Проверка пароля
    public static boolean verifyPassword(String password, String hashedPassword) {
        return BCrypt.checkpw(password, hashedPassword);
    }

    // Простая проверка (без BCrypt - для тестов)
    public static boolean verifySimple(String password, String dbPassword) {
        return password.equals(dbPassword);
    }
}