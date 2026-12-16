package ads_mobile_sdk;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class vv1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f17118a;

    public vv1() {
    }

    public final Object a() {
        return a("The backing field has not yet been initialized.");
    }

    public final boolean b() {
        if (this.f17118a == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final Object a(String r3) {
        Intrinsics.h(r3, "uninitializedMessage");
        monitor-enter(this);
        Object r4 = this.f17118a;     // Catch: Throwable -> L10
        if (r4 == null) goto L9;
        monitor-exit(this);
        return r4;
    L9:
        throw new IllegalStateException(r3.toString());     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public final void a(Object r3) {
        Intrinsics.h(r3, "t");
        monitor-enter(this);
        this.f17118a = r3;     // Catch: Throwable -> L7
        Unit r4 = Unit.f86163a;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
