package org.telegram.messenger;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/**
 * Pulsegram: локальное хранилище удалённых сообщений и истории правок.
 * Путь: TMessagesProj/src/main/java/org/telegram/messenger/PulsegramMessageStore.java
 */
public class PulsegramMessageStore {

    private static final int MAX_DELETED = 20000;
    private static final String SEP = "\u0001";

    private static final LinkedHashSet<String> deleted = new LinkedHashSet<>();
    private static boolean deletedLoaded;

    private static SharedPreferences prefs() {
        return ApplicationLoader.applicationContext.getSharedPreferences("pulsegram_messages", Context.MODE_PRIVATE);
    }

    // Для каналов id уникален в рамках канала, для остальных чатов id общий для аккаунта.
    private static String key(long dialogId, int id) {
        long scope = dialogId <= -1000000000000L ? dialogId : 0;
        return scope + ":" + id;
    }

    private static synchronized void loadDeleted() {
        if (deletedLoaded) {
            return;
        }
        deletedLoaded = true;
        try {
            java.util.Set<String> set = prefs().getStringSet("deleted", null);
            if (set != null) {
                deleted.addAll(set);
            }
        } catch (Throwable ignore) {
        }
    }

    public static synchronized void markDeleted(long dialogId, List<Integer> ids) {
        loadDeleted();
        for (int i = 0; i < ids.size(); i++) {
            deleted.add(key(dialogId, ids.get(i)));
        }
        while (deleted.size() > MAX_DELETED) {
            Iterator<String> it = deleted.iterator();
            it.next();
            it.remove();
        }
        try {
            prefs().edit().putStringSet("deleted", new LinkedHashSet<>(deleted)).apply();
        } catch (Throwable ignore) {
        }
    }

    public static synchronized boolean isDeleted(long dialogId, int id) {
        loadDeleted();
        return deleted.contains(key(dialogId, id));
    }

    // История правок: первая увиденная версия и все последующие
    public static synchronized void recordText(long dialogId, int id, String text) {
        if (text == null || text.length() == 0) {
            return;
        }
        try {
            String k = "e_" + key(dialogId, id);
            String old = prefs().getString(k, null);
            if (old == null) {
                prefs().edit().putString(k, text).apply();
                return;
            }
            String[] parts = old.split(SEP, -1);
            if (parts[parts.length - 1].equals(text) || parts.length >= 30) {
                return;
            }
            prefs().edit().putString(k, old + SEP + text).apply();
        } catch (Throwable ignore) {
        }
    }

    public static synchronized List<String> getHistory(long dialogId, int id) {
        ArrayList<String> result = new ArrayList<>();
        try {
            String old = prefs().getString("e_" + key(dialogId, id), null);
            if (old != null) {
                for (String s : old.split(SEP, -1)) {
                    result.add(s);
                }
            }
        } catch (Throwable ignore) {
        }
        return result;
    }
}
