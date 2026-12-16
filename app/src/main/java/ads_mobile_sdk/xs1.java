package ads_mobile_sdk;

import com.google.common.base.Preconditions;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class xs1 extends sr3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile Long f18544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f18545g = null;

    static {
        f18545g = new Object();
    }

    public xs1(ug r8, l02 r9, b34 r10) {
        super("CHdEsLvWjVFXZCTO/alEcV0YdsZylM1Em9vHUz7V2hWuXxpVut3nI6QJXaVcwjG9", "LIEayuzXGTwbKxhofVEtttLjBQT+Hy2qzRZTo9qPKIk=", r8, r9, r10.a(is0.f7339v));
    }

    @Override // ads_mobile_sdk.sr3
    public final void a(Method r4, ug r5) {
        if (f18544f != null) goto L15;
        Object r3 = f18545g;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f18544f != null) goto L11;
        f18544f = (Long) Preconditions.t((Long) r4.invoke("", null));     // Catch: Throwable -> L9
    L11:
        monitor-exit(r3);     // Catch: Throwable -> L9
    L15:
        monitor-enter(r5);
    L19:
        th = move-exception;
        throw th;
    L17:
        if (f18544f == null) goto L21;
        r5.h0(f18544f.longValue());     // Catch: Throwable -> L19
    L21:
        monitor-exit(r5);     // Catch: Throwable -> L19
    }
}
