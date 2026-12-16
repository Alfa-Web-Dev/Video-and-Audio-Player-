package ads_mobile_sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class bh2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f1193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile int f1194b;

    public static int a() {
        if (f1194b != 0) goto L30;
        if (f1193a == null) goto L30;
        monitor-enter(bh2.class);
    L21:
        th = move-exception;
        throw th;
    L9:
        if (f1193a != null) goto L11;
    L25:
        monitor-exit(bh2.class);
        goto L30
    L11:
        if (f1194b != 0) goto L25;
        int r3 = f1193a.getResources().getConfiguration().uiMode & 15;     // Catch: Throwable -> L21 RuntimeException -> L34
        int r4 = 1;
        if (r3 != 1) goto L16;
        r4 = 2;
    L19:
        f1194b = r4;     // Catch: Throwable -> L21 RuntimeException -> L34
        goto L23
    L16:
        if (r3 == 4) goto L19;
        r4 = 3;
    L23:
        monitor-exit(bh2.class);
    L30:
        if (f1194b != 0) goto L33;
        return 3;
    L33:
        return f1194b;
    }
}
