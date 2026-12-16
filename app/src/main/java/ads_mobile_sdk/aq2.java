package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class aq2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f680a;

    public aq2(Map r3) {
        Intrinsics.h(r3, "componentFactories");
        this.f680a = r3;
    }

    public static /* synthetic */ Object a(aq2 r4, ma3 r5, BaseRequest r6, ek3 r7, l2 r8, int r9, Continuation r10) {
        if ((r10 instanceof zp2) == false) goto L7;
        zp2 r3 = (zp2) r10;
        int r11 = r3.f20186e;
        if ((r11 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f20186e = r11 - Integer.MIN_VALUE;
    L8:
        Object r12 = r3.f20184c;
        Object r13 = IntrinsicsKt.g();
        int r14 = r3.f20186e;
        if (r14 == 0) goto L14;
        if (r14 != 1) goto L13;
        am1 r15 = r3.f20183b;
        x63 r16 = r3.f20182a;
        ResultKt.b(r12);
        am1 r17 = r15;
    L29:
        z21 r18 = (z21) r12;
        if ((r18 instanceof m21) == false) goto L33;
        return r18;
    L33:
        if ((r18 instanceof u21) == false) goto L37;
        return new u21(new yp2(r16.b(), (ek3) ((u21) r18).a(), ((cm1) r17).a()));
    L37:
        throw new NoWhenBranchMatchedException();
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r12);
        m03 r19 = (m03) r4.f680a.get(r5);
        if (r19 == null) goto L17;
        eq1 r20 = (eq1) r19.get();
    L18:
        if (r20 == null) goto L20;
        z21 r21 = r20.a(r6, r8, g63.a(y63.a(r8), r8, r7.f3885b), r9);
        if ((r21 instanceof m21) == false) goto L25;
        return r21;
    L25:
        if ((r21 instanceof u21) == false) goto L39;
        r16 = (x63) ((u21) r21).a();
        am1 r22 = r16.a().a();
        r3.f20182a = r16;
        r3.f20183b = r22;
        r3.f20186e = 1;
        cm1 r23 = (cm1) r22;
        r12 = r23.a(r3);
        r17 = r23;
        if (r12 != r13) goto L29;
        return r13;
    L39:
        throw new NoWhenBranchMatchedException();
    L20:
        return new q21("No component factory for request type: " + r5);
    L17:
        r20 = null;
    L7:
        r3 = new zp2(r4, r10);
        goto L8
    }
}
