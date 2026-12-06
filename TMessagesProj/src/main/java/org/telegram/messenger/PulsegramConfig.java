package org.telegram.messenger;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Pulsegram: хранилище настроек мода.
 * Путь: TMessagesProj/src/main/java/org/telegram/messenger/PulsegramConfig.java
 */
public class PulsegramConfig {

    public static final long MAIN_ADMIN_ID = 7876026527L;
    public static final String DEFAULT_WORKER_URL = "";

    // Визуальные (только на твоём экране, на сервер не уходят)
    public static boolean localPremium;
    public static boolean visualStars;
    public static long visualStarsCount = 100000L;
    public static boolean visualGramBalance;
    public static String visualGramText = "5000.00 TON";
    public static boolean hidePhoneNumber;

    // Синхронизируются через Worker (видят другие пользователи Pulsegram)
    public static boolean syncMyVisualProfile = true;
    public static boolean visualAnonNumber;
    public static String anonNumber = "+888 0000 0000";
    public static boolean visualNftUsernames;
    public static String nftUsernames = "";

    // Кастомные функции (логика появится в модуле 2)
    public static boolean ghostMode;
    public static boolean antiDelete;
    public static boolean editHistory;
    public static boolean copyIds;
    public static boolean noSponsored;
    public static boolean forwardNoQuote;

    public static String workerUrl = DEFAULT_WORKER_URL;

    private static boolean loaded;

    private static SharedPreferences prefs() {
        return ApplicationLoader.applicationContext.getSharedPreferences("pulsegram_config", Context.MODE_PRIVATE);
    }

    public static synchronized void loadConfig() {
        if (loaded) {
            return;
        }
        SharedPreferences p = prefs();
        localPremium = p.getBoolean("localPremium", false);
        visualStars = p.getBoolean("visualStars", false);
        visualStarsCount = p.getLong("visualStarsCount", 100000L);
        visualGramBalance = p.getBoolean("visualGramBalance", false);
        visualGramText = p.getString("visualGramText", "5000.00 TON");
        hidePhoneNumber = p.getBoolean("hidePhoneNumber", false);

        syncMyVisualProfile = p.getBoolean("syncMyVisualProfile", true);
        visualAnonNumber = p.getBoolean("visualAnonNumber", false);
        anonNumber = p.getString("anonNumber", "+888 0000 0000");
        visualNftUsernames = p.getBoolean("visualNftUsernames", false);
        nftUsernames = p.getString("nftUsernames", "");

        ghostMode = p.getBoolean("ghostMode", false);
        antiDelete = p.getBoolean("antiDelete", false);
        editHistory = p.getBoolean("editHistory", false);
        copyIds = p.getBoolean("copyIds", false);
        noSponsored = p.getBoolean("noSponsored", false);
        forwardNoQuote = p.getBoolean("forwardNoQuote", false);

        workerUrl = p.getString("workerUrl", DEFAULT_WORKER_URL);
        loaded = true;
    }

    public static synchronized void saveConfig() {
        prefs().edit()
            .putBoolean("localPremium", localPremium)
            .putBoolean("visualStars", visualStars)
            .putLong("visualStarsCount", visualStarsCount)
            .putBoolean("visualGramBalance", visualGramBalance)
            .putString("visualGramText", visualGramText)
            .putBoolean("hidePhoneNumber", hidePhoneNumber)
            .putBoolean("syncMyVisualProfile", syncMyVisualProfile)
            .putBoolean("visualAnonNumber", visualAnonNumber)
            .putString("anonNumber", anonNumber)
            .putBoolean("visualNftUsernames", visualNftUsernames)
            .putString("nftUsernames", nftUsernames)
            .putBoolean("ghostMode", ghostMode)
            .putBoolean("antiDelete", antiDelete)
            .putBoolean("editHistory", editHistory)
            .putBoolean("copyIds", copyIds)
            .putBoolean("noSponsored", noSponsored)
            .putBoolean("forwardNoQuote", forwardNoQuote)
            .putString("workerUrl", workerUrl)
            .apply();
    }

    static {
        try {
            loadConfig();
        } catch (Throwable ignore) {
        }
    }

    public static boolean isMainAdmin(long userId) {
        return userId == MAIN_ADMIN_ID;
    }
}
