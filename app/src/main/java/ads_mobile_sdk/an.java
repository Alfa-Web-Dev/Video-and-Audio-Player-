package ads_mobile_sdk;

import com.google.android.gms.appset.AppSetIdInfo;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class an implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x40 f630a;

    public an(x40 r3) {
        Intrinsics.h(r3, "consentManager");
        this.f630a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.f2507o;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r5) {
        if ((r5 instanceof zm) == false) goto L7;
        zm r3 = (zm) r5;
        int r4 = r3.f20127c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f20127c = r4 - Integer.MIN_VALUE;
    L8:
        Object r6 = r3.f20125a;
        Object r7 = IntrinsicsKt.g();
        int r8 = r3.f20127c;
        if (r8 == 0) goto L14;
        if (r8 != 1) goto L13;
        ResultKt.b(r6);
    L17:
        z21 r9 = (z21) r6;
        AppSetIdInfo r10 = null;
        if (r9 != null) goto L20;
        iv r11 = null;
    L26:
        if (r11 == null) goto L29;
        r10 = r11.f7377a;
    L29:
        return new u21(new ym(r10));
    L20:
        if ((r9 instanceof m21) == true) goto L22;
        r11 = (iv) ((u21) r9).f15767b;
        goto L26
    L22:
        return (m21) r9;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r6);
        x40 r12 = this.f630a;
        r3.f20127c = 1;
        r6 = r12.G(r3);
        if (r6 != r7) goto L17;
        return r7;
    L7:
        r3 = new zm(this, r5);
        goto L8
    }
}
