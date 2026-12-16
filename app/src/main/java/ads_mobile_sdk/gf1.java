package ads_mobile_sdk;

import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.CloseableKt;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class gf1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w31 f5535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5536b;

    public /* synthetic */ gf1(w31 r3, int r4) {
        if ((r4 & 1) == 0) goto L6;
        r3 = null;
    L6:
        if ((r4 & 2) == 0) goto L8;
        boolean r5 = true;
    L9:
        this(r3, r5);
        return;
    L8:
        r5 = false;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18, types: [ads_mobile_sdk.gf1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [ads_mobile_sdk.ff1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [ads_mobile_sdk.gf1] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [ads_mobile_sdk.gf1] */
    public final Object v(Continuation r7) {
        if ((r7 instanceof ff1) == false) goto L7;
        ff1 r3 = (ff1) r7;
        int r4 = r3.f4592f;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f4592f = r4 - Integer.MIN_VALUE;
        ?? r5 = r3;
    L8:
        Object r8 = r5.f4590d;
        Object r6 = IntrinsicsKt.g();
        int r9 = r5.f4592f;
        if (r9 == 0) goto L22;
        if (r9 == 1) goto L17;
        if (r9 != 2) goto L16;
        gf1 r10 = r5.f4587a;
        ResultKt.b(r8);     // Catch: Exception -> L35
        ?? r11 = r10;
    L72:
        z21 r12 = (z21) r8;     // Catch: Exception -> L35
        ?? r13 = r11;
    L76:
        if (r13.f5536b == false) goto L79;
        return r12;
    L79:
        return new u21(Unit.f86163a);
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        z14 r14 = r5.f4589c;
        z14 r15 = r5.f4588b;
        r5 = r5.f4587a;
        ResultKt.b(r8);     // Catch: Throwable -> L20
        r5 = r5;
    L30:
        r12 = (z21) r8;     // Catch: Throwable -> L20
        if ((r12 instanceof m21) == false) goto L33;
        f34.a((m21) r12, false);     // Catch: Throwable -> L20
    L33:
        CloseableKt.a(r14, null);     // Catch: Exception -> L35
        r13 = r5;
    L20:
        TimeoutCancellationException th = th;
    L83:
        r15.b(th);     // Catch: Throwable -> L46
        if ((th instanceof td4) == false) goto L42;
        throw th;     // Catch: Throwable -> L46
    L42:
        if ((th instanceof TimeoutCancellationException) == true) goto L49;
        if ((th instanceof CancellationException) == true) goto L49;
        r15.a(th);     // Catch: Throwable -> L46
    L49:
        if ((th instanceof TimeoutCancellationException) == true) goto L60;
        if ((th instanceof CancellationException) == true) goto L58;
        if ((th instanceof a31) == false) goto L56;
        throw th;     // Catch: Throwable -> L46
    L56:
        throw new f21(th);     // Catch: Throwable -> L46
    L58:
        throw new a21(th);     // Catch: Throwable -> L46
    L60:
        throw new n41(th);     // Catch: Throwable -> L46
    L46:
        th = move-exception;
        throw th;     // Catch: Throwable -> L63
    L63:
        th = move-exception;
        CloseableKt.a(r14, th);     // Catch: Exception -> L35
        throw th;     // Catch: Exception -> L35
    L22:
        ResultKt.b(r8);
        w31 r16 = this.f5535a;     // Catch: Exception -> L66
        if (r16 == null) goto L68;
        z14 r17 = p24.a(r16, CollectionsKt.n(), true);     // Catch: Exception -> L66
        r5.f4587a = this;     // Catch: Throwable -> L37
        r5.f4588b = r17;     // Catch: Throwable -> L37
        r5.f4589c = r17;     // Catch: Throwable -> L37
        r5.f4592f = 1;     // Catch: Throwable -> L37
        Object r18 = w(r5);     // Catch: Throwable -> L37
        if (r18 == r6) goto L70;
        r14 = r17;
        r15 = r14;
        r8 = r18;
        r5 = this;
    L70:
        return r6;
    L37:
        th = move-exception;
        r14 = r17;
        r15 = r14;
        th = th;
        r5 = this;
        goto L83
    L68:
        r5.f4587a = this;     // Catch: Exception -> L66
        r5.f4592f = 2;     // Catch: Exception -> L66
        r8 = w(r5);     // Catch: Exception -> L66
        if (r8 == r6) goto L70;
        r11 = this;
    L66:
        e = e;
        r5 = this;
    L74:
        r12 = new n21(e, null, null, 6);
        r13 = r5;
    L35:
        e = e;
    L7:
        r5 = new ff1(this, r7);
        goto L8
    }

    public abstract Object w(Continuation r3);

    public gf1(w31 r3, boolean r4) {
        this.f5535a = r3;
        this.f5536b = r4;
    }
}
