package org.chromium.net.impl;

import org.chromium.net.InlineExecutionProhibitedException;

/* JADX INFO: loaded from: classes7.dex */
final class zzee implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f98225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Thread f98226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InlineExecutionProhibitedException f98227c;

    /* synthetic */ zzee(Runnable r3, Thread r4, zzeg r5) {
        this.f98225a = r3;
        this.f98226b = r4;
    }

    static /* bridge */ /* synthetic */ InlineExecutionProhibitedException a(zzee r3) {
        return r3.f98227c;
    }

    static /* bridge */ /* synthetic */ void b(zzee r3, Thread r4) {
        r3.f98226b = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Thread.currentThread() != this.f98226b) goto L6;
        this.f98227c = new InlineExecutionProhibitedException();
        return;
    L6:
        this.f98225a.run();
    }
}
