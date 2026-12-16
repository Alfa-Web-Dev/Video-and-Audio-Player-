package com.mbridge.msdk.foundation.same.directory;

import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.t0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile e f53822c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f53823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<a> f53824b;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public File f53825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c f53826b;

        public a(c r3, File r4) {
            this.f53826b = r3;
            this.f53825a = r4;
        }
    }

    static {
    }

    private e(b r3) {
        this.f53823a = r3;
        this.f53824b = new ArrayList();
    }

    public static File a(c r3) {
    L15:
        th = move-exception;
        q0.b("MBridgeDirManager", th.getMessage(), th);
        return null;
    L3:
        if (b() != null) goto L5;
        return null;
    L5:
        if (b().f53824b != null) goto L7;
        return null;
    L7:
        if (b().f53824b.isEmpty() == true) goto L26;
        Iterator<a> r4 = b().f53824b.iterator();     // Catch: Throwable -> L15
    L10:
        if (r4.hasNext() == false) goto L27;
        a r5 = r4.next();     // Catch: Throwable -> L15
        if (r5.f53826b.equals(r3) == false) goto L10;
        return r5.f53825a;
    L27:
        return null;
    L26:
        return null;
    }

    public static String b(c r3) {
        File r4 = a(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        return r4.getAbsolutePath();
    }

    public static synchronized e b() {
        monitor-enter(e.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (f53822c == null) goto L7;
    L11:
        e r3 = f53822c;     // Catch: Throwable -> L9
        monitor-exit(e.class);
        return r3;
    L7:
        if (com.mbridge.msdk.foundation.controller.c.n().d() == null) goto L11;
        t0.a(com.mbridge.msdk.foundation.controller.c.n().d());     // Catch: Throwable -> L9
        goto L11
    }

    public static synchronized void a(b r3) {
        monitor-enter(e.class);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (f53822c != null) goto L10;
        f53822c = new e(r3);     // Catch: Throwable -> L8
    L10:
        monitor-exit(e.class);
    }

    public boolean a() {
        return a(this.f53823a.a());
    }

    private boolean a(com.mbridge.msdk.foundation.same.directory.a r7) {
        com.mbridge.msdk.foundation.same.directory.a r3 = r7.c();
        if (r3 != null) goto L5;
        String r4 = r7.b();
    L9:
        File r5 = new File(r4);
        if (r5.exists() == true) goto L12;
        boolean r6 = r5.mkdirs();
    L13:
        if (r6 == true) goto L15;
        return false;
    L15:
        this.f53824b.add(new a(r7.d(), r5));
        List<com.mbridge.msdk.foundation.same.directory.a> r8 = r7.a();
        if (r8 == null) goto L23;
        Iterator<com.mbridge.msdk.foundation.same.directory.a> r9 = r8.iterator();
    L19:
        if (r9.hasNext() == false) goto L23;
        if (a(r9.next()) == true) goto L19;
        return false;
    L23:
        return true;
    L12:
        r6 = true;
        goto L13
    L5:
        File r10 = a(r3.d());
        if (r10 != null) goto L8;
        return false;
    L8:
        r4 = r10.getAbsolutePath() + File.separator + r7.b();
        goto L9
    }
}
