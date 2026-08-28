package com.momos.molocalizedsigns.client;

import com.momos.molocalizedsigns.config.MoLocalizedSignsConfig;
import net.minecraft.network.chat.Component;

public final class SignLocalization {

    private SignLocalization() {
    }

    /**
     * 尝试将告示牌文本识别为本地化 Key。
     * 默认格式：
     * <t.mo.e>
     * 实际使用的 translation key：
     * t.mo.e
     */
    public static Component tryLocalize(Component original) {
        if (!MoLocalizedSignsConfig.ENABLED.get()) {
            return null;
        }

        if (original == null) {
            return null;
        }

        String text = original.getString();

        String prefix = MoLocalizedSignsConfig.PREFIX.get();
        String suffix = MoLocalizedSignsConfig.SUFFIX.get();
        String keyPrefix = MoLocalizedSignsConfig.KEY_PREFIX.get();

        if (prefix == null || suffix == null || keyPrefix == null) {
            return null;
        }

        if (!text.startsWith(prefix) || !text.endsWith(suffix)) {
            return null;
        }

        int start = prefix.length();
        int end = text.length() - suffix.length();

        // 防止 prefix / suffix 重叠或者内容为空
        if (start >= end) {
            return null;
        }

        String key = text.substring(start, end);

        if (!key.startsWith(keyPrefix)) {
            return null;
        }

        if (!isValidKey(key)) {
            return null;
        }

        return Component.translatable(key);
    }

    /**
     * 检查 translation key 是否符合 Minecraft 常见的命名规则。
     *
     * 目前要求：
     * - 小写英文字母
     * - 数字
     * - 下划线
     * - .
     * - 至少包含一个 .
     */
    private static boolean isValidKey(String key) {
        if (key.isEmpty()) {
            return false;
        }
        boolean hasDot = false;
        for (int i = 0; i < key.length(); i++) {
            char c = key.charAt(i);
            if (c == '.') {
                hasDot = true;
                continue;
            }
            if (c >= 'a' && c <= 'z') {
                continue;
            }
            if (c >= '0' && c <= '9') {
                continue;
            }
            if (c == '_') {
                continue;
            }
            return false;
        }
        return hasDot;
    }
}