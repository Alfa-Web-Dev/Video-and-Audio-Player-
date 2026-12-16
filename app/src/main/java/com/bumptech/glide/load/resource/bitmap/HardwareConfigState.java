package com.bumptech.glide.load.resource.bitmap;

import ads_mobile_sdk.rh4;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.util.Util;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class HardwareConfigState {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f25180e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f25181f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final File f25182g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile HardwareConfigState f25183h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f25185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f25187d;

    static {
        int r3 = Build.VERSION.SDK_INT;
        boolean r4 = false;
        if (r3 >= 29) goto L5;
        boolean r5 = true;
    L6:
        f25180e = r5;
        if (r3 < 28) goto L9;
        r4 = true;
    L9:
        f25181f = r4;
        f25182g = new File("/proc/self/fd");
        return;
    L5:
        r5 = false;
        goto L6
    }

    HardwareConfigState() {
        this.f25186c = true;
        this.f25187d = new AtomicBoolean(false);
        this.f25184a = 20000;
    }

    private boolean a() {
        if (f25180e == true) goto L5;
        return false;
    L5:
        if (this.f25187d.get() == true) goto L10;
        return true;
    L10:
        return false;
    }

    public static HardwareConfigState b() {
        if (f25183h != null) goto L16;
        monitor-enter(HardwareConfigState.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f25183h != null) goto L11;
        f25183h = new HardwareConfigState();     // Catch: Throwable -> L9
    L11:
        monitor-exit(HardwareConfigState.class);     // Catch: Throwable -> L9
    L16:
        return f25183h;
    }

    private int c() {
        if (e() == false) goto L7;
        return 500;
    L7:
        return this.f25184a;
    }

    private synchronized boolean d() {
        monitor-enter(this);
        boolean r3 = true;
        int r4 = this.f25185b + 1;     // Catch: Throwable -> L14
        this.f25185b = r4;     // Catch: Throwable -> L14
        if (r4 < 50) goto L16;
        this.f25185b = 0;     // Catch: Throwable -> L14
        int r5 = f25182g.list().length;     // Catch: Throwable -> L14
        long r6 = c();     // Catch: Throwable -> L14
        if (r5 < r6) goto L9;
        r3 = false;
    L9:
        this.f25186c = r3;     // Catch: Throwable -> L14
        if (r3 == true) goto L16;
        if (Log.isLoggable("Downsampler", 5) == false) goto L16;
        Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + r5 + ", limit " + r6);     // Catch: Throwable -> L14
    L16:
        boolean r7 = this.f25186c;     // Catch: Throwable -> L14
        monitor-exit(this);
        return r7;
    L14:
        th = move-exception;
        throw th;
    }

    private static boolean e() {
        if (Build.VERSION.SDK_INT == 28) goto L5;
        return false;
    L5:
        Iterator r3 = Arrays.asList(new String[]{"GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013"}).iterator();
    L7:
        if (r3.hasNext() == false) goto L12;
        String r4 = (String) r3.next();
        if (Build.MODEL.startsWith(r4) == false) goto L7;
        return true;
    L12:
        return false;
    }

    public boolean f(int r4, int r5, boolean r6, boolean r7) {
        if (r6 == true) goto L9;
        if (Log.isLoggable("HardwareConfig", 2) == false) goto L7;
        Log.v("HardwareConfig", "Hardware config disallowed by caller");
    L7:
        return false;
    L9:
        if (f25181f == true) goto L15;
        if (Log.isLoggable("HardwareConfig", 2) == false) goto L13;
        Log.v("HardwareConfig", "Hardware config disallowed by sdk");
    L13:
        return false;
    L15:
        if (a() == true) goto L17;
        if (r7 == true) goto L22;
        if (r4 < 0) goto L37;
        if (r5 < 0) goto L37;
        if (d() == false) goto L31;
        return true;
    L31:
        if (Log.isLoggable("HardwareConfig", 2) == false) goto L33;
        Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
    L33:
        return false;
    L37:
        if (Log.isLoggable("HardwareConfig", 2) == false) goto L39;
        Log.v("HardwareConfig", "Hardware config disallowed because of invalid dimensions");
    L39:
        return false;
    L22:
        if (Log.isLoggable("HardwareConfig", 2) == false) goto L24;
        Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
    L24:
        return false;
    L17:
        if (Log.isLoggable("HardwareConfig", 2) == false) goto L19;
        Log.v("HardwareConfig", "Hardware config disallowed by app state");
    L19:
        return false;
    }

    boolean g(int r3, int r4, BitmapFactory.Options r5, boolean r6, boolean r7) {
        boolean r8 = f(r3, r4, r6, r7);
        if (r8 == false) goto L5;
        r5.inPreferredConfig = rh4.a();
        r5.inMutable = false;
    L5:
        return r8;
    }

    public void h() {
        Util.b();
        this.f25187d.set(true);
    }
}
