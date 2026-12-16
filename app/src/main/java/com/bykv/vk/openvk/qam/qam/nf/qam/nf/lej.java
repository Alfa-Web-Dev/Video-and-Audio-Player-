package com.bykv.vk.openvk.qam.qam.nf.qam.nf;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class lej {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f25889a = null;

    static {
        f25889a = new ConcurrentHashMap();
    }

    public static synchronized void a(Context r3, com.bykv.vk.openvk.qam.qam.qam.lej.lej r4, com.bykv.vk.openvk.qam.qam.qam.jdl.qam.InterfaceC0032qam r5) {
        monitor-enter(lej.class);
        if (r4 != null) goto L17;
        monitor-exit(lej.class);
        return;
    L17:
        ConcurrentHashMap r6 = f25889a;     // Catch: Throwable -> L10
        nf r7 = (nf) r6.get(r4.xp());     // Catch: Throwable -> L10
        if (r7 != null) goto L12;
        r7 = new nf(r3, r4);     // Catch: Throwable -> L10
        r6.put(r4.xp(), r7);     // Catch: Throwable -> L10
        r4.wc();     // Catch: Throwable -> L10
        r4.xp();     // Catch: Throwable -> L10
    L12:
        r7.n(r5);     // Catch: Throwable -> L10
        r4.wc();     // Catch: Throwable -> L10
        r4.xp();     // Catch: Throwable -> L10
        monitor-exit(lej.class);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public static synchronized void b(com.bykv.vk.openvk.qam.qam.qam.lej.lej r3) {
        monitor-enter(lej.class);
        nf r4 = (nf) f25889a.remove(r3.xp());     // Catch: Throwable -> L7
        if (r4 == null) goto L9;
        r4.r(true);     // Catch: Throwable -> L7
    L9:
        r3.wc();     // Catch: Throwable -> L7
        r3.xp();     // Catch: Throwable -> L7
        monitor-exit(lej.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
