package ads_mobile_sdk;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g4 extends jt2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d4 f5321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final iz0 f5322d;

    public g4(d4 r3, iz0 r4) {
        Intrinsics.h(r3, "adIdInfoSignalSource");
        Intrinsics.h(r4, "flags");
        this.f5321c = r3;
        this.f5322d = r4;
    }

    @Override // ads_mobile_sdk.gf1
    public final Object w(Continuation r8) {
        if ((r8 instanceof f4) == false) goto L7;
        f4 r3 = (f4) r8;
        int r4 = r3.f4250c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f4250c = r4 - Integer.MIN_VALUE;
    L8:
        Object r9 = r3.f4248a;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f4250c;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        ResultKt.b(r9);
    L21:
        z21 r10 = (z21) r9;
    L23:
        return new u21(Unit.f86163a);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r9);
        iz0 r11 = this.f5322d;
        r11.getClass();
        Intrinsics.h("gads:ad_id_init_enabled", "key");
        Boolean r7 = Boolean.TRUE;
        is r12 = ys.f19305b;
        if (((Boolean) r11.a("gads:ad_id_init_enabled", r7, r12)).booleanValue() == false) goto L23;
        iz0 r13 = this.f5322d;
        r13.getClass();
        Intrinsics.h("gads:ad_id_init_from_signal_source_enabled", "key");
        if (((Boolean) r13.a("gads:ad_id_init_from_signal_source_enabled", Boolean.FALSE, r12)).booleanValue() == true) goto L23;
        d4 r14 = this.f5321c;
        r3.f4250c = 1;
        r14.getClass();
        r9 = sv.a(r14, r3);
        if (r9 != r5) goto L21;
        return r5;
    L7:
        r3 = new f4(this, r8);
        goto L8
    }
}
