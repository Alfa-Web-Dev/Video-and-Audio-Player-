package ads_mobile_sdk;

import android.os.Bundle;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ql3 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x40 f13142a;

    public ql3(x40 r3) {
        Intrinsics.h(r3, "consentManager");
        this.f13142a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.f2513u;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r5) {
        if ((r5 instanceof pl3) == false) goto L7;
        pl3 r3 = (pl3) r5;
        int r4 = r3.f12477c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f12477c = r4 - Integer.MIN_VALUE;
    L8:
        Object r6 = r3.f12475a;
        Object r7 = IntrinsicsKt.g();
        int r8 = r3.f12477c;
        if (r8 == 0) goto L14;
        if (r8 != 1) goto L13;
        ResultKt.b(r6);
    L18:
        return new u21(new ol3((Bundle) r6));
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r6);
        x40 r9 = this.f13142a;
        r3.f12477c = 1;
        r9.getClass();
        r6 = x40.c(r9, r3);
        if (r6 != r7) goto L18;
        return r7;
    L7:
        r3 = new pl3(this, r5);
        goto L8
    }
}
