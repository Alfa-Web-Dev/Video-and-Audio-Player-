package ads_mobile_sdk;

import com.google.common.io.BaseEncoding;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class t64 implements u50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x40 f15171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c24 f15172b;

    public t64(x40 r3, c24 r4) {
        Intrinsics.h(r3, "consentManager");
        Intrinsics.h(r4, "traceLogger");
        this.f15171a = r3;
        this.f15172b = r4;
    }

    @Override // ads_mobile_sdk.u50
    public final Object a(Map r5, Continuation r6) {
        if ((r6 instanceof s64) == false) goto L7;
        s64 r3 = (s64) r6;
        int r4 = r3.f14245d;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f14245d = r4 - Integer.MIN_VALUE;
    L8:
        Object r7 = r3.f14243b;
        Object r8 = IntrinsicsKt.g();
        int r9 = r3.f14245d;
        if (r9 == 0) goto L18;
        if (r9 != 1) goto L17;
        t64 r10 = r3.f14242a;
        ResultKt.b(r7);     // Catch: ps1 -> L14
    L27:
        return Unit.f86163a;
    L14:
        e = e;
    L30:
        f34.a(f34.f4247a, e);
        ((i24) r10.f15172b).a("Allowlist proto deserialization failed.", e);
        return Unit.f86163a;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        ResultKt.b(r7);
        String r11 = (String) r5.get("allowlist");
        if (r11 != null) goto L35;
        f34.a("Allowlist is missing from an updateAllowlist GMSG: " + r5, null, 6);
        return Unit.f86163a;
    L35:
        byte[] r12 = BaseEncoding.c().d(r11);     // Catch: IllegalArgumentException -> L32
        Intrinsics.g(r12, "decode(...)");     // Catch: IllegalArgumentException -> L32
        x40 r13 = this.f15171a;     // Catch: ps1 -> L28
        i20 r14 = i20.a(r12);     // Catch: ps1 -> L28
        Intrinsics.g(r14, "parseFrom(...)");     // Catch: ps1 -> L28
        r3.f14242a = this;     // Catch: ps1 -> L28
        r3.f14245d = 1;     // Catch: ps1 -> L28
        if (r13.b(r14, r3) != r8) goto L27;
        return r8;
    L28:
        e = e;
        r10 = this;
    L32:
        e = move-exception;
        f34.a(f34.f4247a, e);
        ((i24) this.f15172b).a("Allowlist gmsg param is not a valid encoded string.", e);
        return Unit.f86163a;
    L7:
        r3 = new s64(this, r6);
        goto L8
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18727m;
    }
}
