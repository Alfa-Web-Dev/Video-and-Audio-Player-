package ads_mobile_sdk;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d73 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j83 f2595a;

    public d73(j83 r3) {
        Intrinsics.h(r3, "refreshListener");
        this.f2595a = r3;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        String r6 = (String) r4.get("action");
        if (Intrinsics.c(CampaignEx.JSON_NATIVE_VIDEO_PAUSE, r6) == false) goto L10;
        Object r7 = this.f2595a.a(true, r5);
        if (r7 != IntrinsicsKt.g()) goto L8;
        return r7;
    L8:
        return Unit.f86163a;
    L10:
        if (Intrinsics.c(CampaignEx.JSON_NATIVE_VIDEO_RESUME, r6) == false) goto L17;
        Object r8 = this.f2595a.c(true, r5);
        if (r8 != IntrinsicsKt.g()) goto L15;
        return r8;
    L15:
        return Unit.f86163a;
    L17:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18721h;
    }
}
