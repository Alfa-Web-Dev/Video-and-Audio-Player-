package ads_mobile_sdk;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ol2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final iz0 f11747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f11748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f11749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f11750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f11751e;

    public ol2(Context r3, iz0 r4) {
        Intrinsics.h(r4, "flags");
        Intrinsics.h(r3, "context");
        this.f11747a = r4;
        this.f11748b = r3;
        this.f11749c = LazyKt.b(new ml2(this));
        this.f11750d = LazyKt.b(new nl2(this));
        this.f11751e = LazyKt.b(new ll2(this));
    }

    public final void a() {
        Object r3 = this.f11749c.getValue();     // Catch: Exception -> L10
        Intrinsics.g(r3, "getValue(...)");     // Catch: Exception -> L10
        rl2 r4 = (rl2) ((ql2) r3);     // Catch: Exception -> L10
        r4.getClass();     // Catch: Exception -> L10
        monitor-enter(rl2.class);     // Catch: Exception -> L10
        r4.f8739f.a(r4.f8736c);     // Catch: Throwable -> L7
        r4.f8739f.a(r4.f8734a);     // Catch: Throwable -> L7
        monitor-exit(rl2.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;     // Catch: Exception -> L10
    L10:
        e = move-exception;
        f34.a("Exception while clearing PAIDV1", e, 4);
    }

    public final void b() {
        Object r3 = this.f11750d.getValue();     // Catch: Exception -> L13
        Intrinsics.g(r3, "getValue(...)");     // Catch: Exception -> L13
        tl2 r4 = (tl2) ((sl2) r3);     // Catch: Exception -> L13
        r4.getClass();     // Catch: Exception -> L13
        monitor-enter(tl2.class);     // Catch: Exception -> L13
        j71 r5 = r4.f8739f;     // Catch: Throwable -> L7
        String r6 = r4.f8734a;     // Catch: Throwable -> L7
        if (r5.f7592b.contains(r6) == false) goto L9;
        r4.f8739f.a(r4.f8736c);     // Catch: Throwable -> L7
        r4.f8739f.a(r4.f8734a);     // Catch: Throwable -> L7
    L9:
        monitor-exit(tl2.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;     // Catch: Exception -> L13
    L13:
        e = move-exception;
        f34.a("Exception while clearing PAIDV2", e, 4);
    }
}
