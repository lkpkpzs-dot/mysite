package org.lkp.lkp.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/**
 * 管理员认证密码哈希工具类。
 */
public final class PasswordUtil {
    private PasswordUtil() {
    }

    /**
     * 使用SHA-256算法哈希密码。
     *
     * @param value 原始密码
     * @return 哈希后的密码字符串
     */
    public static String sha256(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(value.getBytes(StandardCharsets.UTF_8));
            StringBuilder builder = new StringBuilder();
            for (byte b : hash) {
                builder.append(String.format("%02x", b));
            }
            return builder.toString();
        } catch (Exception ex) {
            throw new IllegalStateException("Cannot hash password", ex);
        }
    }
}
