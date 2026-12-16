package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class nd3 extends q2 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final py3 f10770l;

    public nd3(py3 r14, s24 r15, BaseRequest r16, ma3 r17, long r18, int r20, l2 r21, p00 r22, ik3 r23, String r24, is2 r25) {
        Intrinsics.h(r14, "thirdPartyAdConfigurationRenderer");
        Intrinsics.h(r15, "traceMetaSet");
        Intrinsics.h(r16, "baseRequest");
        Intrinsics.h(r17, "requestType");
        Intrinsics.h(r21, "adConfiguration");
        Intrinsics.h(r22, "commonConfiguration");
        Intrinsics.h(r23, "serverTransaction");
        Intrinsics.h(r24, "renderId");
        Intrinsics.h(r25, "placementIdWrapper");
        super(r15, r16, r17, r18, r20, r21, r22, r23, r24, r25);
        this.f10770l = r14;
    }

    @Override // ads_mobile_sdk.q2
    public final Object a(boolean r3, Continuation r4) {
        return this.f10770l.a(true, r4);
    }

    @Override // ads_mobile_sdk.m2
    public final boolean b() {
        return this.f10770l.b();
    }
}
