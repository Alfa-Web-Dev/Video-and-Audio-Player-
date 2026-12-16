package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Lj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f47000a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Kj f47001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f47002c;

    static {
        f47000a = new ConcurrentHashMap();
    }

    public static void a(String r3) {
        Context r4 = Ji.f46860a;
        if (r4 == null) goto L19;
        C3353x5.f49592a.getClass();
        if (C3353x5.p() == true) goto L7;
    L15:
        ConcurrentHashMap r5 = f47000a;
        if (r5.get(r3) != null) goto L21;
        Jj r6 = new Jj();
        r5.put(r3, r6);
        F3.a(r4, r6, new IntentFilter(r3));
        return;
    L21:
        return;
    L7:
        if (Intrinsics.c("SYSTEM_CONNECTIVITY_CHANGE", r3) == false) goto L15;
        Object r7 = r4.getSystemService("connectivity");
        if ((r7 instanceof ConnectivityManager) == false) goto L11;
        ConnectivityManager r8 = (ConnectivityManager) r7;
    L12:
        if (r8 == null) goto L20;
        Kj r9 = new Kj();
        f47001b = r9;
        r8.registerDefaultNetworkCallback(r9);
        return;
    L20:
        return;
    L11:
        r8 = null;
        goto L12
    }

    public static void b() {
        Intrinsics.g("Lj", AbstractID3v1Tag.TAG);
        a("android.intent.action.ACTION_SHUTDOWN");
        a("android.intent.action.REBOOT");
        C3353x5.f49592a.getClass();
        if (C3353x5.w() == false) goto L5;
        a("android.os.action.DEVICE_IDLE_MODE_CHANGED");
    L5:
        a("android.intent.action.USER_PRESENT");
        if (C3353x5.p() == false) goto L9;
        a("SYSTEM_CONNECTIVITY_CHANGE");
        return;
    L9:
        a("android.net.conn.CONNECTIVITY_CHANGE");
    }

    public static void b(String r3) {
        Context r4 = Ji.f46860a;
        if (r4 == null) goto L21;
        C3353x5.f49592a.getClass();
        if (C3353x5.p() == true) goto L7;
    L17:
        ConcurrentHashMap r5 = f47000a;
        if (r5.get(r3) == null) goto L23;
        r4.unregisterReceiver((BroadcastReceiver) r5.get(r3));
        r5.remove(r3);
        return;
    L23:
        return;
    L7:
        if (Intrinsics.c("SYSTEM_CONNECTIVITY_CHANGE", r3) == false) goto L17;
        if (f47001b == null) goto L17;
        Object r6 = r4.getSystemService("connectivity");
        if ((r6 instanceof ConnectivityManager) == false) goto L13;
        ConnectivityManager r7 = (ConnectivityManager) r6;
    L14:
        if (r7 == null) goto L22;
        Kj r8 = f47001b;
        Intrinsics.e(r8);
        r7.unregisterNetworkCallback(r8);
        f47001b = null;
        return;
    L22:
        return;
    L13:
        r7 = null;
        goto L14
    }

    public static void a() {
        Intrinsics.g("Lj", AbstractID3v1Tag.TAG);
        b("android.intent.action.ACTION_SHUTDOWN");
        b("android.intent.action.REBOOT");
        C3353x5.f49592a.getClass();
        if (C3353x5.w() == false) goto L5;
        b("android.os.action.DEVICE_IDLE_MODE_CHANGED");
    L5:
        b("android.intent.action.USER_PRESENT");
        if (C3353x5.p() == false) goto L8;
        b("SYSTEM_CONNECTIVITY_CHANGE");
    L9:
        f47000a.clear();
        return;
    L8:
        b("android.net.conn.CONNECTIVITY_CHANGE");
        goto L9
    }

    public static void a(Context r8, Intent r9) {
        Intrinsics.g("Lj", AbstractID3v1Tag.TAG);
        if (r9.getAction() == null) goto L71;
        Intrinsics.g("Lj", AbstractID3v1Tag.TAG);     // Catch: Exception -> L63
        r9.getAction();     // Catch: Exception -> L63
        boolean r3 = false;
        PowerManager r6 = null;
        ConnectivityManager r7 = null;
        if (Intrinsics.c("android.net.conn.CONNECTIVITY_CHANGE", r9.getAction()) == false) goto L27;
        Object r10 = r8.getSystemService("connectivity");     // Catch: Exception -> L63
        if ((r10 instanceof ConnectivityManager) == false) goto L10;
        r7 = (ConnectivityManager) r10;     // Catch: Exception -> L63
    L10:
        if (r7 == null) goto L67;
        NetworkInfo r11 = r7.getActiveNetworkInfo();     // Catch: Exception -> L63
        if (r11 != null) goto L14;
    L16:
        if (r11 != null) goto L18;
    L20:
        f47002c = r3;     // Catch: Exception -> L63
        Intrinsics.g("Lj", AbstractID3v1Tag.TAG);     // Catch: Exception -> L63
        C3360xc r12 = (C3360xc) Ji.f46864e.getValue();     // Catch: Exception -> L63
        if (f47002c == false) goto L23;
        String r4 = "available";
    L24:
        r12.b(new I2(10, 4, r4));     // Catch: Exception -> L63
        return;
    L23:
        r4 = "lost";
        goto L24
    L18:
        if (r11.isConnected() != true) goto L20;
        r3 = true;
        goto L20
    L14:
        if (r11.isConnected() != f47002c) goto L16;
        return;
    L67:
        return;
    L27:
        if (StringsKt.L("android.os.action.DEVICE_IDLE_MODE_CHANGED", r9.getAction(), true) == false) goto L42;
        Object r13 = r8.getSystemService("power");     // Catch: Exception -> L63
        if ((r13 instanceof PowerManager) == false) goto L31;
        r6 = (PowerManager) r13;     // Catch: Exception -> L63
    L31:
        if (r6 == null) goto L36;
        C3353x5.f49592a.getClass();     // Catch: Exception -> L63
        if (C3353x5.w() == false) goto L36;
        r3 = r6.isDeviceIdleMode();     // Catch: Exception -> L63
    L36:
        if (r3 == f47002c) goto L69;
        C3353x5.f49592a.getClass();     // Catch: Exception -> L63
        if (C3353x5.w() == false) goto L70;
        Intrinsics.g("Lj", AbstractID3v1Tag.TAG);     // Catch: Exception -> L63
        ((C3360xc) Ji.f46864e.getValue()).b(new I2(11, 4, String.valueOf(r3)));     // Catch: Exception -> L63
        return;
    L70:
        return;
    L69:
        return;
    L42:
        if (Intrinsics.c("android.intent.action.USER_PRESENT", r9.getAction()) == false) goto L46;
        Intrinsics.g("Lj", AbstractID3v1Tag.TAG);     // Catch: Exception -> L63
        ((C3360xc) Ji.f46864e.getValue()).b(new I2(100, 6, null));     // Catch: Exception -> L63
        return;
    L46:
        if (Intrinsics.c("android.intent.action.ACTION_SHUTDOWN", r9.getAction()) == false) goto L54;
        Intrinsics.g("Lj", AbstractID3v1Tag.TAG);     // Catch: Exception -> L63
        ((C3360xc) Ji.f46864e.getValue()).b(new I2(1, 6, null));     // Catch: Exception -> L63
        Iterator r14 = f47000a.entrySet().iterator();     // Catch: Exception -> L63
    L49:
        if (r14.hasNext() == false) goto L51;
        b((String) ((Map.Entry) r14.next()).getKey());     // Catch: Exception -> L63
        goto L49
    L51:
        f47000a.clear();     // Catch: Exception -> L63
        f47001b = null;     // Catch: Exception -> L63
        return;
    L54:
        if (Intrinsics.c("android.intent.action.REBOOT", r9.getAction()) == false) goto L61;
        Intrinsics.g("Lj", AbstractID3v1Tag.TAG);     // Catch: Exception -> L63
        ((C3360xc) Ji.f46864e.getValue()).b(new I2(2, 6, null));     // Catch: Exception -> L63
        Iterator r15 = f47000a.entrySet().iterator();     // Catch: Exception -> L63
    L57:
        if (r15.hasNext() == false) goto L59;
        b((String) ((Map.Entry) r15.next()).getKey());     // Catch: Exception -> L63
        goto L57
    L59:
        f47000a.clear();     // Catch: Exception -> L63
        f47001b = null;     // Catch: Exception -> L63
        return;
    L61:
        Intrinsics.g("Lj", AbstractID3v1Tag.TAG);     // Catch: Exception -> L63
        ((C3360xc) Ji.f46864e.getValue()).b(new I2(99, 4, r9.getAction()));     // Catch: Exception -> L63
        return;
    L72:
        return;
    }
}
