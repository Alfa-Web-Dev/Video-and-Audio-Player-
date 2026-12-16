package ads_mobile_sdk;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class vr1 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e01 f17065a;

    public vr1(e01 r3) {
        Intrinsics.h(r3, "fullscreenContentGmsgHandler");
        this.f17065a = r3;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        boolean r6 = Intrinsics.c("1", r4.get("transparentBackground"));
        String r7 = (String) r4.get("blurRadius");
        if (r7 == null) goto L7;
        Integer r8 = StringsKt.y(r7);
        if (r8 == null) goto L7;
        int r9 = r8.intValue();
    L8:
        ((c11) this.f17065a).a(r9, r6);
        return Unit.f86163a;
    L7:
        r9 = 0;
        goto L8
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18729o;
    }
}
