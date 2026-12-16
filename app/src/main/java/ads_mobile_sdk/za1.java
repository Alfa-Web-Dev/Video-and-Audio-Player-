package ads_mobile_sdk;

import java.net.URL;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class za1 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i21 f19779a;

    public za1(i21 r3) {
        Intrinsics.h(r3, "httpClient");
        this.f19779a = r3;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r5, Map r6, Continuation r7) {
        if ((r7 instanceof ya1) == false) goto L7;
        ya1 r8 = (ya1) r7;
        int r3 = r8.f18916c;
        if ((r3 & Integer.MIN_VALUE) == 0) goto L7;
        r8.f18916c = r3 - Integer.MIN_VALUE;
    L8:
        Object r9 = r8.f18914a;
        Object r4 = IntrinsicsKt.g();
        int r10 = r8.f18916c;
        if (r10 == 0) goto L17;
        if (r10 != 1) goto L16;
        ResultKt.b(r9);     // Catch: Exception -> L13
    L27:
    L26:
        return Unit.f86163a;
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        ResultKt.b(r9);
        String r11 = (String) r6.get("u");
        if (r11 != null) goto L21;
        f34.a("URL is missing from an httpTrack GMSG: " + r6, null, 6);
        return Unit.f86163a;
    L21:
        i21 r12 = this.f19779a;     // Catch: Exception -> L13
        URL r13 = new URL(r11);     // Catch: Exception -> L13
        r8.f18916c = 1;     // Catch: Exception -> L13
        if (i21.a(r12, r13, null, r8, 30) != r4) goto L27;
        return r4;
    L13:
        e = move-exception;
        f34.a(f34.f4247a, e);
    L7:
        r8 = new ya1(this, r7);
        goto L8
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18719g;
    }
}
