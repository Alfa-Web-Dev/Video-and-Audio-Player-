package ads_mobile_sdk;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class sr3 implements in3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l02 f14756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ug f14757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y14 f14758e;

    public sr3(String r3, String r4, ug r5, l02 r6, y14 r7) {
        this.f14754a = r3;
        this.f14755b = r4;
        this.f14757d = r5;
        this.f14756c = r6;
        this.f14758e = r7;
    }

    public abstract void a(Method r3, ug r4);

    @Override // java.util.concurrent.Callable
    public final Object call() {
        this.f14758e.b();     // Catch: Throwable -> L6
        l02 r3 = this.f14756c;     // Catch: Throwable -> L6
        m02 r4 = (m02) r3;     // Catch: Throwable -> L6
        Method r5 = r4.a(this.f14754a, this.f14755b);     // Catch: Throwable -> L6
        if (r5 == null) goto L8;
        a(r5, this.f14757d);     // Catch: Throwable -> L6
    L8:
        this.f14758e.a();
        return null;
    L6:
        th = move-exception;
        this.f14758e.a(th);     // Catch: Throwable -> L12
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        this.f14758e.a();
        throw th;
    }
}
