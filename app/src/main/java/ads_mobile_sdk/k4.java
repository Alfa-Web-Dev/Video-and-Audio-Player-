package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k4 extends wv3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x40 f8346d;

    public k4(x40 r3) {
        Intrinsics.h(r3, "consentManager");
        super(w31.f17336s);
        this.f8346d = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.f2497e;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r5) {
        if ((r5 instanceof j4) == false) goto L7;
        j4 r3 = (j4) r5;
        int r4 = r3.f7536c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f7536c = r4 - Integer.MIN_VALUE;
    L8:
        Object r6 = r3.f7534a;
        Object r7 = IntrinsicsKt.g();
        int r8 = r3.f7536c;
        if (r8 == 0) goto L14;
        if (r8 != 1) goto L13;
        ResultKt.b(r6);
    L18:
        return new u21(new i4(((Boolean) r6).booleanValue()));
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r6);
        x40 r9 = this.f8346d;
        r3.f7536c = 1;
        r9.getClass();
        r41 r10 = t41.f15105f;
        r6 = Boxing.a(r41.i(r9.f18088c, "com.google.android.gms.permission.AD_ID"));
        if (r6 != r7) goto L18;
        return r7;
    L7:
        r3 = new j4(this, r5);
        goto L8
    }
}
