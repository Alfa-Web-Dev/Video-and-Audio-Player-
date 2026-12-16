package ads_mobile_sdk;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: loaded from: classes.dex */
public final class nn0 implements d71 {
    public nn0() {
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r7, Map r8, Continuation r9) {
        if (r8.keySet().contains("start") == false) goto L7;
        s61 r10 = r7.b();
        r10.f14227m.incrementAndGet();
        r10.d();
        return Unit.f86163a;
    L7:
        if (r8.keySet().contains("stop") == false) goto L11;
        s61 r11 = r7.b();
        r11.f14227m.decrementAndGet();
        r11.d();
        return Unit.f86163a;
    L11:
        if (r8.keySet().contains("cancel") == false) goto L15;
        s61 r12 = r7.b();
        r12.f14226l.set(true);
        BuildersKt.d(r12.f14217c, null, null, new k61(r12, null), 3, null);
        r12.d();
        Unit r13 = Unit.f86163a;
        IntrinsicsKt.g();
        return r13;
    L15:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18723i;
    }

    @Override // ads_mobile_sdk.d71
    public final boolean i() {
        return true;
    }
}
