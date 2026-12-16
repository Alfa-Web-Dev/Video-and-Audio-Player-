package com.tiktok.iap.billing.client;

import android.app.Application;
import android.content.SharedPreferences;
import com.tiktok.TikTokBusinessSdk;

/* JADX INFO: loaded from: classes6.dex */
public final class BillCache {
    private static final long DEF_LAST = 1735660800000L;
    private static final String F_NAME = "com.tiktok.sdk.pay";
    private static final String K_INAPP_LAST = "inapp_last";
    private static final String K_SUBS_LAST = "subs_last";
    private static volatile BillCache sInstance;
    private SharedPreferences mSP;

    private BillCache() {
        this.mSP = null;
    }

    public static BillCache getInstance() {
        if (sInstance != null) goto L16;
        monitor-enter(BillCache.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (sInstance != null) goto L11;
        sInstance = new BillCache();     // Catch: Throwable -> L9
    L11:
        monitor-exit(BillCache.class);     // Catch: Throwable -> L9
    L16:
        return sInstance;
    }

    private SharedPreferences getSP() {
        if (this.mSP != null) goto L8;
        Application r3 = TikTokBusinessSdk.getApplicationContext();     // Catch: Throwable -> L9
        if (r3 == null) goto L8;
        this.mSP = r3.getSharedPreferences(F_NAME, 0);     // Catch: Throwable -> L9
    L8:
        return this.mSP;
    }

    public long getINAPPLast() {
        SharedPreferences r3 = getSP();
        if (r3 != null) goto L5;
        return DEF_LAST;
    L5:
        return r3.getLong(K_INAPP_LAST, DEF_LAST);
    }

    public long getSUBSLast() {
        SharedPreferences r3 = getSP();
        if (r3 != null) goto L5;
        return DEF_LAST;
    L5:
        return r3.getLong(K_SUBS_LAST, DEF_LAST);
    }

    public void saveINAPPLast(long r3) {
        if (r3 <= 0) goto L11;
        SharedPreferences r4 = getSP();     // Catch: Throwable -> L8
        if (r4 == null) goto L12;
        r4.edit().putLong(K_INAPP_LAST, r3).apply();     // Catch: Throwable -> L8
        return;
    L12:
        return;
    L13:
        return;
    }

    public void saveSUBSLast(long r3) {
        if (r3 <= 0) goto L11;
        SharedPreferences r4 = getSP();     // Catch: Throwable -> L8
        if (r4 == null) goto L12;
        r4.edit().putLong(K_SUBS_LAST, r3).apply();     // Catch: Throwable -> L8
        return;
    L12:
        return;
    L13:
        return;
    }
}
