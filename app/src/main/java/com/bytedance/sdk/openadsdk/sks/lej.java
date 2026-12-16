package com.bytedance.sdk.openadsdk.sks;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class lej {
    private final String lej;
    private final Context nf;
    private SharedPreferences qam;

    public lej(Context r3, String r4) {
        this.nf = r3;
        this.lej = r4;
    }

    public long nf(String r5, long r6) {
        SharedPreferences r3 = qam();     // Catch: Throwable -> L9
        if (r3 != null) goto L5;
    L11:
        return r6;
    L5:
        if (r3.contains(r5) == false) goto L11;
        return r3.getLong(r5, r6);
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "XOs5uQyybg==", 128);
        Log.i("SPUnit", this.lej + th.getMessage());
        return r6;
    }

    public SharedPreferences qam() {
        SharedPreferences r3 = this.qam;
        if (r3 == null) goto L6;
        return r3;
    L6:
        if (TextUtils.isEmpty(this.lej) == true) goto L16;
        Context r4 = this.nf;
        if (r4 == null) goto L20;
        this.qam = r4.getSharedPreferences(this.lej, 0);     // Catch: Throwable -> L12
    L15:
        return this.qam;
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "XOs5pgu9e8KEesVYihSyLVXtKIY=", 36);
        Log.e("SPUnit", th.getMessage());
        goto L15
    L20:
        return null;
    L16:
        return null;
    }

    public void nf() {
        SharedPreferences r3 = qam();
        if (r3 == null) goto L6;
        SharedPreferences.Editor r4 = r3.edit();
        r4.clear();
        r4.commit();
        return;
    }

    public void qam(JSONObject r10) {
        SharedPreferences r4 = qam();     // Catch: Throwable -> L35
        if (r4 == null) goto L70;
        SharedPreferences.Editor r5 = r4.edit();     // Catch: Throwable -> L35
        Iterator<String> r6 = r10.keys();     // Catch: Throwable -> L35
    L7:
        if (r6.hasNext() == false) goto L37;
        String r7 = r6.next();     // Catch: Throwable -> L35
    L10:
        if (TextUtils.isEmpty(r7) == true) goto L7;
        Object r8 = r10.get(r7);     // Catch: Throwable -> L14
        if ((r8 instanceof Integer) == true) goto L13;
        if ((r8 instanceof Long) == true) goto L18;
        if ((r8 instanceof String) == true) goto L21;
        if ((r8 instanceof Boolean) == true) goto L24;
        if ((r8 instanceof Float) == true) goto L27;
        if ((r8 instanceof Double) == true) goto L30;
        r5.putString(r7, String.valueOf(r8));     // Catch: Throwable -> L14
        goto L7
    L30:
        r5.putFloat(r7, ((Double) r8).floatValue());     // Catch: Throwable -> L14
        goto L7
    L27:
        r5.putFloat(r7, ((Float) r8).floatValue());     // Catch: Throwable -> L14
        goto L7
    L24:
        r5.putBoolean(r7, ((Boolean) r8).booleanValue());     // Catch: Throwable -> L14
        goto L7
    L21:
        r5.putString(r7, (String) r8);     // Catch: Throwable -> L14
        goto L7
    L18:
        r5.putLong(r7, ((Long) r8).longValue());     // Catch: Throwable -> L14
        goto L7
    L13:
        r5.putInt(r7, ((Integer) r8).intValue());     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "S/s5vxCzZw==", 70);     // Catch: Throwable -> L35
        Log.e("SPUnit", th.getMessage());     // Catch: Throwable -> L35
        goto L7
    L37:
        r5.apply();     // Catch: Throwable -> L35
        return;
    L70:
        return;
    L35:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "S/s5vxCzZw==", 77);
        Log.e("SPUnit", th.getMessage());
    }

    public void qam(String r3, long r4) {
        SharedPreferences r5 = qam();     // Catch: Throwable -> L6
        if (r5 == null) goto L8;
        SharedPreferences.Editor r6 = r5.edit();     // Catch: Throwable -> L6
        r6.putLong(r3, r4);     // Catch: Throwable -> L6
        r6.apply();     // Catch: Throwable -> L6
        return;
    L8:
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "S/s5uQyybg==", 92);
        Log.e("SPUnit", th.getMessage());
    }

    public int qam(String r5, int r6) {
        SharedPreferences r3 = qam();     // Catch: Throwable -> L9
        if (r3 != null) goto L5;
    L11:
        return r6;
    L5:
        if (r3.contains(r5) == false) goto L11;
        return r3.getInt(r5, r6);
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "XOs5vA2o", Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE);
        Log.i("SPUnit", this.lej + th.getMessage());
        return r6;
    }

    public String qam(String r5, String r6) {
        SharedPreferences r3 = qam();     // Catch: Throwable -> L9
        if (r3 != null) goto L5;
    L11:
        return r6;
    L5:
        if (r3.contains(r5) == false) goto L11;
        return r3.getString(r5, r6);
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "XOs5pheuYMmH", 142);
        Log.i("SPUnit", this.lej + th.getMessage());
        return r6;
    }

    public boolean qam(String r5, boolean r6) {
        SharedPreferences r3 = qam();     // Catch: Throwable -> L9
        if (r3 != null) goto L5;
    L11:
        return r6;
    L5:
        if (r3.contains(r5) == false) goto L11;
        return r3.getBoolean(r5, r6);
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "XOs5twyzZcKBRA==", 170);
        Log.i("SPUnit", this.lej + th.getMessage());
        return r6;
    }

    public <T> T qam(String r4, T r5, nf.qam<T> r6) {
        if (r4 != null) goto L4;
    L20:
        return r5;
    L4:
        if (r4.isEmpty() == true) goto L20;
        SharedPreferences r3 = qam();     // Catch: Throwable -> L18
        if (r3 == null) goto L20;
        if (r3.contains(r4) == false) goto L20;
        String r7 = r3.getString(r4, null);     // Catch: Throwable -> L18
        if (r7 == null) goto L20;
        if (r6 == null) goto L20;
        T r8 = r6.nf(r7);     // Catch: Throwable -> L18
        if (r8 == null) goto L20;
        return r8;
    L18:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "XOs5ugG2bMSU", 198);
        Log.i("SPUnit", this.lej + th.getMessage());
        goto L20
    }
}
