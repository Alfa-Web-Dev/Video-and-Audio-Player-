package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.input.InputManager;
import android.os.Build;
import android.text.TextUtils;
import android.view.InputDevice;
import android.view.MotionEvent;
import androidx.media3.muxer.WebmConstants;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f58764a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f58765b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f58766c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f58767d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f58768e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f58769f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile boolean f58770g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f58771h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static InputManager f58772i;

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f58773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f58774b;

        a(Context r3, int r4) {
            this.f58773a = r3;
            this.f58774b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            InputManager r3 = y.a(this.f58773a);
            if (r3 == null) goto L20;
            InputDevice r4 = r3.getInputDevice(this.f58774b);
            y.a();
            if (r4 != null) goto L11;
            y.b();
            y.c();
            String r5 = "nihc";
        L8:
            y.a(r5);
            return;
        L11:
            if (r4.isVirtual() == false) goto L14;
            y.d();
            y.e();
            r5 = "vihc";
            goto L8
        L14:
            if (Build.VERSION.SDK_INT >= 29) goto L16;
            return;
        L16:
            if (b0.a(r4) == false) goto L19;
            y.f();
            y.g();
            r5 = "eihc";
            goto L8
        L19:
            return;
        }
    }

    static {
    }

    static /* synthetic */ InputManager a(Context r3) {
        return b(r3);
    }

    static /* synthetic */ int b() {
        int r3 = f58766c;
        f58766c = r3 + 1;
        return r3;
    }

    static /* synthetic */ int c() {
        int r3 = f58769f;
        f58769f = r3 + 1;
        return r3;
    }

    static /* synthetic */ int d() {
        int r3 = f58764a;
        f58764a = r3 + 1;
        return r3;
    }

    static /* synthetic */ int e() {
        int r3 = f58767d;
        f58767d = r3 + 1;
        return r3;
    }

    static /* synthetic */ int f() {
        int r3 = f58765b;
        f58765b = r3 + 1;
        return r3;
    }

    static /* synthetic */ int g() {
        int r3 = f58768e;
        f58768e = r3 + 1;
        return r3;
    }

    private static void h() {
        if (f58771h == true) goto L13;
        SharedPreferences r3 = aw.a(z.a());     // Catch: Throwable -> L9
        if (r3 == null) goto L12;
        f58769f = r3.getInt("nihc", 0);     // Catch: Throwable -> L9
        f58768e = r3.getInt("eihc", 0);     // Catch: Throwable -> L9
        f58767d = r3.getInt("vihc", 0);     // Catch: Throwable -> L9
        f58771h = true;     // Catch: Throwable -> L9
        return;
    L12:
        return;
    L14:
        return;
    }

    static /* synthetic */ void a() {
        h();
    }

    public static int b(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return -1;
    L5:
        h();
        r3.getClass();
        switch(r3.hashCode()) {
            case 100415: goto L29;
            case 109064: goto L25;
            case 116752: goto L21;
            case 3113119: goto L17;
            case 3381238: goto L13;
            case 3619566: goto L9;
            default: goto L7;
        };
    L7:
        byte r4 = -1;
    L32:
        switch(r4) {
            case 0: goto L45;
            case 1: goto L43;
            case 2: goto L41;
            case 3: goto L39;
            case 4: goto L37;
            case 5: goto L35;
            default: goto L33;
        };
    L33:
        return -1;
    L35:
        return f58767d;
    L37:
        return f58769f;
    L39:
        return f58768e;
    L41:
        return f58764a;
    L43:
        return f58766c;
    L45:
        return f58765b;
    L9:
        if (r3.equals("vihc") == false) goto L46;
        r4 = 5;
        goto L32
    L46:
        r4 = -1;
        goto L32
    L13:
        if (r3.equals("nihc") == false) goto L47;
        r4 = 4;
        goto L32
    L47:
        r4 = -1;
        goto L32
    L17:
        if (r3.equals("eihc") == false) goto L48;
        r4 = 3;
        goto L32
    L48:
        r4 = -1;
        goto L32
    L21:
        if (r3.equals("vic") == false) goto L49;
        r4 = 2;
        goto L32
    L49:
        r4 = -1;
        goto L32
    L25:
        if (r3.equals("nic") == false) goto L50;
        r4 = 1;
        goto L32
    L50:
        r4 = -1;
        goto L32
    L29:
        if (r3.equals("eic") == false) goto L51;
        r4 = 0;
        goto L32
    L51:
        r4 = -1;
        goto L32
    }

    private static void c(String r3) {
        SharedPreferences r4 = aw.a(z.a());     // Catch: Throwable -> L6
        if (r4 == null) goto L9;
        int r5 = r4.getInt(r3, 0);     // Catch: Throwable -> L6
        r4.edit().putInt(r3, r5 + 1).apply();     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    public static void a(MotionEvent r3, Context r4) {
        if (r3 == null) goto L26;
        if (r4 == null) goto L27;
        boolean r5 = a(r4, r3);
        if (f58770g == true) goto L24;
    L21:
        ar.b(new a(r4, r3.getDeviceId()));
        return;
    L24:
        if (r3.getToolType(0) != 0) goto L10;
    L14:
        String r6 = Arrays.toString(new Exception().getStackTrace());     // Catch: Throwable -> L23
        if (r6.contains("android.view.InputEventReceiver") == true) goto L21;
        if (r6.contains("android.view.ViewRootImpl$WindowInputEventReceiver") == true) goto L21;
        if (r6.contains("android.view.ViewRootImpl$InputStage") == true) goto L21;
        com.pgl.ssdk.ces.a.meta(WebmConstants.MkvEbmlElement.PREV_SIZE, null, r6);     // Catch: Throwable -> L23
        goto L21
    L10:
        if (r3.getSource() == 0) goto L14;
        if (r3.getSource() == 2) goto L14;
        if (r5 == true) goto L21;
    L27:
        return;
    }

    private static InputManager b(Context r3) {
        if (f58772i != null) goto L6;
        f58772i = (InputManager) r3.getSystemService("input");
    L6:
        return f58772i;
    }

    static /* synthetic */ void a(String r3) {
        c(r3);
    }

    public static boolean a(Context r3, MotionEvent r4) {
        Object r5 = com.pgl.ssdk.ces.a.meta(WebmConstants.MkvEbmlElement.TRACK_ENTRY, r3, r4);     // Catch: Throwable -> L10
        if ((r5 instanceof Boolean) == false) goto L8;
        return ((Boolean) r5).booleanValue();
    L8:
        return true;
    L13:
        return true;
    }
}
