package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.internal.ServerProtocol;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.ProductData;
import com.google.android.datatransport.TransportFactory;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;

/* JADX INFO: loaded from: classes4.dex */
public class MessagingAnalytics {
    static void A(String r4, Bundle r5) {
        FirebaseApp.l();     // Catch: IllegalStateException -> L46
        if (r5 != null) goto L6;
        r5 = new Bundle();
    L6:
        Bundle r3 = new Bundle();
        String r6 = d(r5);
        if (r6 == null) goto L9;
        r3.putString("_nmid", r6);
    L9:
        String r7 = e(r5);
        if (r7 == null) goto L12;
        r3.putString("_nmn", r7);
    L12:
        String r8 = i(r5);
        if (TextUtils.isEmpty(r8) == true) goto L15;
        r3.putString("label", r8);
    L15:
        String r9 = g(r5);
        if (TextUtils.isEmpty(r9) == true) goto L18;
        r3.putString("message_channel", r9);
    L18:
        String r10 = r(r5);
        if (r10 == null) goto L21;
        r3.putString("_nt", r10);
    L21:
        String r11 = l(r5);
        if (r11 != null) goto L52;
    L27:
        String r12 = t(r5);
        if (r12 != null) goto L48;
    L33:
        String r13 = n(r5);
        if ("_nr".equals(r4) == false) goto L36;
    L37:
        r3.putString("_nmc", r13);
    L39:
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L41;
        Log.d("FirebaseMessaging", "Logging to scion event=" + r4 + " scionPayload=" + r3);
    L41:
        AnalyticsConnector r14 = (AnalyticsConnector) FirebaseApp.l().j(AnalyticsConnector.class);
        if (r14 == null) goto L44;
        r14.a(AppMeasurement.FCM_ORIGIN, r4, r3);
        return;
    L44:
        Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
        return;
    L36:
        if ("_nf".equals(r4) == false) goto L39;
    L48:
        r3.putInt("_ndt", Integer.parseInt(r12));     // Catch: NumberFormatException -> L31
    L31:
        e = move-exception;
        Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e);
        goto L33
    L52:
        r3.putInt("_nmt", Integer.parseInt(r11));     // Catch: NumberFormatException -> L25
    L25:
        e = move-exception;
        Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e);
    L46:
        Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
    }

    private static void B(Bundle r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if ("1".equals(r5.getString("google.c.a.tc")) == false) goto L15;
        AnalyticsConnector r3 = (AnalyticsConnector) FirebaseApp.l().j(AnalyticsConnector.class);
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L9;
        Log.d("FirebaseMessaging", "Received event with track-conversion=true. Setting user property and reengagement event");
    L9:
        if (r3 == null) goto L12;
        String r6 = r5.getString("google.c.a.c_id");
        r3.b(AppMeasurement.FCM_ORIGIN, "_ln", r6);
        Bundle r4 = new Bundle();
        r4.putString("source", "Firebase");
        r4.putString("medium", "notification");
        r4.putString(MBInterstitialActivity.INTENT_CAMAPIGN, r6);
        r3.a(AppMeasurement.FCM_ORIGIN, "_cmp", r4);
        return;
    L12:
        Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
        return;
    L15:
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L18;
        Log.d("FirebaseMessaging", "Received event with track-conversion=false. Do not set user property");
        return;
    }

    public static boolean C(Intent r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (u(r3) == false) goto L7;
        return false;
    L7:
        return a();
    }

    public static boolean D(Intent r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (u(r3) == false) goto L7;
        return false;
    L7:
        return E(r3.getExtras());
    }

    public static boolean E(Bundle r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        return "1".equals(r3.getString("google.c.a.e"));
    }

    static boolean a() {
        FirebaseApp.l();     // Catch: IllegalStateException -> L19
        Context r3 = FirebaseApp.l().k();
        SharedPreferences r4 = r3.getSharedPreferences("com.google.firebase.messaging", 0);
        if (r4.contains("export_to_big_query") == true) goto L7;
        PackageManager r5 = r3.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L21
        if (r5 == null) goto L18;
        ApplicationInfo r6 = r5.getApplicationInfo(r3.getPackageName(), 128);     // Catch: PackageManager.NameNotFoundException -> L21
        if (r6 == null) goto L18;
        Bundle r7 = r6.metaData;     // Catch: PackageManager.NameNotFoundException -> L21
        if (r7 == null) goto L18;
        if (r7.containsKey("delivery_metrics_exported_to_big_query_enabled") == false) goto L18;
        return r6.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
    L18:
        return false;
    L7:
        return r4.getBoolean("export_to_big_query", false);
    L19:
        Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
        return false;
    }

    static MessagingClientEvent b(MessagingClientEvent.Event r4, Intent r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        Bundle r6 = r5.getExtras();
        if (r6 != null) goto L8;
        r6 = Bundle.EMPTY;
    L8:
        MessagingClientEvent.Builder r7 = MessagingClientEvent.p().n(s(r6)).e(r4).f(f(r6)).i(o()).l(MessagingClientEvent.SDKPlatform.f44414c).h(m(r6)).j(k(r6));
        String r3 = h(r6);
        if (r3 == null) goto L11;
        r7.g(r3);
    L11:
        String r8 = r(r6);
        if (r8 == null) goto L14;
        r7.m(r8);
    L14:
        String r9 = c(r6);
        if (r9 == null) goto L17;
        r7.c(r9);
    L17:
        String r10 = i(r6);
        if (r10 == null) goto L20;
        r7.b(r10);
    L20:
        String r11 = e(r6);
        if (r11 == null) goto L23;
        r7.d(r11);
    L23:
        long r12 = q(r6);
        if (r12 <= 0) goto L27;
        r7.k(r12);
    L27:
        return r7.a();
    }

    static String c(Bundle r3) {
        return r3.getString("collapse_key");
    }

    static String d(Bundle r3) {
        return r3.getString("google.c.a.c_id");
    }

    static String e(Bundle r3) {
        return r3.getString("google.c.a.c_l");
    }

    static String f(Bundle r3) {
        String r4 = r3.getString("google.to");
        if (TextUtils.isEmpty(r4) == true) goto L10;
        return r4;
    L10:
        return (String) Tasks.await(FirebaseInstallations.q(FirebaseApp.l()).getId());
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    }

    static String g(Bundle r3) {
        return r3.getString("google.c.a.m_c");
    }

    static String h(Bundle r3) {
        String r4 = r3.getString("google.message_id");
        if (r4 == null) goto L5;
        return r4;
    L5:
        return r3.getString("message_id");
    }

    static String i(Bundle r3) {
        return r3.getString("google.c.a.m_l");
    }

    private static int j(String r3) {
        if ("high".equals(r3) == false) goto L7;
        return 1;
    L7:
        if ("normal".equals(r3) == false) goto L10;
        return 2;
    L10:
        return 0;
    }

    static int k(Bundle r3) {
        int r4 = p(r3);
        if (r4 != 2) goto L7;
        return 5;
    L7:
        if (r4 != 1) goto L10;
        return 10;
    L10:
        return 0;
    }

    static String l(Bundle r3) {
        return r3.getString("google.c.a.ts");
    }

    static MessagingClientEvent.MessageType m(Bundle r3) {
        if (r3 == null) goto L8;
        if (NotificationParams.t(r3) == false) goto L8;
        return MessagingClientEvent.MessageType.f44410e;
    L8:
        return MessagingClientEvent.MessageType.f44408c;
    }

    static String n(Bundle r3) {
        if (r3 != null) goto L4;
        return "data";
    L4:
        if (NotificationParams.t(r3) == false) goto L9;
        return ServerProtocol.DIALOG_PARAM_DISPLAY;
    L9:
        return "data";
    }

    static String o() {
        return FirebaseApp.l().k().getPackageName();
    }

    static int p(Bundle r3) {
        String r4 = r3.getString("google.delivered_priority");
        if (r4 != null) goto L10;
        if ("1".equals(r3.getString("google.priority_reduced")) == false) goto L8;
        return 2;
    L8:
        r4 = r3.getString("google.priority");
    L10:
        return j(r4);
    }

    static long q(Bundle r6) {
        if (r6.containsKey("google.c.sender.id") == true) goto L31;
    L8:
        FirebaseApp r7 = FirebaseApp.l();
        String r3 = r7.n().e();
        if (r3 != null) goto L37;
    L14:
        String r8 = r7.n().c();
        if (r8.startsWith("1:") == false) goto L35;
        String[] r9 = r8.split(":");
        if (r9.length >= 2) goto L23;
        return 0;
    L23:
        String r10 = r9[1];
        if (r10.isEmpty() == false) goto L33;
        return 0;
    L33:
        return Long.parseLong(r10);
    L28:
        e = move-exception;
        Log.w("FirebaseMessaging", "error parsing app ID", e);
    L30:
        return 0;
    L35:
        return Long.parseLong(r8);
    L18:
        e = move-exception;
        Log.w("FirebaseMessaging", "error parsing app ID", e);
        goto L30
    L37:
        return Long.parseLong(r3);
    L12:
        e = move-exception;
        Log.w("FirebaseMessaging", "error parsing sender ID", e);
        goto L14
    L31:
        return Long.parseLong(r6.getString("google.c.sender.id"));
    L6:
        e = move-exception;
        Log.w("FirebaseMessaging", "error parsing project number", e);
        goto L8
    }

    static String r(Bundle r3) {
        String r4 = r3.getString(TypedValues.TransitionType.S_FROM);
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.startsWith("/topics/") == false) goto L9;
        return r4;
    L9:
        return null;
    }

    static int s(Bundle r3) {
        Object r4 = r3.get("google.ttl");
        if ((r4 instanceof Integer) == false) goto L7;
        return ((Integer) r4).intValue();
    L7:
        if ((r4 instanceof String) == false) goto L15;
        return Integer.parseInt((String) r4);
    L10:
        Log.w("FirebaseMessaging", "Invalid TTL: " + r4);
        return 0;
    L15:
        return 0;
    }

    static String t(Bundle r3) {
        if (r3.containsKey("google.c.a.udt") == true) goto L5;
        return null;
    L5:
        return r3.getString("google.c.a.udt");
    }

    private static boolean u(Intent r3) {
        return "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(r3.getAction());
    }

    public static void v(Intent r3) {
        A("_nd", r3.getExtras());
    }

    public static void w(Intent r3) {
        A("_nf", r3.getExtras());
    }

    public static void x(Bundle r3) {
        B(r3);
        A("_no", r3);
    }

    public static void y(Intent r3) {
        if (D(r3) == false) goto L6;
        A("_nr", r3.getExtras());
    L6:
        if (C(r3) == false) goto L9;
        z(MessagingClientEvent.Event.f44403c, r3, FirebaseMessaging.s());
        return;
    }

    private static void z(MessagingClientEvent.Event r5, Intent r6, TransportFactory r7) {
        if (r7 != null) goto L6;
        Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
        return;
    L6:
        MessagingClientEvent r8 = b(r5, r6);
        if (r8 != null) goto L14;
        return;
    L14:
        ProductData r9 = ProductData.b(Integer.valueOf(r6.getIntExtra("google.product_id", 111881503)));     // Catch: RuntimeException -> L11
        r7.a("FCM_CLIENT_EVENT_LOGGING", MessagingClientEventExtension.class, Encoding.b("proto"), new w()).b(Event.h(MessagingClientEventExtension.b().b(r8).a(), r9));     // Catch: RuntimeException -> L11
        return;
    L11:
        e = move-exception;
        Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e);
    }
}
