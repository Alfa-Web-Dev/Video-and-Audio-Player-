package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ga3 implements tk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ea3 f5438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BaseRequest f5439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ma3 f5440c;

    public ga3(ea3 r3, BaseRequest r4, ma3 r5) {
        Intrinsics.h(r3, "requestThrottlerV2");
        Intrinsics.h(r4, "baseRequest");
        Intrinsics.h(r5, "requestType");
        this.f5438a = r3;
        this.f5439b = r4;
        this.f5440c = r5;
    }

    @Override // ads_mobile_sdk.tk1
    public final Object t(Continuation r7) {
        if ((r7 instanceof fa3) == false) goto L7;
        fa3 r3 = (fa3) r7;
        int r4 = r3.f4458d;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f4458d = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f4456b;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f4458d;
        if (r6 == 0) goto L16;
        if (r6 == 1) goto L15;
        if (r6 != 2) goto L14;
        ResultKt.b(r8);
    L26:
        return Unit.f86163a;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        ga3 r9 = r3.f4455a;
        ResultKt.b(r8);
    L21:
        if (((yt0) r8) != yt0.f19344f) goto L28;
        ea3 r10 = r9.f5438a;
        String r11 = r9.f5439b.t();
        ma3 r12 = r9.f5440c;
        r3.f4455a = null;
        r3.f4458d = 2;
        r10.getClass();
        if (ea3.c(r10, r11, r12, r3) != r5) goto L26;
    L24:
        return r5;
    L28:
        return Unit.f86163a;
    L16:
        ResultKt.b(r8);
        ea3 r13 = this.f5438a;
        String r14 = this.f5439b.t();
        ma3 r15 = this.f5440c;
        r3.f4455a = this;
        r3.f4458d = 1;
        r13.getClass();
        r8 = ea3.a(r13, r14, r15, r3);
        if (r8 == r5) goto L24;
        r9 = this;
    L7:
        r3 = new fa3(this, r7);
        goto L8
    }
}
