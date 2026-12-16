package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public interface el1 extends js0 {
    Object a(ik3 r3, l2 r4, ResponseInfo r5, Continuation r6);

    default Object a(m21 r3, ResponseInfo r4, Continuation r5) {
        return Unit.f86163a;
    }
}
