package com.bykv.vk.openvk.preload.geckox.e;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.File;
import java.io.InputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f25770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicBoolean f25771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25772c;

    public b(Context r3, String r4, File r5) {
        this.f25770a = new HashMap();
        this.f25771b = new AtomicBoolean(false);
        if (TextUtils.isEmpty(r4) == true) goto L10;
        if (r5 != null) goto L7;
        this.f25772c = new File(r3.getFilesDir(), "gecko_offline_res_x" + File.separator + r4).getAbsolutePath();
        return;
    L7:
        this.f25772c = new File(r5, r4).getAbsolutePath();
        return;
    L10:
        throw new RuntimeException("access key empty");
    }

    private a d(String r4) {
        int r3 = r4.indexOf("/");
        if (r3 != (-1)) goto L5;
        new RuntimeException("channel：".concat(r4));
    L5:
        String r5 = r4.substring(0, r3);
        Map<String, a> r6 = this.f25770a;
        monitor-enter(r6);
        a r7 = this.f25770a.get(r5);     // Catch: Throwable -> L10
        if (r7 != null) goto L12;
        r7 = new a(this.f25772c, r5);     // Catch: Throwable -> L10
        this.f25770a.put(r5, r7);     // Catch: Throwable -> L10
    L12:
        monitor-exit(r6);     // Catch: Throwable -> L10
        return r7;
    L10:
        th = move-exception;
        throw th;
    }

    public final String a() {
        return this.f25772c;
    }

    public final int b(String r3) throws Exception {
        if (this.f25771b.get() == true) goto L11;
        if (TextUtils.isEmpty(r3) == true) goto L9;
        return d(r3.trim()).c(r3);
    L9:
        throw new RuntimeException("relativePath empty");
    L11:
        throw new RuntimeException("released");
    }

    public final boolean c(String r3) throws Exception {
        if (this.f25771b.get() == true) goto L11;
        if (TextUtils.isEmpty(r3) == true) goto L9;
        return d(r3.trim()).b(r3);
    L9:
        throw new RuntimeException("relativePath empty");
    L11:
        throw new RuntimeException("released");
    }

    public final InputStream a(String r3) throws Exception {
        if (this.f25771b.get() == true) goto L11;
        if (TextUtils.isEmpty(r3) == true) goto L9;
        return d(r3.trim()).a(r3);
    L9:
        throw new RuntimeException("relativePath empty");
    L11:
        throw new RuntimeException("released");
    }

    public final Map<String, Long> b() {
        HashMap r3 = new HashMap();
        Map<String, a> r4 = this.f25770a;
        monitor-enter(r4);
        Collection<a> r5 = this.f25770a.values();     // Catch: Throwable -> L8
        if (r5 != null) goto L10;
        monitor-exit(r4);     // Catch: Throwable -> L8
        return r3;
    L10:
        Iterator<a> r6 = r5.iterator();     // Catch: Throwable -> L8
    L12:
        if (r6.hasNext() == false) goto L14;
        a r7 = r6.next();     // Catch: Throwable -> L8
        r3.put(r7.b(), r7.a());     // Catch: Throwable -> L8
        goto L12
    L14:
        monitor-exit(r4);     // Catch: Throwable -> L8
        return r3;
    L8:
        th = move-exception;
        throw th;
    }

    public final void c() throws Exception {
        if (this.f25771b.getAndSet(true) == false) goto L5;
        return;
    L5:
        GeckoLogger.d("Loader", new Object[]{"release version res loader"});
        Map<String, a> r3 = this.f25770a;
        monitor-enter(r3);
        Iterator<a> r4 = this.f25770a.values().iterator();     // Catch: Throwable -> L11
    L9:
        if (r4.hasNext() == false) goto L13;
        r4.next().c();     // Catch: Throwable -> L11
        goto L9
    L13:
        this.f25770a.clear();     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
