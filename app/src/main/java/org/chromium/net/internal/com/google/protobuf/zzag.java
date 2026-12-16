package org.chromium.net.internal.com.google.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class zzag {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile zzag f98347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final zzag f98348c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f98349a;

    static {
        f98348c = new zzag(true);
    }

    zzag(boolean r3) {
        this.f98349a = Collections.EMPTY_MAP;
    }

    public static zzag a() {
        int r3 = zzf.f98520b;
        zzag r4 = f98347b;
        if (r4 == null) goto L5;
        return r4;
    L5:
        monitor-enter(zzag.class);
        zzag r5 = f98347b;     // Catch: Throwable -> L14
        if (r5 != null) goto L20;
        Class r6 = zzae.f98344a;     // Catch: Throwable -> L14
        zzag r7 = null;
        if (r6 != null) goto L28;
    L16:
        if (r7 != null) goto L18;
        r5 = f98348c;     // Catch: Throwable -> L14
    L19:
        f98347b = r5;     // Catch: Throwable -> L14
        goto L20
    L18:
        r5 = r7;
        goto L19
    L28:
        r7 = (zzag) r6.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);     // Catch: Throwable -> L14 Exception -> L25
    L20:
        monitor-exit(zzag.class);     // Catch: Throwable -> L14
        return r5;
    L14:
        th = move-exception;
        throw th;
    }

    static boolean c() {
        return false;
    }

    public final zzat b(zzbs r3, int r4) {
        zzaf r5 = new zzaf(r3, r4);
        return (zzat) this.f98349a.get(r5);
    }
}
