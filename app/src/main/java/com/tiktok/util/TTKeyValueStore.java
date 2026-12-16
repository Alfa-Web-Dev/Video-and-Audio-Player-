package com.tiktok.util;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TTKeyValueStore {
    private SharedPreferences preferences;

    public TTKeyValueStore(Context r3) {
        this.preferences = null;
        this.preferences = r3.getApplicationContext().getSharedPreferences(TTConst.TTSDK_KEY_VALUE_STORE, 0);     // Catch: Throwable -> L5
        return;
    }

    public String get(String r3) {
        SharedPreferences r4 = this.preferences;
        if (r4 != null) goto L7;
        return "";
    L7:
        return r4.getString(r3, null);
    }

    public int getInt(String r3) {
        return this.preferences.getInt(r3, 0);
    }

    public void set(String r3, Object r4) {
        SharedPreferences r5 = this.preferences;
        if (r5 != null) goto L5;
        return;
    L5:
        r5.edit().putString(r3, r4.toString()).apply();
    }

    public void set(HashMap<String, Object> r4) {
        SharedPreferences r3 = this.preferences;
        if (r3 != null) goto L5;
        return;
    L5:
        SharedPreferences.Editor r5 = r3.edit();
        Iterator<Map.Entry<String, Object>> r6 = r4.entrySet().iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        Map.Entry<String, Object> r7 = r6.next();
        r5.putString(r7.getKey(), r7.getValue().toString());
        goto L7
    L9:
        r5.apply();
    }
}
