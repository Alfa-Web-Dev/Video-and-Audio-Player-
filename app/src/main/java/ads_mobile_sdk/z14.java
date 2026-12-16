package ads_mobile_sdk;

import java.io.Closeable;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class z14 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s24 f19608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z14 f19609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f19611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicLong f19612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicLong f19613f;

    public z14(w31 r3, s24 r4, UUID r5, z14 r6, long r7, boolean r8) {
        Intrinsics.h(r3, "cuiName");
        Intrinsics.h(r4, "traceMetaSet");
        Intrinsics.h(r5, "rootTraceId");
        this.f19608a = r4;
        this.f19609b = r6;
        this.f19610c = r7;
        this.f19611d = new AtomicBoolean(false);
        this.f19612e = new AtomicLong();
        this.f19613f = new AtomicLong();
        en0.c(r3, r5);
    }

    public abstract z14 a(w31 r3, List r4, boolean r5);

    public void a() {
        if (this.f19611d.getAndSet(true) == false) goto L6;
        a24.a("This trace " + e().f3028c.name() + " has already finished, can't finish again");
        return;
    L6:
        dn2 r3 = e();
        Duration.Companion r4 = Duration.f90994b;
        long r5 = this.f19612e.get();
        DurationUnit r6 = DurationUnit.f91003d;
        r3.b(DurationKt.t(r5, r6));
        e().a(DurationKt.t(this.f19613f.get(), r6));
        z14 r7 = this.f19609b;
        if (r7 == null) goto L9;
        r7.f19613f.addAndGet(Duration.B(Duration.T(e().b(), e().a())));
    L9:
        h();
        en0.b(e(), this.f19608a);
    }

    public final AtomicBoolean b() {
        return this.f19611d;
    }

    public final int c() {
        return e().f3026a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        p24.a(this);
    }

    public final z14 d() {
        return this.f19609b;
    }

    public abstract dn2 e();

    public final long f() {
        return this.f19610c;
    }

    public final s24 g() {
        return this.f19608a;
    }

    public abstract void h();

    public final void b(Throwable r3) {
        Intrinsics.h(r3, "e");
        if (this.f19611d.get() == false) goto L6;
        a24.a("This trace " + e().f3028c.name() + " has already finished, can't set exception");
        return;
    L6:
        e().f3038m = false;
        e().f3039n = r3;
    }

    public final void a(Throwable r3) {
        Intrinsics.h(r3, "e");
        if (this.f19611d.get() == false) goto L6;
        a24.a("This trace " + e().f3028c.name() + " has already finished, can't set causing exception");
        return;
    L6:
        e().f3038m = false;
        e().f3040o = r3;
    }

    public final void a(s24 r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f19608a = r3;
    }
}
