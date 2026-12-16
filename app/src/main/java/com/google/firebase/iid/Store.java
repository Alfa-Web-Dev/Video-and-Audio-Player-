package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.core.content.ContextCompat;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class Store {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SharedPreferences f44049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Context f44050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f44051c;

    static class Token {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f44052d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f44053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f44054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f44055c;

        static {
            f44052d = TimeUnit.DAYS.toMillis(7);
        }

        private Token(String r3, String r4, long r5) {
            this.f44053a = r3;
            this.f44054b = r4;
            this.f44055c = r5;
        }

        static String a(String r3, String r4, long r5) {
            JSONObject r6 = new JSONObject();     // Catch: JSONException -> L4
            r6.put(BidResponsed.KEY_TOKEN, r3);     // Catch: JSONException -> L4
            r6.put("appVersion", r4);     // Catch: JSONException -> L4
            r6.put(CampaignEx.JSON_KEY_TIMESTAMP, r5);     // Catch: JSONException -> L4
            return r6.toString();
        L4:
            e = move-exception;
            String r7 = String.valueOf(e);
            StringBuilder r8 = new StringBuilder(r7.length() + 24);
            r8.append("Failed to encode token: ");
            r8.append(r7);
            Log.w("FirebaseInstanceId", r8.toString());
            return null;
        }

        static String b(Token r3) {
            if (r3 != null) goto L6;
            return null;
        L6:
            return r3.f44053a;
        }

        static Token d(String r6) {
            if (TextUtils.isEmpty(r6) == false) goto L6;
            return null;
        L6:
            if (r6.startsWith("{") == false) goto L13;
            JSONObject r3 = new JSONObject(r6);     // Catch: JSONException -> L9
            return new Token(r3.getString(BidResponsed.KEY_TOKEN), r3.getString("appVersion"), r3.getLong(CampaignEx.JSON_KEY_TIMESTAMP));
        L9:
            e = move-exception;
            String r7 = String.valueOf(e);
            StringBuilder r4 = new StringBuilder(r7.length() + 23);
            r4.append("Failed to parse token: ");
            r4.append(r7);
            Log.w("FirebaseInstanceId", r4.toString());
            return null;
        L13:
            return new Token(r6, null, 0);
        }

        boolean c(String r7) {
            if (System.currentTimeMillis() <= (this.f44055c + f44052d)) goto L5;
            return true;
        L5:
            if (r7.equals(this.f44054b) == false) goto L11;
            return false;
        L11:
            return true;
        }
    }

    public Store(Context r3) {
        this.f44051c = new ArrayMap();
        this.f44050b = r3;
        this.f44049a = r3.getSharedPreferences("com.google.android.gms.appid", 0);
        a("com.google.android.gms.appid-no-backup");
    }

    private void a(String r4) {
        File r3 = new File(ContextCompat.getNoBackupFilesDir(this.f44050b), "com.google.android.gms.appid-no-backup");
        if (r3.exists() == true) goto L25;
    L11:
        e = move-exception;
        if (Log.isLoggable("FirebaseInstanceId", 3) == false) goto L24;
        String r5 = String.valueOf(e.getMessage());
        if (r5.length() == 0) goto L17;
        String r6 = "Error creating file in no backup dir: ".concat(r5);
    L18:
        Log.d("FirebaseInstanceId", r6);
        return;
    L17:
        r6 = new String("Error creating file in no backup dir: ");
        goto L18
    L24:
        return;
    L6:
        if (r3.createNewFile() == true) goto L8;
        return;
    L8:
        if (g() == true) goto L23;
        Log.i("FirebaseInstanceId", "App restored, clearing state");     // Catch: IOException -> L11
        d();     // Catch: IOException -> L11
        return;
    L23:
        return;
    }

    static String b(String r3, String r4) {
        StringBuilder r5 = new StringBuilder(String.valueOf(r3).length() + 6);
        r5.append(r3);
        r5.append("|S|cre");
        return r5.toString();
    }

    private String c(String r5, String r6, String r7) {
        int r3 = String.valueOf(r5).length();
        int r4 = String.valueOf(r6).length();
        int r8 = (r3 + 4) + r4;
        StringBuilder r9 = new StringBuilder(r8 + String.valueOf(r7).length());
        r9.append(r5);
        r9.append("|T|");
        r9.append(r6);
        r9.append("|");
        r9.append(r7);
        return r9.toString();
    }

    private long e(String r3) {
        String r4 = this.f44049a.getString(b(r3, "cre"), null);
        if (r4 != null) goto L9;
        return 0;
    L9:
        return Long.parseLong(r4);
    L11:
        return 0;
    }

    private long j(String r6) {
        long r3 = System.currentTimeMillis();
        String r4 = b(r6, "cre");
        if (this.f44049a.contains(r4) == true) goto L7;
        SharedPreferences.Editor r5 = this.f44049a.edit();
        r5.putString(b(r6, "cre"), String.valueOf(r3));
        r5.commit();
        return r3;
    L7:
        return e(r6);
    }

    public synchronized void d() {
        monitor-enter(this);
        this.f44051c.clear();     // Catch: Throwable -> L6
        this.f44049a.edit().clear().commit();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized Token f(String r3, String r4, String r5) {
        monitor-enter(this);
        Token r6 = Token.d(this.f44049a.getString(c(r3, r4, r5), null));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r6;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean g() {
        monitor-enter(this);
        boolean r3 = this.f44049a.getAll().isEmpty();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void h(String r3, String r4, String r5, String r6, String r7) {
        monitor-enter(this);
        String r8 = Token.a(r6, r7, System.currentTimeMillis());     // Catch: Throwable -> L10
        if (r8 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        SharedPreferences.Editor r9 = this.f44049a.edit();     // Catch: Throwable -> L10
        r9.putString(c(r3, r4, r5), r8);     // Catch: Throwable -> L10
        r9.commit();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized long i(String r5) {
        monitor-enter(this);
        long r3 = j(r5);     // Catch: Throwable -> L6
        this.f44051c.put(r5, Long.valueOf(r3));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
