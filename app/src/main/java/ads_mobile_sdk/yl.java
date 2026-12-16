package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes.dex */
public final class yl implements wl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m03 f19166a;

    public yl(n03 r3) {
        Intrinsics.h(r3, "componentProvider");
        this.f19166a = r3;
    }

    public final Object a(AdRequest r6, ma3 r7, s24 r8, boolean r9, h63 r10, fg1 r11, cc r12, Continuation r13) {
        if ((r13 instanceof xl) == false) goto L7;
        xl r3 = (xl) r13;
        int r4 = r3.f18459c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f18459c = r4 - Integer.MIN_VALUE;
    L8:
        Object r14 = r3.f18457a;
        Object r5 = IntrinsicsKt.g();
        int r15 = r3.f18459c;
        if (r15 == 0) goto L17;
        if (r15 == 1) goto L16;
        if (r15 != 2) goto L15;
        ResultKt.b(r14);
        return r14;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        ResultKt.b(r14);
    L20:
        r3.f18459c = 2;
        Object r16 = FlowKt.w((Flow) r14, r3);
        if (r16 != r5) goto L23;
    L22:
        return r5;
    L23:
        return r16;
    L17:
        ResultKt.b(r14);
        om1 r17 = (om1) ((ei0) ((om1) ((ei0) ((om1) this.f19166a.get())).a(r6))).a(r7);
        ei0 r18 = (ei0) r17;
        om1 r19 = (om1) r18.a(r8.f14148a);
        ei0 r20 = (ei0) r19;
        fl1 r21 = (fl1) ((ei0) ((om1) ((ei0) ((om1) ((ei0) ((om1) ((ei0) ((om1) ((ei0) ((om1) ((ei0) ((om1) ((ei0) ((om1) r20.a(r8.f14149b))).a(r9))).a(r10))).b(true))).a(r11))).a(r12))).c(false))).a().F0.get();
        r3.f18459c = 1;
        r14 = ((ll1) r21).a(r3);
        if (r14 != r5) goto L20;
    L7:
        r3 = new xl(this, r13);
        goto L8
    }
}
