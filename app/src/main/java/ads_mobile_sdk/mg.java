package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterStatus;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.AdapterVersionData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class mg implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final eg f10251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f10252b;

    public mg(iz0 r3, eg r4) {
        Intrinsics.h(r3, "flags");
        Intrinsics.h(r4, "adapterInitializer");
        this.f10251a = r4;
        this.f10252b = r3.j0();
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.f2493c;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r7) {
        if ((r7 instanceof lg) == false) goto L7;
        lg r3 = (lg) r7;
        int r4 = r3.f9392e;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f9392e = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f9390c;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f9392e;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        LinkedHashMap r9 = r3.f9389b;
        mg r10 = r3.f9388a;
        ResultKt.b(r8);
    L22:
        Map r11 = (Map) r8;
        Iterator r12 = r10.f10252b.iterator();
    L24:
        if (r12.hasNext() == false) goto L41;
        String r13 = (String) r12.next();
        pe r14 = (pe) r11.get(r13);
        if (r14 == null) goto L31;
        AdapterStatus r15 = r14.f12293a;
        if (r15 == null) goto L31;
        AdapterStatus.InitializationState r16 = r15.getInitializationState();
        if (r16 == null) goto L31;
    L32:
        pe r17 = (pe) r11.get(r13);
        if (r17 == null) goto L35;
        AdapterVersionData r18 = r17.f12294b;
    L37:
        if (r16 != AdapterStatus.InitializationState.f33835d) goto L24;
        if (r18 == null) goto L24;
        r9.put(r13, r18);
        goto L24
    L35:
        r18 = null;
    L31:
        r16 = AdapterStatus.InitializationState.f33833b;
        goto L32
    L41:
        return new u21(new kg(r9));
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r8);
        if (this.f10252b.isEmpty() == true) goto L17;
        LinkedHashMap r19 = new LinkedHashMap();
        eg r20 = this.f10251a;
        r3.f9388a = this;
        r3.f9389b = r19;
        r3.f9392e = 1;
        r20.getClass();
        Object r21 = eg.a(r20, r3);
        if (r21 != r5) goto L21;
        return r5;
    L21:
        r9 = r19;
        r8 = r21;
        r10 = this;
        goto L22
    L17:
        return new u21(new kg(MapsKt.j()));
    L7:
        r3 = new lg(this, r7);
        goto L8
    }
}
