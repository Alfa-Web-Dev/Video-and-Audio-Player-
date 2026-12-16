package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class yu0 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x40 f19359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final nu0 f19360b;

    public yu0(x40 r3, nu0 r4) {
        Intrinsics.h(r3, "consentManager");
        Intrinsics.h(r4, "firebaseAnalyticsAdapter");
        this.f19359a = r3;
        this.f19360b = r4;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.B;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r9) {
        if ((r9 instanceof xu0) == false) goto L7;
        xu0 r3 = (xu0) r9;
        int r4 = r3.f18583f;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f18583f = r4 - Integer.MIN_VALUE;
    L8:
        Object r10 = r3.f18581d;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f18583f;
        if (r6 == 0) goto L18;
        if (r6 == 1) goto L17;
        if (r6 == 2) goto L16;
        if (r6 != 3) goto L15;
        String r7 = r3.f18580c;
        String r8 = r3.f18579b;
        yu0 r11 = r3.f18578a;
        ResultKt.b(r10);
        String r12 = r7;
    L32:
        String r13 = (String) r10;
        if (r11.f19360b.f11198e.getValue() == null) goto L36;
        String r14 = "fa";
    L38:
        return new u21(new wu0(r8, r12, r13, r14, true));
    L36:
        r14 = null;
        goto L38
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        String r15 = r3.f18579b;
        yu0 r16 = r3.f18578a;
        ResultKt.b(r10);
        String r17 = r15;
        yu0 r18 = r16;
    L28:
        String r19 = (String) r10;
        x40 r20 = r18.f19359a;
        r3.f18578a = r18;
        r3.f18579b = r17;
        r3.f18580c = r19;
        r3.f18583f = 3;
        Object r21 = r20.H(r3);
        if (r21 != r5) goto L31;
    L30:
        return r5;
    L31:
        r12 = r19;
        r10 = r21;
        r11 = r18;
        r8 = r17;
        goto L32
    L17:
        r18 = r3.f18578a;
        ResultKt.b(r10);
    L24:
        String r22 = (String) r10;
        x40 r23 = r18.f19359a;
        r3.f18578a = r18;
        r3.f18579b = r22;
        r3.f18583f = 2;
        Object r24 = r23.J(r3);
        if (r24 == r5) goto L30;
        r17 = r22;
        r10 = r24;
        goto L28
    L18:
        ResultKt.b(r10);
        if (this.f19360b.f11198e.getValue() == null) goto L40;
        x40 r25 = this.f19359a;
        r3.f18578a = this;
        r3.f18583f = 1;
        r10 = r25.I(r3);
        if (r10 == r5) goto L30;
        r18 = this;
        goto L24
    L40:
        return new u21(new wu0(null, null, null, null, false));
    L7:
        r3 = new xu0(this, r9);
        goto L8
    }
}
