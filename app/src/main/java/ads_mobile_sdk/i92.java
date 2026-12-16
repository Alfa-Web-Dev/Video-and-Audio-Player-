package ads_mobile_sdk;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i92 implements tk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b92 f6891a;

    public i92(b92 r3) {
        Intrinsics.h(r3, "nativeJavascriptEngine");
        this.f6891a = r3;
    }

    @Override // ads_mobile_sdk.tk1
    public final Object a(Continuation r3) {
        Object r4 = this.f6891a.a(r3);
        if (r4 != IntrinsicsKt.g()) goto L6;
        return r4;
    L6:
        return Unit.f86163a;
    }
}
