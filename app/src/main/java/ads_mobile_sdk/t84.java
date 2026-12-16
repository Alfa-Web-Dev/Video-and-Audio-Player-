package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class t84 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashMap f15206h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u84 f15208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ka f15209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p84 f15210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f15211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public pw1 f15212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f15213g;

    static {
        f15206h = new HashMap();
    }

    public t84(Context r3, u84 r4, ka r5, p84 r6, boolean r7) {
        this.f15213g = new Object();
        this.f15207a = r3;
        this.f15208b = r4;
        this.f15209c = r5;
        this.f15210d = r6;
        this.f15211e = r7;
    }

    public final pw1 a() {
        Object r3 = this.f15213g;
        monitor-enter(r3);
        pw1 r4 = this.f15212f;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public final pw1 a(ez2 r10) {
        monitor-enter(this);
        tz2 r3 = r10.f4188a;     // Catch: Throwable -> L15
        if (r3 == null) goto L48;
        String r4 = r3.y();     // Catch: Throwable -> L15
        HashMap r5 = f15206h;     // Catch: Throwable -> L15
        Class<?> r6 = (Class) r5.get(r4);     // Catch: Throwable -> L15
        if (r6 == null) goto L52;
        monitor-exit(this);
    L54:
        Object r11 = r6.getDeclaredConstructor(new Class[]{Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE}).newInstance(new Object[]{this.f15207a, "msa-r", r10.a(), null, new Bundle(), 2});     // Catch: Exception -> L36
        pw1 r7 = new pw1(r11, this.f15208b, this.f15209c, this.f15211e);
        if (r7.c() == false) goto L35;
        int r12 = r7.b();
        if (r12 != 0) goto L33;
        return r7;
    L33:
        throw new r84(4001, pk.a("ci: ", r12));
    L35:
        throw new r84(4000, "init failed");
    L36:
        e = move-exception;
        throw new r84(2004, e);
    L52:
        p84 r8 = this.f15210d;     // Catch: Throwable -> L15 GeneralSecurityException -> L43
        File r9 = r10.f4189b;     // Catch: Throwable -> L15 GeneralSecurityException -> L43
        r8.getClass();     // Catch: Throwable -> L15 GeneralSecurityException -> L43
        if (p84.a(r9) == false) goto L42;
        File r13 = r10.f4190c;     // Catch: Throwable -> L15 IllegalArgumentException -> L17 SecurityException -> L19 ClassNotFoundException -> L21
        if (r13.exists() == true) goto L23;
        r13.mkdirs();     // Catch: Throwable -> L15 IllegalArgumentException -> L17 SecurityException -> L19 ClassNotFoundException -> L21
    L23:
        r6 = new DexClassLoader(r10.f4189b.getAbsolutePath(), r13.getAbsolutePath(), null, this.f15207a.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");     // Catch: Throwable -> L15 IllegalArgumentException -> L17 SecurityException -> L19 ClassNotFoundException -> L21
        r5.put(r4, r6);     // Catch: Throwable -> L15
        monitor-exit(this);
        goto L54
    L21:
        e = e;
    L40:
        throw new r84(2008, e);     // Catch: Throwable -> L15
    L17:
        e = e;
    L19:
        e = e;
        goto L40
    L42:
        throw new r84(2026, "VM did not pass signature verification");     // Catch: Throwable -> L15 GeneralSecurityException -> L43
    L43:
        e = move-exception;
        throw new r84(2026, e);     // Catch: Throwable -> L15
    L48:
        throw new r84(4010, "mc");     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    public final void a(pw1 r7) {
        Object r3 = this.f15213g;
        monitor-enter(r3);
        pw1 r4 = this.f15212f;     // Catch: Throwable -> L8
        if (r4 != null) goto L17;
    L12:
        this.f15212f = r7;     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L17:
        r4.a();     // Catch: Throwable -> L8 r84 -> L10
    L10:
        e = move-exception;
        this.f15209c.a(e.f13582a, -1, e);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }
}
