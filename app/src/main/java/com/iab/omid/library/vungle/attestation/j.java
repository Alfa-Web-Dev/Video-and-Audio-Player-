package com.iab.omid.library.vungle.attestation;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: classes5.dex */
public class j implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile j f46041d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Boolean f46042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Boolean f46043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f46044c;

    private j(Context r3) {
        this.f46044c = r3;
        c();
    }

    public static j a(Context r3) {
        if (f46041d != null) goto L16;
        monitor-enter(j.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f46041d != null) goto L11;
        f46041d = new j(r3);     // Catch: Throwable -> L9
    L11:
        monitor-exit(j.class);     // Catch: Throwable -> L9
    L16:
        return f46041d;
    }

    public boolean b() {
        if (this.f46043b != null) goto L5;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L8:
        if (this.f46043b == null) goto L15;
        boolean r3 = this.f46043b.booleanValue();     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);     // Catch: Throwable -> L12
        return r3;
    L15:
        if (c() == true) goto L37;
        this.f46043b = Boolean.FALSE;     // Catch: Throwable -> L12
    L17:
        monitor-exit(this);     // Catch: Throwable -> L12
        return false;
    L37:
        PackageManager r4 = this.f46044c.getPackageManager();     // Catch: Throwable -> L12 Exception -> L22 SecurityException -> L24
        if (r4 != null) goto L26;
        com.iab.omid.library.vungle.utils.d.b("PackageManager is null when checking attestation capability");     // Catch: Throwable -> L12 Exception -> L22 SecurityException -> L24
        this.f46043b = Boolean.FALSE;     // Catch: Throwable -> L12 Exception -> L22 SecurityException -> L24
        goto L17
    L26:
        r3 = r4.hasSystemFeature("com.amazon.privacypass");     // Catch: Throwable -> L12 Exception -> L22 SecurityException -> L24
        this.f46043b = Boolean.valueOf(r3);     // Catch: Throwable -> L12 Exception -> L22 SecurityException -> L24
    L24:
        e = move-exception;
        com.iab.omid.library.vungle.utils.d.a("Security exception when checking attestation capability", e);     // Catch: Throwable -> L12
        this.f46043b = Boolean.FALSE;     // Catch: Throwable -> L12
        return false;
    L22:
        e = move-exception;
        com.iab.omid.library.vungle.utils.d.a("Unexpected error when checking attestation capability", e);     // Catch: Throwable -> L12
        this.f46043b = Boolean.FALSE;     // Catch: Throwable -> L12
        return false;
    L5:
        return this.f46043b.booleanValue();
    }

    public boolean c() {
        if (this.f46042a != null) goto L5;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L8:
        if (this.f46042a == null) goto L15;
        boolean r3 = this.f46042a.booleanValue();     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);     // Catch: Throwable -> L12
        return r3;
    L15:
        if (this.f46044c != null) goto L17;
    L25:
        r3 = false;
    L26:
        this.f46042a = Boolean.valueOf(r3);     // Catch: Throwable -> L12
        goto L10
    L17:
        if (Build.MANUFACTURER.equalsIgnoreCase("Amazon") == false) goto L25;
        if (Build.MODEL.toLowerCase().startsWith("aft") == false) goto L25;
        int r4 = Build.VERSION.SDK_INT;     // Catch: Throwable -> L12
        if (r4 < 25) goto L25;
        if (r4 > 30) goto L25;
        r3 = true;
        goto L26
    L5:
        return this.f46042a.booleanValue();
    }

    @Override // com.iab.omid.library.vungle.attestation.k
    public boolean a() {
        return c();
    }
}
