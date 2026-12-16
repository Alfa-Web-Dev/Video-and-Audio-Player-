package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.ContextCompat;
import androidx.webkit.ProxyConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class Store {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SharedPreferences f44283a;

    static class Token {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f44284d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f44285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f44286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f44287c;

        static {
            f44284d = TimeUnit.DAYS.toMillis(7);
        }

        private Token(String r3, String r4, long r5) {
            this.f44285a = r3;
            this.f44286b = r4;
            this.f44287c = r5;
        }

        static String a(String r3, String r4, long r5) {
            JSONObject r6 = new JSONObject();     // Catch: JSONException -> L4
            r6.put(BidResponsed.KEY_TOKEN, r3);     // Catch: JSONException -> L4
            r6.put("appVersion", r4);     // Catch: JSONException -> L4
            r6.put(CampaignEx.JSON_KEY_TIMESTAMP, r5);     // Catch: JSONException -> L4
            return r6.toString();
        L4:
            e = move-exception;
            Log.w("FirebaseMessaging", "Failed to encode token: " + e);
            return null;
        }

        static Token c(String r6) {
            if (TextUtils.isEmpty(r6) == false) goto L6;
            return null;
        L6:
            if (r6.startsWith("{") == false) goto L13;
            JSONObject r3 = new JSONObject(r6);     // Catch: JSONException -> L9
            return new Token(r3.getString(BidResponsed.KEY_TOKEN), r3.getString("appVersion"), r3.getLong(CampaignEx.JSON_KEY_TIMESTAMP));
        L9:
            e = move-exception;
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        L13:
            return new Token(r6, null, 0);
        }

        boolean b(String r7) {
            if (System.currentTimeMillis() <= (this.f44287c + f44284d)) goto L5;
            return true;
        L5:
            if (r7.equals(this.f44286b) == false) goto L11;
            return false;
        L11:
            return true;
        }
    }

    public Store(Context r3) {
        this.f44283a = r3.getSharedPreferences("com.google.android.gms.appid", 0);
        a(r3, "com.google.android.gms.appid-no-backup");
    }

    private void a(Context r3, String r4) {
        File r5 = new File(ContextCompat.getNoBackupFilesDir(r3), r4);
        if (r5.exists() == true) goto L21;
    L11:
        e = move-exception;
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L20;
        Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
        return;
    L20:
        return;
    L6:
        if (r5.createNewFile() == true) goto L8;
        return;
    L8:
        if (e() == true) goto L19;
        Log.i("FirebaseMessaging", "App restored, clearing state");     // Catch: IOException -> L11
        c();     // Catch: IOException -> L11
        return;
    L19:
        return;
    }

    private String b(String r3, String r4) {
        return r3 + "|T|" + r4 + "|" + ProxyConfig.MATCH_ALL_SCHEMES;
    }

    public synchronized void c() {
        monitor-enter(this);
        this.f44283a.edit().clear().commit();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized Token d(String r3, String r4) {
        monitor-enter(this);
        Token r5 = Token.c(this.f44283a.getString(b(r3, r4), null));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean e() {
        monitor-enter(this);
        boolean r3 = this.f44283a.getAll().isEmpty();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void f(String r3, String r4, String r5, String r6) {
        monitor-enter(this);
        String r7 = Token.a(r5, r6, System.currentTimeMillis());     // Catch: Throwable -> L10
        if (r7 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        SharedPreferences.Editor r8 = this.f44283a.edit();     // Catch: Throwable -> L10
        r8.putString(b(r3, r4), r7);     // Catch: Throwable -> L10
        r8.commit();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
