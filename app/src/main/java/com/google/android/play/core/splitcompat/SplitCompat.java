package com.google.android.play.core.splitcompat;

import ads_mobile_sdk.dh4;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.play.core.splitinstall.internal.zzah;
import com.google.android.play.core.splitinstall.internal.zzak;
import com.google.android.play.core.splitinstall.internal.zzam;
import com.google.android.play.core.splitinstall.internal.zzan;
import com.google.android.play.core.splitinstall.internal.zzao;
import com.google.android.play.core.splitinstall.internal.zzbh;
import com.google.android.play.core.splitinstall.zzbe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes4.dex */
public class SplitCompat {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicReference f34648e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f34649f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zze f34650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzbe f34651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f34652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zza f34653d;

    static {
        f34648e = new AtomicReference(null);
    }

    private SplitCompat(Context r3) {
        this.f34652c = new HashSet();
        zze r4 = new zze(r3);     // Catch: PackageManager.NameNotFoundException -> L6
        this.f34650a = r4;     // Catch: PackageManager.NameNotFoundException -> L6
        this.f34653d = new zza(r4);
        this.f34651b = new zzbe(r3);
        return;
    L6:
        e = move-exception;
        throw new zzbh("Failed to initialize FileStorage", e);
    }

    public static boolean a(Context r3) {
        return j(r3, false);
    }

    static /* bridge */ /* synthetic */ zze b(SplitCompat r3) {
        return r3.f34650a;
    }

    static /* bridge */ /* synthetic */ Set c(SplitCompat r3) {
        return r3.g();
    }

    static /* bridge */ /* synthetic */ void d(SplitCompat r3, Set r4) {
        r3.h(r4);
    }

    public static boolean e(Context r3) {
        return j(r3, true);
    }

    public static boolean f() {
        if (f34648e.get() == null) goto L6;
        return true;
    L6:
        return false;
    }

    private final Set g() {
        Set r3 = this.f34652c;
        monitor-enter(r3);
        HashSet r4 = new HashSet(this.f34652c);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    private final void h(Set r3) {
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        String r5 = (String) r4.next();
        zze.l(this.f34650a.g(r5));
        goto L4
    L6:
        this.f34651b.b();
    }

    private final synchronized void i(Context r9, boolean r10) {
        monitor-enter(this);
        if (r10 == false) goto L7;
        this.f34650a.k();     // Catch: Throwable -> L5
    L8:
        String r3 = r9.getPackageName();     // Catch: Throwable -> L5
        String[] r4 = r9.getPackageManager().getPackageInfo(r3, 0).splitNames;     // Catch: Throwable -> L5 PackageManager.NameNotFoundException -> L12
        if (r4 != null) goto L14;
        List r5 = new ArrayList();     // Catch: Throwable -> L5 PackageManager.NameNotFoundException -> L12
    L15:
        Set r6 = this.f34650a.j();     // Catch: Throwable -> L5
        Set r7 = this.f34651b.a();     // Catch: Throwable -> L5
        HashSet r8 = new HashSet();     // Catch: Throwable -> L5
        Iterator r11 = r6.iterator();     // Catch: Throwable -> L5
    L17:
        if (r11.hasNext() == false) goto L23;
        String r12 = ((zzt) r11.next()).b();     // Catch: Throwable -> L5
        if (r5.contains(r12) == true) goto L22;
        if (r7.contains(com.google.android.play.core.splitinstall.zzs.b(r12)) == false) goto L17;
    L22:
        r8.add(r12);     // Catch: Throwable -> L5
        r11.remove();     // Catch: Throwable -> L5
        goto L17
    L23:
        if (r10 == false) goto L26;
        h(r8);     // Catch: Throwable -> L5
    L28:
        HashSet r13 = new HashSet();     // Catch: Throwable -> L5
        Iterator r14 = r6.iterator();     // Catch: Throwable -> L5
    L30:
        if (r14.hasNext() == false) goto L34;
        String r15 = ((zzt) r14.next()).b();     // Catch: Throwable -> L5
        if (com.google.android.play.core.splitinstall.zzs.e(r15) == true) goto L30;
        r13.add(r15);     // Catch: Throwable -> L5
        goto L30
    L34:
        Iterator r16 = r5.iterator();     // Catch: Throwable -> L5
    L36:
        if (r16.hasNext() == false) goto L40;
        String r17 = (String) r16.next();     // Catch: Throwable -> L5
        if (com.google.android.play.core.splitinstall.zzs.e(r17) == true) goto L36;
        r13.add(r17);     // Catch: Throwable -> L5
        goto L36
    L40:
        HashSet r18 = new HashSet(r6.size());     // Catch: Throwable -> L5
        Iterator r19 = r6.iterator();     // Catch: Throwable -> L5
    L42:
        if (r19.hasNext() == false) goto L48;
        zzt r20 = (zzt) r19.next();     // Catch: Throwable -> L5
        String r21 = r20.b();     // Catch: Throwable -> L5
        int r22 = com.google.android.play.core.splitinstall.zzs.f34923d;     // Catch: Throwable -> L5
        if (r21.startsWith("config.") == true) goto L47;
        if (r13.contains(com.google.android.play.core.splitinstall.zzs.b(r20.b())) == false) goto L42;
    L47:
        r18.add(r20);     // Catch: Throwable -> L5
        goto L42
    L48:
        zzn r23 = new zzn(this.f34650a);     // Catch: Throwable -> L5
        zzan r24 = zzao.a();     // Catch: Throwable -> L5
        ClassLoader r25 = r9.getClassLoader();     // Catch: Throwable -> L5
        if (r10 == false) goto L51;
        r24.a(r25, r23.c());     // Catch: Throwable -> L5
    L58:
        HashSet r26 = new HashSet();     // Catch: Throwable -> L5
        Iterator r27 = r18.iterator();     // Catch: Throwable -> L5
    L60:
        if (r27.hasNext() == false) goto L81;
        zzt r28 = (zzt) r27.next();     // Catch: Throwable -> L5
        ZipFile r29 = new ZipFile(r28.a());     // Catch: Throwable -> L5 IOException -> L73
        ZipEntry r30 = r29.getEntry("classes.dex");     // Catch: Throwable -> L5 IOException -> L71
        r29.close();     // Catch: Throwable -> L5 IOException -> L71
        if (r30 == null) goto L69;
        if (r24.b(r25, this.f34650a.a(r28.b()), r28.a(), r10) == true) goto L69;
        Log.w("SplitCompat", "split was not installed ".concat(r28.a().toString()));     // Catch: Throwable -> L5
    L69:
        r26.add(r28.a());     // Catch: Throwable -> L5
    L71:
        e = e;
    L75:
        if (r29 != null) goto L110;
    L80:
        throw e;     // Catch: Throwable -> L5
    L110:
        r29.close();     // Catch: Throwable -> L5 IOException -> L78
    L78:
        e = move-exception;
        Throwable.class.getDeclaredMethod("addSuppressed", new Class[]{Throwable.class}).invoke(e, new Object[]{e});     // Catch: Throwable -> L5 Exception -> L101
    L73:
        e = e;
        r29 = null;
        goto L75
    L81:
        this.f34653d.a(r9, r26);     // Catch: Throwable -> L5
        HashSet r31 = new HashSet();     // Catch: Throwable -> L5
        Iterator r110 = r18.iterator();     // Catch: Throwable -> L5
    L83:
        if (r110.hasNext() == false) goto L88;
        zzt r32 = (zzt) r110.next();     // Catch: Throwable -> L5
        if (r26.contains(r32.a()) == true) goto L86;
        Log.d("SplitCompat", "Split '" + r32.b() + "' installation not emulated.");     // Catch: Throwable -> L5
        goto L83
    L86:
        Log.d("SplitCompat", "Split '" + r32.b() + "' installation emulated");     // Catch: Throwable -> L5
        r31.add(r32.b());     // Catch: Throwable -> L5
        goto L83
    L88:
        Set r111 = this.f34652c;     // Catch: Throwable -> L5
        monitor-enter(r111);     // Catch: Throwable -> L5
        this.f34652c.addAll(r31);     // Catch: Throwable -> L94
        monitor-exit(r111);     // Catch: Throwable -> L94
        monitor-exit(this);
        return;
    L94:
        th = move-exception;
        throw th;     // Catch: Throwable -> L5
    L51:
        Iterator r33 = r18.iterator();     // Catch: Throwable -> L5
    L53:
        if (r33.hasNext() == false) goto L58;
        Set r34 = r23.b((zzt) r33.next());     // Catch: Throwable -> L5
        if (r34 == null) goto L56;
        r24.a(r25, r34);     // Catch: Throwable -> L5
        goto L53
    L56:
        r33.remove();     // Catch: Throwable -> L5
        goto L53
    L26:
        if (r8.isEmpty() == true) goto L28;
        zzd.a().execute(new zzr(this, r8));     // Catch: Throwable -> L5
        goto L28
    L14:
        r5 = Arrays.asList(r4);     // Catch: Throwable -> L5 PackageManager.NameNotFoundException -> L12
    L12:
        e = move-exception;
        throw new IOException(String.format("Cannot load data for application '%s'", new Object[]{r3}), e);     // Catch: Throwable -> L5
    L7:
        zzd.a().execute(new zzq(this));     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        throw th;
    }

    private static boolean j(Context r11, boolean r12) {
        if (k() == false) goto L5;
        return false;
    L5:
        AtomicReference r3 = f34648e;
        SplitCompat r4 = new SplitCompat(r11);
    L7:
        if (dh4.a(r3, null, r4) == true) goto L8;
        if (r3.get() == null) goto L7;
        boolean r5 = false;
    L12:
        SplitCompat r6 = (SplitCompat) f34648e.get();
        if (r5 == false) goto L15;
        final Context r7 = r11;
        com.google.android.play.core.splitinstall.zzo.f34918a.a(new zzak(r7, zzd.a(), new zzam(r11, r6.f34650a, new zzah()), r6.f34650a, new zzs()));
        com.google.android.play.core.splitinstall.zzr.b(new zzp(r6));
        zzd.a().execute(new zzo(r7));
    L21:
        r6.i(r7, r12);     // Catch: Exception -> L18
        return true;
    L18:
        e = move-exception;
        Log.e("SplitCompat", "Error installing additional splits", e);
        return false;
    L15:
        r7 = r11;
        goto L21
    L8:
        r5 = true;
        goto L12
    }

    private static boolean k() {
        return false;
    }
}
