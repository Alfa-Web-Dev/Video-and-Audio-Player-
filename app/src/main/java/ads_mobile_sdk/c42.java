package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes.dex */
public final class c42 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Mutex f1739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1740b;

    public c42(Object r3) {
        this.f1739a = MutexKt.a(false);
        this.f1740b = r3;
    }

    public final Object a(Continuation r6) {
        if ((r6 instanceof z32) == false) goto L7;
        z32 r3 = (z32) r6;
        int r4 = r3.f19652e;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f19652e = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f19650c;
        Object r5 = IntrinsicsKt.g();
        int r8 = r3.f19652e;
        if (r8 == 0) goto L14;
        if (r8 != 1) goto L13;
        Mutex r9 = r3.f19649b;
        c42 r10 = r3.f19648a;
        ResultKt.b(r7);
    L24:
        Object r11 = r10.f1740b;     // Catch: Throwable -> L21
        r9.unlock(null);
        return r11;
    L21:
        th = move-exception;
        r9.unlock(null);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r7);
        Mutex r12 = this.f1739a;
        r3.f19648a = this;
        r3.f19649b = r12;
        r3.f19652e = 1;
        if (r12.lock(null, r3) != r5) goto L17;
        return r5;
    L17:
        r10 = this;
        r9 = r12;
    L7:
        r3 = new z32(this, r6);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [ads_mobile_sdk.l34, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r9v7 */
    public final Object a(k34 r7, l34 r8, Continuation r9) {
        if ((r9 instanceof a42) == false) goto L7;
        a42 r3 = (a42) r9;
        int r4 = r3.f133g;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f133g = r4 - Integer.MIN_VALUE;
    L8:
        Object r10 = r3.f131e;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f133g;
        if (r6 == 0) goto L20;
        if (r6 == 1) goto L19;
        if (r6 != 2) goto L18;
        c42 r11 = (c42) r3.f129c;
        Mutex r12 = (Mutex) r3.f128b;
        c42 r13 = r3.f127a;
        ResultKt.b(r10);     // Catch: Throwable -> L15
        Mutex r14 = r12;
    L32:
        r11.f1740b = r10;     // Catch: Throwable -> L15
        r11 = r13;
        r8 = r14;
    L33:
        Object r15 = r11.f1740b;     // Catch: Throwable -> L15
        Intrinsics.e(r15);     // Catch: Throwable -> L15
        r8.unlock(null);
        return r15;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        Mutex r16 = r3.f130d;
        Function1 r17 = (Function1) r3.f129c;
        Function1 r18 = (Function1) r3.f128b;
        c42 r19 = r3.f127a;
        ResultKt.b(r10);
        ?? r20 = r17;
        Mutex r21 = r16;
        r11 = r19;
    L24:
        Object r22 = r11.f1740b;     // Catch: Throwable -> L15
        if (r22 == null) goto L28;
        Intrinsics.e(r22);     // Catch: Throwable -> L15
        r8 = r21;
        if (((Boolean) r18.invoke(r22)).booleanValue() == false) goto L33;
    L28:
        r3.f127a = r11;     // Catch: Throwable -> L15
        r3.f128b = r21;     // Catch: Throwable -> L15
        r3.f129c = r11;     // Catch: Throwable -> L15
        r3.f130d = null;     // Catch: Throwable -> L15
        r3.f133g = 2;     // Catch: Throwable -> L15
        r10 = r20.invoke(r3);     // Catch: Throwable -> L15
        if (r10 != r5) goto L31;
    L30:
        return r5;
    L31:
        r13 = r11;
        r14 = r21;
        goto L32
    L20:
        ResultKt.b(r10);
        Mutex r23 = this.f1739a;
        r3.f127a = this;
        r3.f128b = r7;
        r3.f129c = r8;
        r3.f130d = r23;
        r3.f133g = 1;
        if (r23.lock(null, r3) == r5) goto L30;
        r20 = r8;
        r21 = r23;
        r18 = r7;
        r11 = this;
    L15:
        th = move-exception;
        r8.unlock(null);
        throw th;
    L7:
        r3 = new a42(this, r9);
        goto L8
    }

    public final Object a(Object r6, Continuation r7) {
        if ((r7 instanceof b42) == false) goto L7;
        b42 r3 = (b42) r7;
        int r4 = r3.f898f;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f898f = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f896d;
        Object r5 = IntrinsicsKt.g();
        int r9 = r3.f898f;
        if (r9 == 0) goto L14;
        if (r9 != 1) goto L13;
        Mutex r10 = r3.f895c;
        Object r11 = r3.f894b;
        c42 r12 = r3.f893a;
        ResultKt.b(r8);
        Mutex r13 = r10;
        r6 = r11;
    L24:
        r12.f1740b = r6;     // Catch: Throwable -> L21
        Unit r14 = Unit.f86163a;     // Catch: Throwable -> L21
        r13.unlock(null);
        return r14;
    L21:
        th = move-exception;
        r13.unlock(null);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r8);
        r13 = this.f1739a;
        r3.f893a = this;
        r3.f894b = r6;
        r3.f895c = r13;
        r3.f898f = 1;
        if (r13.lock(null, r3) != r5) goto L17;
        return r5;
    L17:
        r12 = this;
    L7:
        r3 = new b42(this, r7);
        goto L8
    }
}
