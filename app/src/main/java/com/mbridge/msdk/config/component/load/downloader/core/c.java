package com.mbridge.msdk.config.component.load.downloader.core;

import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes5.dex */
public class c extends FutureTask<h> implements Comparable<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f52106a;

    c(h r3) {
        super(r3, null);
        this.f52106a = r3;
    }

    public int a(c r4) {
        h r3 = this.f52106a;
        com.mbridge.msdk.config.component.load.downloader.c r5 = r3.f52162a;
        h r6 = r4.f52106a;
        com.mbridge.msdk.config.component.load.downloader.c r7 = r6.f52162a;
        if (r5 != r7) goto L7;
        return r3.f52163b - r6.f52163b;
    L7:
        return r7.ordinal() - r5.ordinal();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(c r3) {
        return a(r3);
    }
}
