package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import com.google.gson.JsonObject;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public interface sk1 {
    s24 a();

    Object a(Continuation r3);

    Unit a(ContinuationImpl r3);

    void a(ResponseInfo r3);

    l2 b();

    yx2 d();

    void destroy();

    double e();

    String f();

    JsonObject g();

    String getAdUnitId();

    ResponseInfo getResponseInfo();
}
