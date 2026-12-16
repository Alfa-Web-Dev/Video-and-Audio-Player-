package ads_mobile_sdk;

import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class rc1 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final lo f13625a;

    public rc1(lo r3) {
        Intrinsics.h(r3, "appState");
        this.f13625a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.F;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r5) {
        if ((r5 instanceof qc1) == false) goto L7;
        qc1 r3 = (qc1) r5;
        int r4 = r3.f12968c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f12968c = r4 - Integer.MIN_VALUE;
    L8:
        Object r6 = r3.f12966a;
        Object r7 = IntrinsicsKt.g();
        int r8 = r3.f12968c;
        if (r8 == 0) goto L14;
        if (r8 != 1) goto L13;
        ResultKt.b(r6);
    L18:
        return new u21(new pc1((Map) r6));
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r6);
        lo r9 = this.f13625a;
        r3.f12968c = 1;
        r9.getClass();
        r6 = lo.a(r9, r3);
        if (r6 != r7) goto L18;
        return r7;
    L7:
        r3 = new qc1(this, r5);
        goto L8
    }
}
