package ads_mobile_sdk;

import com.google.gson.JsonObject;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class zd0 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x40 f19827a;

    public zd0(x40 r3) {
        Intrinsics.h(r3, "consentManager");
        this.f19827a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.f2514v;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r5) {
        if ((r5 instanceof yd0) == false) goto L7;
        yd0 r3 = (yd0) r5;
        int r4 = r3.f18975c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f18975c = r4 - Integer.MIN_VALUE;
    L8:
        Object r6 = r3.f18973a;
        Object r7 = IntrinsicsKt.g();
        int r8 = r3.f18975c;
        if (r8 == 0) goto L14;
        if (r8 != 1) goto L13;
        ResultKt.b(r6);
    L18:
        return new u21(new xd0((JsonObject) r6));
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r6);
        x40 r9 = this.f19827a;
        r3.f18975c = 1;
        r9.getClass();
        r6 = x40.b(r9, r3);
        if (r6 != r7) goto L18;
        return r7;
    L7:
        r3 = new yd0(this, r5);
        goto L8
    }
}
