package ads_mobile_sdk;

import android.content.Context;
import java.util.Optional;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.optionals.OptionalsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class ad4 extends ot {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Optional f358q;

    public ad4(Context r12, CoroutineScope r13, xc4 r14, dq0 r15, Optional r16, zy r17, iz0 r18, ma3 r19, i0 r20, l2 r21) {
        Intrinsics.h(r12, "context");
        Intrinsics.h(r13, "uiScope");
        Intrinsics.h(r14, "webViewViewabilityEventEmitter");
        Intrinsics.h(r15, "displayUtil");
        Intrinsics.h(r16, "optionalWebView");
        Intrinsics.h(r17, "clock");
        Intrinsics.h(r18, "flags");
        Intrinsics.h(r19, "requestType");
        Intrinsics.h(r20, "activityTracker");
        Intrinsics.h(r21, "adConfiguration");
        super(r12, r13, r14, r15, r17, r18, r19, r20, r21);
        this.f358q = r16;
        d61 r3 = (d61) OptionalsKt.b(r16);
        c(r3);
        if (r3 == null) goto L6;
        a(r3);
        return;
    }

    @Override // ads_mobile_sdk.ot
    public final Object a(k84 r3, kt r4) {
        d61 r5 = (d61) OptionalsKt.b(this.f358q);
        if (r5 == null) goto L10;
        Object r6 = r5.a(r3.f8440b, r4);
        if (r6 != IntrinsicsKt.g()) goto L8;
        return r6;
    L8:
        return Unit.f86163a;
    L10:
        return Unit.f86163a;
    }
}
