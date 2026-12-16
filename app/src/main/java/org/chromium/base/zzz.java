package org.chromium.base;

/* JADX INFO: loaded from: classes7.dex */
final class zzz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final zzx f97695a = null;

    static {
        if (CommandLine.a().e("enable-idle-tracing") == false) goto L5;
        zzx r3 = new zzy(null);
    L6:
        f97695a = r3;
        return;
    L5:
        r3 = new zzx();
        goto L6
    }

    static /* bridge */ /* synthetic */ zzx a() {
        return f97695a;
    }
}
