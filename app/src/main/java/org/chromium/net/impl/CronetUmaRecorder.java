package org.chromium.net.impl;

import android.content.Context;
import internal.J.N;

/* JADX INFO: loaded from: classes7.dex */
public final class CronetUmaRecorder {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile CronetUmaRecorder f97880c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CronetLogger f97881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CronetLogger.CronetSource f97882b;

    static {
    }

    private CronetUmaRecorder(Context r3, CronetLogger.CronetSource r4) {
        this.f97882b = r4;
        this.f97881a = zzbd.a(r3, r4);
    }

    public static void a(Context r3, String r4, CronetLogger.CronetSource r5) {
        if (f97880c == null) goto L5;
        return;
    L5:
        f97880c = new CronetUmaRecorder(r3, r5);
        N.M859bvA1(r4);
    }
}
