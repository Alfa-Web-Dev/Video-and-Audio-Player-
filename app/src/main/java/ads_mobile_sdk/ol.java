package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class ol extends lr {
    public ol(n03 r21, kd0 r22, r94 r23, CoroutineScope r24, fn r25, s24 r26, BaseRequest r27, ma3 r28, long r29, int r31, l2 r32, p00 r33, ik3 r34, String r35, ia1 r36, n03 r37, n03 r38) {
        Intrinsics.h(r21, "adComponentProvider");
        Intrinsics.h(r22, "csiTicker");
        Intrinsics.h(r23, "webViewFactory");
        Intrinsics.h(r24, "uiScope");
        Intrinsics.h(r25, "appSettings");
        Intrinsics.h(r26, "traceMetaSet");
        Intrinsics.h(r27, "baseRequest");
        Intrinsics.h(r28, "requestType");
        Intrinsics.h(r32, "adConfiguration");
        Intrinsics.h(r33, "commonConfiguration");
        Intrinsics.h(r34, "serverTransaction");
        Intrinsics.h(r35, "renderId");
        Intrinsics.h(r36, "htmlUtil");
        Intrinsics.h(r37, "placementIdWrapperProvider");
        Intrinsics.h(r38, "impressionDataWrapperProvider");
        Object r3 = r37.get();
        Intrinsics.g(r3, "get(...)");
        is2 r18 = (is2) r3;
        Object r4 = r38.get();
        Intrinsics.g(r4, "get(...)");
        super(r21, r22, r23, r24, r36, r25, r26, r27, r28, r29, r31, r32, r33, r34, r35, r18, (ic1) r4);
    }
}
