package ads_mobile_sdk;

import android.os.SystemClock;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class p24 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WeakHashMap f12039a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l24 f12040b = null;

    static {
        f12039a = new WeakHashMap();
        f12040b = new l24();
    }

    public static z14 a(w31 r3, List r4, boolean r5) {
        Intrinsics.h(r3, "cuiName");
        Intrinsics.h(r4, "tags");
        z14 r6 = b().f11360a;
        if (r6 == null) goto L5;
        z14 r7 = r6.a(r3, r4, r5);
    L6:
        a(b(), r7);
        return r7;
    L5:
        r7 = b(r3, r4, r5);
        goto L6
    }

    public static s02 b(w31 r3, List r4, boolean r5) {
        a24.a("Attempted to start a trace " + r3.name() + " without a parent. Did you forget to start a root trace or propagate an existing one?");
        return r02.a(r3, r4, r5);
    }

    public static z14 c() {
        return b().f11360a;
    }

    public static o24 b() {
        l24 r3 = f12040b;
        Object r4 = r3.get();
        if (r4 != null) goto L13;
        r4 = new o24(null, SystemClock.currentThreadTimeMillis(), null);
        Thread r5 = Thread.currentThread();
        WeakHashMap r6 = f12039a;
        monitor-enter(r6);
        o24 r7 = (o24) r6.put(r5, r4);     // Catch: Throwable -> L9
        monitor-exit(r6);
        r3.set(r4);
    L9:
        th = move-exception;
        throw th;
    L13:
        return (o24) r4;
    }

    public static void a(z14 r10) {
        Intrinsics.h(r10, "expectedTrace");
        o24 r3 = b();
        z14 r4 = r3.a();
        if (r4 != null) goto L5;
        a24.a("Tried to end trace " + r10.e().f3028c.name() + " (" + r10.c() + "), but there was no active trace. If this is a test, did you forget to add a TraceThreadContextElement to your CoroutineScope?");
    L5:
        z14 r5 = null;
        if (r10 == r4) goto L19;
        String r6 = r10.e().f3028c.name();
        int r7 = r10.c();
        if (r4 == null) goto L14;
        dn2 r8 = r4.e();
        if (r8 == null) goto L14;
        w31 r9 = r8.f3028c;
        if (r9 == null) goto L14;
        String r11 = r9.name();
    L15:
        if (r4 == null) goto L17;
        Integer r12 = Integer.valueOf(r4.c());
    L18:
        a24.a("Tried to end trace " + r6 + " (" + r7 + "), but that trace is not the current trace. The current trace is " + r11 + " (" + r12 + ").");
        goto L19
    L17:
        r12 = null;
    L14:
        r11 = null;
    L19:
        if (r4 == null) goto L21;
        r5 = r4.d();
    L21:
        a(r3, r5);
        r10.a();
    }

    public static z14 a(o24 r6, z14 r7) {
        z14 r3 = r6.f11360a;
        if (r3 != r7) goto L5;
        return r7;
    L5:
        long r4 = SystemClock.currentThreadTimeMillis();
        if (r3 == null) goto L8;
        Duration.Companion r5 = Duration.f90994b;
        long r8 = DurationKt.t(r4 - r6.f11361b, DurationUnit.f91003d);
        r3.f19612e.addAndGet(Duration.B(r8));
    L8:
        r6.f11361b = r4;
        r6.f11360a = r7;
        n24 r9 = r6.f11362c;
        if (r9 != null) goto L11;
        return r3;
    L11:
        r9.f10600a = r7;
        return r3;
    }

    public static z14 a() {
        z14 r3 = b().f11360a;
        if (r3 != null) goto L6;
        s02 r4 = b(w31.f17268b, CollectionsKt.n(), true);
        a(b(), r4);
        return r4;
    L6:
        return r3;
    }
}
