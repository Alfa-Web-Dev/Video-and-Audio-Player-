package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes.dex */
public final class q32 implements m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m2 f12763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r32 f12764b;

    public q32(m2 r3, r32 r4) {
        this.f12763a = r3;
        this.f12764b = r4;
    }

    @Override // ads_mobile_sdk.m2
    public final Object a(String r5, int r6, Continuation r7) {
        if ((r7 instanceof p32) == false) goto L7;
        p32 r3 = (p32) r7;
        int r4 = r3.f12055d;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f12055d = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f12053b;
        Object r9 = IntrinsicsKt.g();
        int r10 = r3.f12055d;
        if (r10 == 0) goto L14;
        if (r10 != 1) goto L13;
        q32 r11 = r3.f12052a;
        ResultKt.b(r8);
    L18:
        z21 r12 = (z21) r8;
        if ((r12 instanceof m21) == true) goto L21;
        Intrinsics.f(r12, "null cannot be cast to non-null type com.google.android.libraries.ads.mobile.sdk.internal.util.GmaResult.Success<T of com.google.android.libraries.ads.mobile.sdk.internal.util.GmaResult.Companion.returnIfError>");
        return new u21(new o32((Flow) ((u21) r12).f15767b, r11.f12764b));
    L21:
        return (m21) r12;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r8);
        m2 r13 = this.f12763a;
        r3.f12052a = this;
        r3.f12055d = 1;
        r8 = r13.a(r5, r6, r3);
        if (r8 != r9) goto L17;
        return r9;
    L17:
        r11 = this;
    L7:
        r3 = new p32(this, r7);
        goto L8
    }

    @Override // ads_mobile_sdk.m2
    public final boolean b() {
        return this.f12763a.b();
    }
}
