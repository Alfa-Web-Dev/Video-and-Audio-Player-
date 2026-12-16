package internal.org.jni_zero;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class zza {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static ArrayList f82401b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f82402a;

    private zza() {
    }

    public static synchronized zza a() {
        monitor-enter(zza.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f82401b != null) goto L9;
        f82401b = new ArrayList();     // Catch: Throwable -> L7
    L9:
        zza r3 = new zza();     // Catch: Throwable -> L7
        f82401b.add(r3);     // Catch: Throwable -> L7
        monitor-exit(zza.class);
        return r3;
    }
}
