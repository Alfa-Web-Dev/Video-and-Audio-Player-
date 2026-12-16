package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class qj1 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bi1 f13109a;

    public qj1(bi1 r3) {
        Intrinsics.h(r3, "inspectorManager");
        this.f13109a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.G;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r5) {
        if ((r5 instanceof pj1) == false) goto L7;
        pj1 r3 = (pj1) r5;
        int r4 = r3.f12415c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f12415c = r4 - Integer.MIN_VALUE;
    L8:
        Object r6 = r3.f12413a;
        Object r7 = IntrinsicsKt.g();
        int r8 = r3.f12415c;
        if (r8 == 0) goto L14;
        if (r8 != 1) goto L13;
        ResultKt.b(r6);
    L18:
        return new u21(r6);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r6);
        bi1 r9 = this.f13109a;
        r3.f12415c = 1;
        r6 = r9.z(r3);
        if (r6 != r7) goto L18;
        return r7;
    L7:
        r3 = new pj1(this, r5);
        goto L8
    }
}
