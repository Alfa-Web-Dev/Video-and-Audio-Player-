package com.bykv.vk.openvk.preload.geckox.e;

import com.bykv.vk.openvk.preload.geckox.e.a.c;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.utils.g;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile File f25765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Long f25766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile com.bykv.vk.openvk.preload.geckox.e.a.a f25767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AtomicBoolean f25768f;

    a(String r3, String r4) {
        this.f25768f = new AtomicBoolean(false);
        this.f25763a = r3;
        this.f25764b = r4;
    }

    private synchronized com.bykv.vk.openvk.preload.geckox.e.a.a d(String r4) throws Exception {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f25767e == null) goto L10;
        com.bykv.vk.openvk.preload.geckox.e.a.a r5 = this.f25767e;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r5;
    L10:
        File r3 = e(r4);     // Catch: Throwable -> L8
        if (r3 == null) goto L28;
        File r6 = new File(r3, "res.macv");     // Catch: Throwable -> L8
        File r7 = new File(r3, "res");     // Catch: Throwable -> L8
        if (r7.exists() == false) goto L18;
        if (r7.isDirectory() == false) goto L18;
        this.f25767e = new c(r3);     // Catch: Throwable -> L8
    L22:
        com.bykv.vk.openvk.preload.geckox.e.a.a r8 = this.f25767e;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r8;
    L18:
        if (r6.exists() == false) goto L26;
        if (r6.isFile() == false) goto L26;
        this.f25767e = new com.bykv.vk.openvk.preload.geckox.e.a.b(r3);     // Catch: Throwable -> L8
    L26:
        throw new RuntimeException("can not find res, dir:" + r3.getAbsolutePath());     // Catch: Throwable -> L8
    L28:
        throw new FileNotFoundException("channel no exist，channel:".concat(String.valueOf(r4)));     // Catch: Throwable -> L8
    }

    private synchronized File e(String r8) throws Exception {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f25765c == null) goto L11;
        File r9 = this.f25765c;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r9;
    L11:
        if (this.f25766d != null) goto L14;
    L17:
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L8
        r3.append(this.f25763a);     // Catch: Throwable -> L8
        String r4 = File.separator;     // Catch: Throwable -> L8
        r3.append(r4);     // Catch: Throwable -> L8
        r3.append(r8);     // Catch: Throwable -> L8
        r3.append(r4);     // Catch: Throwable -> L8
        r3.append("select.lock");     // Catch: Throwable -> L8
        com.bykv.vk.openvk.preload.geckox.f.b r5 = com.bykv.vk.openvk.preload.geckox.f.b.a(r3.toString());     // Catch: Throwable -> L8
    L21:
        th = move-exception;
        r5.a();     // Catch: Throwable -> L8
        throw th;     // Catch: Throwable -> L8
    L19:
        if (this.f25766d != null) goto L24;
        this.f25766d = g.a(new File(this.f25763a, r8));     // Catch: Throwable -> L21
    L24:
        if (this.f25766d != null) goto L29;
        this.f25766d = -1L;     // Catch: Throwable -> L21
        r5.a();     // Catch: Throwable -> L8
        monitor-exit(this);
        return null;
    L29:
        File r6 = new File(this.f25763a, r4 + r8 + r4 + this.f25766d + r4 + "using.lock");     // Catch: Throwable -> L21
        this.f25765c = r6.getParentFile();     // Catch: Throwable -> L21
        com.bykv.vk.openvk.preload.geckox.f.c.a(r6.getAbsolutePath());     // Catch: Throwable -> L21
        File r10 = this.f25765c;     // Catch: Throwable -> L21
        r5.a();     // Catch: Throwable -> L8
        monitor-exit(this);
        return r10;
    L14:
        if (this.f25766d.longValue() != (-1)) goto L17;
        monitor-exit(this);
        return null;
    }

    final InputStream a(String r3) throws Exception {
        return d(this.f25764b).a(a(this.f25764b, r3));
    }

    final boolean b(String r3) throws Exception {
        return d(this.f25764b).b(a(this.f25764b, r3));
    }

    public final int c(String r3) {
        File r4 = new File(e(r3), "res");     // Catch: Exception -> L10
        if (r4.exists() == true) goto L5;
        return 0;
    L5:
        if (r4.isDirectory() == false) goto L17;
        int r5 = r4.listFiles().length;     // Catch: Exception -> L10
        if (r5 > 0) goto L9;
        return 0;
    L9:
        return r5 - 1;
    L17:
        return 0;
    L10:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    private static String a(String r3, String r4) {
        return r4.substring(r3.length() + 1);
    }

    final String b() {
        return this.f25764b;
    }

    final Long a() {
        return this.f25766d;
    }

    final void c() throws Exception {
        if (this.f25768f.getAndSet(true) == false) goto L5;
        return;
    L5:
        StringBuilder r3 = new StringBuilder();
        r3.append(this.f25763a);
        String r4 = File.separator;
        r3.append(r4);
        r3.append(this.f25764b);
        r3.append(r4);
        r3.append("select.lock");
        com.bykv.vk.openvk.preload.geckox.f.b r5 = com.bykv.vk.openvk.preload.geckox.f.b.a(r3.toString());
        GeckoLogger.d("gecko-file-lock", new Object[]{"channel version loader clean"});
    L13:
        th = move-exception;
        r5.a();
        throw th;
    L7:
        if (this.f25765c != null) goto L10;
        r5.a();
        return;
    L10:
        com.bykv.vk.openvk.preload.geckox.f.c.b(this.f25765c.getAbsolutePath() + r4 + "using.lock");     // Catch: Throwable -> L13
        r5.a();
        com.bykv.vk.openvk.preload.geckox.a.c.a(this.f25763a + r4 + this.f25764b);
    }
}
