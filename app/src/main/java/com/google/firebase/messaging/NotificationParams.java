package com.google.firebase.messaging;

import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class NotificationParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f44265a;

    public NotificationParams(Bundle r3) {
        if (r3 == null) goto L7;
        this.f44265a = new Bundle(r3);
        return;
    L7:
        throw new NullPointerException("data");
    }

    private static int d(String r3) {
        int r4 = Color.parseColor(r3);
        if (r4 == (-16777216)) goto L6;
        return r4;
    L6:
        throw new IllegalArgumentException("Transparent color is invalid");
    }

    private static boolean s(String r3) {
        if (r3.startsWith("google.c.a.") == false) goto L5;
        return true;
    L5:
        if (r3.equals(TypedValues.TransitionType.S_FROM) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static boolean t(Bundle r3) {
        if ("1".equals(r3.getString("gcm.n.e")) == false) goto L5;
        return true;
    L5:
        if ("1".equals(r3.getString(v("gcm.n.e"))) == true) goto L11;
        return false;
    L11:
        return true;
    }

    private static boolean u(String r3) {
        if (r3.startsWith("google.c.") == false) goto L5;
        return true;
    L5:
        if (r3.startsWith("gcm.n.") == false) goto L7;
        return true;
    L7:
        if (r3.startsWith("gcm.notification.") == true) goto L14;
        return false;
    L14:
        return true;
    }

    private static String v(String r3) {
        if (r3.startsWith("gcm.n.") == true) goto L6;
        return r3;
    L6:
        return r3.replace("gcm.n.", "gcm.notification.");
    }

    private String w(String r3) {
        if (this.f44265a.containsKey(r3) == false) goto L5;
    L9:
        return r3;
    L5:
        if (r3.startsWith("gcm.n.") == false) goto L9;
        String r4 = v(r3);
        if (this.f44265a.containsKey(r4) == false) goto L9;
        return r4;
    }

    private static String z(String r3) {
        if (r3.startsWith("gcm.n.") == true) goto L5;
        return r3;
    L5:
        return r3.substring(6);
    }

    public boolean a(String r3) {
        String r4 = p(r3);
        if ("1".equals(r4) == false) goto L5;
        return true;
    L5:
        if (Boolean.parseBoolean(r4) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public Integer b(String r4) {
        String r3 = p(r4);
        if (TextUtils.isEmpty(r3) == true) goto L11;
        return Integer.valueOf(Integer.parseInt(r3));
    L6:
        Log.w("NotificationParams", "Couldn't parse value of " + z(r4) + "(" + r3 + ") into an int");
        return null;
    L11:
        return null;
    }

    public JSONArray c(String r4) {
        String r3 = p(r4);
        if (TextUtils.isEmpty(r3) == true) goto L11;
        return new JSONArray(r3);
    L6:
        Log.w("NotificationParams", "Malformed JSON for key " + z(r4) + ": " + r3 + ", falling back to default");
        return null;
    L11:
        return null;
    }

    int[] e() {
        JSONArray r3 = c("gcm.n.light_settings");
        if (r3 != null) goto L5;
        return null;
    L5:
        int[] r6 = new int[3];
    L10:
        e = move-exception;
        Log.w("NotificationParams", "LightSettings is invalid: " + r3 + ". " + e.getMessage() + ". Skipping setting LightSettings");
    L16:
        return null;
    L15:
        Log.w("NotificationParams", "LightSettings is invalid: " + r3 + ". Skipping setting LightSettings");
        goto L16
    L7:
        if (r3.length() != 3) goto L13;
        r6[0] = d(r3.optString(0));     // Catch: IllegalArgumentException -> L10 JSONException -> L15
        r6[1] = r3.optInt(1);     // Catch: IllegalArgumentException -> L10 JSONException -> L15
        r6[2] = r3.optInt(2);     // Catch: IllegalArgumentException -> L10 JSONException -> L15
        return r6;
    L13:
        throw new JSONException("lightSettings don't have all three fields");     // Catch: IllegalArgumentException -> L10 JSONException -> L15
    }

    public Uri f() {
        String r3 = p("gcm.n.link_android");
        if (TextUtils.isEmpty(r3) == false) goto L6;
        r3 = p("gcm.n.link");
    L6:
        if (TextUtils.isEmpty(r3) == false) goto L8;
        return null;
    L8:
        return Uri.parse(r3);
    }

    public Object[] g(String r5) {
        JSONArray r6 = c(r5 + "_loc_args");
        if (r6 != null) goto L6;
        return null;
    L6:
        int r3 = r6.length();
        String[] r4 = new String[r3];
        int r7 = 0;
    L7:
        if (r7 >= r3) goto L9;
        r4[r7] = r6.optString(r7);
        r7 = r7 + 1;
        goto L7
    L9:
        return r4;
    }

    public String h(String r3) {
        return p(r3 + "_loc_key");
    }

    public String i(Resources r6, String r7, String r8) {
        String r3 = h(r8);
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return null;
    L5:
        int r9 = r6.getIdentifier(r3, TypedValues.Custom.S_STRING, r7);
        if (r9 != 0) goto L9;
        Log.w("NotificationParams", z(r8 + "_loc_key") + " resource not found: " + r8 + " Default value will be used.");
        return null;
    L9:
        Object[] r4 = g(r8);
        if (r4 == null) goto L12;
        return r6.getString(r9, r4);
    L15:
        e = move-exception;
        Log.w("NotificationParams", "Missing format argument for " + z(r8) + ": " + Arrays.toString(r4) + " Default value will be used.", e);
        return null;
    L12:
        return r6.getString(r9);
    }

    public Long j(String r4) {
        String r3 = p(r4);
        if (TextUtils.isEmpty(r3) == true) goto L11;
        return Long.valueOf(Long.parseLong(r3));
    L6:
        Log.w("NotificationParams", "Couldn't parse value of " + z(r4) + "(" + r3 + ") into a long");
        return null;
    L11:
        return null;
    }

    public String k() {
        return p("gcm.n.android_channel_id");
    }

    Integer l() {
        Integer r3 = b("gcm.n.notification_count");
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.intValue() >= 0) goto L9;
        Log.w("FirebaseMessaging", "notificationCount is invalid: " + r3 + ". Skipping setting notificationCount.");
        return null;
    L9:
        return r3;
    }

    Integer m() {
        Integer r3 = b("gcm.n.notification_priority");
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.intValue() >= (-2)) goto L8;
    L11:
        Log.w("FirebaseMessaging", "notificationPriority is invalid " + r3 + ". Skipping setting notificationPriority.");
        return null;
    L8:
        if (r3.intValue() > 2) goto L11;
        return r3;
    }

    public String n(Resources r3, String r4, String r5) {
        String r6 = p(r5);
        if (TextUtils.isEmpty(r6) == true) goto L6;
        return r6;
    L6:
        return i(r3, r4, r5);
    }

    public String o() {
        String r3 = p("gcm.n.sound2");
        if (TextUtils.isEmpty(r3) == true) goto L5;
        return r3;
    L5:
        return p("gcm.n.sound");
    }

    public String p(String r3) {
        return this.f44265a.getString(w(r3));
    }

    public long[] q() {
        JSONArray r3 = c("gcm.n.vibrate_timings");
        if (r3 != null) goto L15;
        return null;
    L15:
    L13:
        Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + r3 + ". Skipping setting vibrateTimings.");
        return null;
    L6:
        if (r3.length() <= 1) goto L12;
        int r4 = r3.length();     // Catch: Throwable -> L13
        long[] r5 = new long[r4];     // Catch: Throwable -> L13
        int r6 = 0;
    L8:
        if (r6 >= r4) goto L10;
        r5[r6] = r3.optLong(r6);     // Catch: Throwable -> L13
        r6 = r6 + 1;     // Catch: Throwable -> L13
        goto L8
    L10:
        return r5;
    L12:
        throw new JSONException("vibrateTimings have invalid length");     // Catch: Throwable -> L13
    }

    Integer r() {
        Integer r3 = b("gcm.n.visibility");
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.intValue() >= (-1)) goto L8;
    L11:
        Log.w("NotificationParams", "visibility is invalid: " + r3 + ". Skipping setting visibility.");
        return null;
    L8:
        if (r3.intValue() > 1) goto L11;
        return r3;
    }

    public Bundle x() {
        Bundle r3 = new Bundle(this.f44265a);
        Iterator<String> r4 = this.f44265a.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        String r5 = r4.next();
        if (s(r5) == true) goto L4;
        r3.remove(r5);
        goto L4
    L8:
        return r3;
    }

    public Bundle y() {
        Bundle r3 = new Bundle(this.f44265a);
        Iterator<String> r4 = this.f44265a.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        String r5 = r4.next();
        if (u(r5) == false) goto L4;
        r3.remove(r5);
        goto L4
    L8:
        return r3;
    }
}
