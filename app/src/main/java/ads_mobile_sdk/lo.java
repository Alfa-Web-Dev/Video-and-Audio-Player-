package ads_mobile_sdk;

import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes.dex */
public final class lo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cw1 f9614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Mutex f9615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f9616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f9617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f9618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicInteger f9619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReference f9620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f9621h;

    public lo(ky0 r3, cw1 r4) {
        Intrinsics.h(r3, "flagDataStore");
        Intrinsics.h(r4, "liveWebViewManager");
        this.f9614a = r4;
        this.f9615b = MutexKt.b(false, 1, null);
        this.f9616c = new LinkedHashMap();
        this.f9617d = new ConcurrentHashMap();
        this.f9618e = new ConcurrentHashMap();
        this.f9619f = new AtomicInteger(0);
        this.f9620g = new AtomicReference("");
        this.f9621h = new AtomicBoolean(false);
    }

    public final void a() {
        dw1 r3 = (dw1) this.f9614a;
        r3.f3240c = r3.f3239b.decrementAndGet();
    }

    public final void b(ma3 r4) {
        Intrinsics.h(r4, "requestType");
        ConcurrentHashMap r3 = this.f9618e;
        final bo r5 = bo.f1424a;
        ((AtomicInteger) r3.computeIfAbsent(r4, new mj4(r5))).incrementAndGet();
    }

    public static final AtomicInteger b(Function1 r3, Object r4) {
        Intrinsics.h(r3, "$tmp0");
        return (AtomicInteger) r3.invoke(r4);
    }

    public static /* synthetic */ Object a(lo r5, Continuation r6) {
        if ((r6 instanceof xn) == false) goto L7;
        xn r3 = (xn) r6;
        int r4 = r3.f18494e;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f18494e = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f18492c;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f18494e;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        Mutex r10 = r3.f18491b;
        lo r11 = r3.f18490a;
        ResultKt.b(r7);
    L24:
        LinkedHashMap r12 = r11.f9616c;     // Catch: Throwable -> L21
        r10.unlock(null);
        return MapsKt.y(r12);
    L21:
        th = move-exception;
        r10.unlock(null);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        Mutex r13 = r5.f9615b;
        r3.f18490a = r5;
        r3.f18491b = r13;
        r3.f18494e = 1;
        if (r13.lock(null, r3) != r8) goto L17;
        return r8;
    L17:
        r11 = r5;
        r10 = r13;
    L7:
        r3 = new xn(r5, r6);
        goto L8
    }

    public final void a(ma3 r4) {
        Intrinsics.h(r4, "requestType");
        ConcurrentHashMap r3 = this.f9617d;
        final ao r5 = ao.f641a;
        ((AtomicInteger) r3.computeIfAbsent(r4, new lj4(r5))).incrementAndGet();
    }

    public static final AtomicInteger a(Function1 r3, Object r4) {
        Intrinsics.h(r3, "$tmp0");
        return (AtomicInteger) r3.invoke(r4);
    }

    public static /* synthetic */ Object a(lo r5, String r6, String r7, Continuation r8) {
        if ((r8 instanceof io) == false) goto L7;
        io r3 = (io) r8;
        int r4 = r3.f7206g;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f7206g = r4 - Integer.MIN_VALUE;
    L8:
        Object r9 = r3.f7204e;
        Object r10 = IntrinsicsKt.g();
        int r11 = r3.f7206g;
        if (r11 == 0) goto L14;
        if (r11 != 1) goto L13;
        Mutex r12 = r3.f7203d;
        r7 = r3.f7202c;
        r6 = r3.f7201b;
        lo r13 = r3.f7200a;
        ResultKt.b(r9);
        Mutex r14 = r12;
        r5 = r13;
    L17:
        if (r7 != null) goto L29;
    L24:
        r5.f9616c.remove(r6);     // Catch: Throwable -> L22
    L25:
        r14.unlock(null);
        return Unit.f86163a;
    L22:
        th = move-exception;
        r14.unlock(null);
        throw th;
    L29:
        if (r7.length() == 0) goto L24;
        r5.f9616c.put(r6, r7);     // Catch: Throwable -> L22
        Unit r15 = Unit.f86163a;     // Catch: Throwable -> L22
        goto L25
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r9);
        r14 = r5.f9615b;
        r3.f7200a = r5;
        r3.f7201b = r6;
        r3.f7202c = r7;
        r3.f7203d = r14;
        r3.f7206g = 1;
        if (r14.lock(null, r3) != r10) goto L17;
        return r10;
    L7:
        r3 = new io(r5, r8);
        goto L8
    }
}
