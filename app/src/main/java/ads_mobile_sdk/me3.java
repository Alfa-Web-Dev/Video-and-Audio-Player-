package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;
import java.util.List;
import java.util.Optional;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.optionals.OptionalsKt;

/* JADX INFO: loaded from: classes.dex */
public final class me3 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Optional f10223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Optional f10224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ee3 f10225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ma3 f10226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BaseRequest f10227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f10228f;

    public me3(iz0 r3, Optional r4, Optional r5, ee3 r6, ma3 r7, BaseRequest r8) {
        Intrinsics.h(r3, "flags");
        Intrinsics.h(r4, "optionalBannerRequest");
        Intrinsics.h(r5, "optionalSignalRequest");
        Intrinsics.h(r6, "rtbAdapterSignalCollector");
        Intrinsics.h(r7, "requestType");
        Intrinsics.h(r8, "adRequest");
        this.f10223a = r4;
        this.f10224b = r5;
        this.f10225c = r6;
        this.f10226d = r7;
        this.f10227e = r8;
        this.f10228f = r3.S0();
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.S;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r7) {
        if ((r7 instanceof le3) == false) goto L7;
        le3 r3 = (le3) r7;
        int r4 = r3.f9351c;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f9351c = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f9349a;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f9351c;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        ResultKt.b(r8);
    L28:
        return new u21(new ie3((List) r8));
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r8);
        SignalRequest r9 = (SignalRequest) OptionalsKt.b(this.f10224b);
        if (r9 != null) goto L17;
    L20:
        BannerRequest r10 = (BannerRequest) OptionalsKt.b(this.f10223a);
        if (r10 == null) goto L23;
        AdSize r11 = r10.getAdSize();
    L24:
        ee3 r12 = this.f10225c;
        ma3 r13 = this.f10226d;
        BaseRequest r14 = this.f10227e;
        r3.f9351c = 1;
        r8 = r12.a(r11, r13, r14, r3);
        if (r8 != r5) goto L28;
        return r5;
    L23:
        r11 = null;
        goto L24
    L17:
        if (this.f10228f.contains(String.valueOf(r9.E().getNumber())) == true) goto L20;
        return new u21(new ie3(CollectionsKt.n()));
    L7:
        r3 = new le3(this, r7);
        goto L8
    }
}
