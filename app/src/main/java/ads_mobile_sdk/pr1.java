package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class pr1 extends lr {
    public pr1(String r20, l2 r21, ik3 r22, s24 r23, n03 r24, kd0 r25, r94 r26, p00 r27, BaseRequest r28, long r29, int r31, ma3 r32, CoroutineScope r33, fn r34, ia1 r35, n03 r36) {
        Intrinsics.h(r20, "renderId");
        Intrinsics.h(r21, "adConfiguration");
        Intrinsics.h(r22, "serverTransaction");
        Intrinsics.h(r23, "traceMetaSet");
        Intrinsics.h(r24, "adComponentProvider");
        Intrinsics.h(r25, "csiTicker");
        Intrinsics.h(r26, "webViewFactory");
        Intrinsics.h(r27, "commonConfiguration");
        Intrinsics.h(r28, "baseRequest");
        Intrinsics.h(r32, "requestType");
        Intrinsics.h(r33, "uiScope");
        Intrinsics.h(r34, "appSettings");
        Intrinsics.h(r35, "htmlUtil");
        Intrinsics.h(r36, "placementIdWrapperProvider");
        Object r3 = r36.get();
        Intrinsics.g(r3, "get(...)");
        super(r24, r25, r26, r33, r35, r34, r23, r28, r32, r29, r31, r21, r27, r22, r20, (is2) r3);
    }
}
