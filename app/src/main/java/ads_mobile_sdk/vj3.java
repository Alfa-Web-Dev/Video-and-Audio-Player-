package ads_mobile_sdk;

import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class vj3 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b92 f16895a;

    public vj3(b92 r3) {
        Intrinsics.h(r3, "nativeJavascriptEngine");
        this.f16895a = r3;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        JsonObject r6 = new JsonObject();
        Iterator r7 = r4.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        Map.Entry r8 = (Map.Entry) r7.next();
        r6.addProperty((String) r8.getKey(), (String) r8.getValue());
        goto L4
    L6:
        Object r9 = this.f16895a.a(r6, "sendMessageToNativeJs", r5);
        if (r9 != IntrinsicsKt.g()) goto L10;
        return r9;
    L10:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.U;
    }
}
