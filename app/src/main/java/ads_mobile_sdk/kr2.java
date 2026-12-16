package ads_mobile_sdk;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class kr2 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dq0 f8859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final iz0 f8860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fm3 f8861d;

    public kr2(Context r3, dq0 r4, iz0 r5, fm3 r6) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "displayUtil");
        Intrinsics.h(r5, "flags");
        Intrinsics.h(r6, "sharedSettingsDataStore");
        this.f8858a = r3;
        this.f8859b = r4;
        this.f8860c = r5;
        this.f8861d = r6;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.P;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r7) {
        if ((r7 instanceof jr2) == false) goto L7;
        jr2 r3 = (jr2) r7;
        int r4 = r3.f8079d;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f8079d = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f8077b;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f8079d;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        kr2 r9 = r3.f8076a;
        ResultKt.b(r8);
    L21:
        if (((Boolean) r8).booleanValue() == true) goto L33;
        int r10 = r9.f8859b.d(r9.f8858a).getResources().getConfiguration().orientation;
        if (r10 != 1) goto L26;
        hr2 r11 = hr2.f6535c;
    L31:
        return new u21(new ir2(r11));
    L26:
        if (r10 == 2) goto L28;
        r11 = hr2.f6534b;
        goto L31
    L28:
        r11 = hr2.f6536d;
    L33:
        return new u21(new ir2(hr2.f6534b));
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r8);
        iz0 r12 = this.f8860c;
        r12.getClass();
        Intrinsics.h("gads:phone_orientation:enabled", "key");
        if (((Boolean) r12.a("gads:phone_orientation:enabled", Boolean.FALSE, ys.f19305b)).booleanValue() == false) goto L33;
        fm3 r13 = this.f8861d;
        r3.f8076a = this;
        r3.f8079d = 1;
        r13.getClass();
        r8 = fm3.b(r13, r3);
        if (r8 != r5) goto L19;
        return r5;
    L19:
        r9 = this;
    L7:
        r3 = new jr2(this, r7);
        goto L8
    }
}
