package ads_mobile_sdk;

import androidx.datastore.core.DataStore;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wv1 f15747a;

    public u1(wv1 r3) {
        Intrinsics.h(r3, "dataStore");
        this.f15747a = r3;
    }

    public final Object a(Function1 r7, Continuation r8) {
        if ((r8 instanceof s1) == false) goto L7;
        s1 r3 = (s1) r8;
        int r4 = r3.f14113e;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f14113e = r4 - Integer.MIN_VALUE;
    L8:
        Object r9 = r3.f14111c;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f14113e;
        if (r6 == 0) goto L18;
        if (r6 != 1) goto L17;
        z14 r10 = r3.f14110b;
        z14 r11 = r3.f14109a;
        ResultKt.b(r9);     // Catch: Throwable -> L14
    L23:
        r1 r12 = (r1) r9;     // Catch: Throwable -> L14
        CloseableKt.a(r10, null);
        return Unit.f86163a;
    L14:
        TimeoutCancellationException th = th;
    L55:
        r11.b(th);     // Catch: Throwable -> L35
        if ((th instanceof td4) == false) goto L31;
        throw th;     // Catch: Throwable -> L35
    L31:
        if ((th instanceof TimeoutCancellationException) == true) goto L38;
        if ((th instanceof CancellationException) == true) goto L38;
        r11.a(th);     // Catch: Throwable -> L35
    L38:
        if ((th instanceof TimeoutCancellationException) == true) goto L49;
        if ((th instanceof CancellationException) == true) goto L47;
        if ((th instanceof a31) == false) goto L45;
        throw th;     // Catch: Throwable -> L35
    L45:
        throw new f21(th);     // Catch: Throwable -> L35
    L47:
        throw new a21(th);     // Catch: Throwable -> L35
    L49:
        throw new n41(th);     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        throw th;     // Catch: Throwable -> L52
    L52:
        th = move-exception;
        CloseableKt.a(r10, th);
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        ResultKt.b(r9);
        w31 r13 = w31.U1;
        WeakHashMap r14 = p24.f12039a;
        z14 r15 = p24.a(r13, CollectionsKt.n(), true);
        DataStore r16 = (DataStore) this.f15747a.get();     // Catch: Throwable -> L26
        t1 r17 = new t1(r7, null);     // Catch: Throwable -> L26
        r3.f14109a = r15;     // Catch: Throwable -> L26
        r3.f14110b = r15;     // Catch: Throwable -> L26
        r3.f14113e = 1;     // Catch: Throwable -> L26
        Object r18 = r16.updateData(r17, r3);     // Catch: Throwable -> L26
        if (r18 != r5) goto L22;
        return r5;
    L22:
        r11 = r15;
        r9 = r18;
        r10 = r11;
    L26:
        th = move-exception;
        r11 = r15;
        th = th;
        r10 = r11;
    L7:
        r3 = new s1(this, r8);
        goto L8
    }
}
