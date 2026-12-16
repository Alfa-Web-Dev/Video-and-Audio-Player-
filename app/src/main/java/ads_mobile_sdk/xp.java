package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes.dex */
public final class xp implements ke {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j83 f18514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Mutex f18515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f18516c;

    public xp(CoroutineScope r3, j83 r4) {
        Intrinsics.h(r3, "uiScope");
        Intrinsics.h(r4, "refreshListener");
        this.f18514a = r4;
        this.f18515b = MutexKt.b(false, 1, null);
    }

    @Override // ads_mobile_sdk.ke
    public final Object b(boolean r8, Continuation r9) {
        if ((r9 instanceof wp) == false) goto L7;
        wp r3 = (wp) r9;
        int r4 = r3.f17818f;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f17818f = r4 - Integer.MIN_VALUE;
    L8:
        Object r10 = r3.f17816d;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f17818f;
        if (r6 == 0) goto L22;
        if (r6 == 1) goto L21;
        if (r6 == 2) goto L16;
        if (r6 != 3) goto L15;
        r8 = r3.f17815c;
        Mutex r7 = r3.f17814b;
        xp r11 = r3.f17813a;
    L44:
        ResultKt.b(r10);     // Catch: Throwable -> L19
    L39:
        r11.f18516c = Boxing.a(r8);     // Catch: Throwable -> L19
        Unit r12 = Unit.f86163a;     // Catch: Throwable -> L19
        r7.unlock(null);
        return r12;
    L19:
        th = th;
    L42:
        r7.unlock(null);
        throw th;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        r8 = r3.f17815c;
        r7 = r3.f17814b;
        r11 = r3.f17813a;
        goto L44
    L21:
        r8 = r3.f17815c;
        Mutex r13 = r3.f17814b;
        xp r14 = r3.f17813a;
        ResultKt.b(r10);
        Mutex r15 = r13;
    L47:
    L33:
        th = th;
        r7 = r15;
        goto L42
    L27:
        if (r14.f18516c != null) goto L29;
    L38:
        r7 = r15;
        r11 = r14;
        goto L39
    L29:
        if (r8 == false) goto L35;
        j83 r16 = r14.f18514a;     // Catch: Throwable -> L33
        r3.f17813a = r14;     // Catch: Throwable -> L33
        r3.f17814b = r15;     // Catch: Throwable -> L33
        r3.f17815c = r8;     // Catch: Throwable -> L33
        r3.f17818f = 2;     // Catch: Throwable -> L33
        if (r16.c(false, r3) != r5) goto L38;
    L46:
    L37:
        return r5;
    L35:
        j83 r17 = r14.f18514a;     // Catch: Throwable -> L33
        r3.f17813a = r14;     // Catch: Throwable -> L33
        r3.f17814b = r15;     // Catch: Throwable -> L33
        r3.f17815c = r8;     // Catch: Throwable -> L33
        r3.f17818f = 3;     // Catch: Throwable -> L33
        if (r17.a(false, r3) != r5) goto L38;
    L22:
        ResultKt.b(r10);
        r15 = this.f18515b;
        r3.f17813a = this;
        r3.f17814b = r15;
        r3.f17815c = r8;
        r3.f17818f = 1;
        if (r15.lock(null, r3) == r5) goto L37;
        r14 = this;
    L7:
        r3 = new wp(this, r9);
        goto L8
    }
}
