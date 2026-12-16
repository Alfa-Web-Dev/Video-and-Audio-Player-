package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem;
import com.google.common.base.Splitter;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class kb3 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ic3 f8495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l2 f8496b;

    public kb3(ic3 r3, l2 r4) {
        Intrinsics.h(r3, "rewardedEventEmitter");
        Intrinsics.h(r4, "adConfiguration");
        this.f8495a = r3;
        this.f8496b = r4;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        String r6 = (String) r4.get("action");
        if (r6 == null) goto L35;
        int r7 = r6.hashCode();
        if (r7 == 98615580) goto L28;
        if (r7 == 1385608094) goto L20;
        if (r7 != 2098866301) goto L35;
        if (r6.equals("video_complete") == false) goto L35;
        Object r8 = this.f8495a.h(r5);
        if (r8 != IntrinsicsKt.g()) goto L18;
        return r8;
    L18:
        return Unit.f86163a;
    L20:
        if (r6.equals("video_start") == false) goto L35;
        Object r9 = this.f8495a.n(r5);
        if (r9 != IntrinsicsKt.g()) goto L26;
        return r9;
    L26:
        return Unit.f86163a;
    L28:
        if (r6.equals("grant") == false) goto L35;
        Unit r10 = b(r4, r5);
        if (r10 != IntrinsicsKt.g()) goto L33;
        return r10;
    L33:
        return Unit.f86163a;
    L35:
        return Unit.f86163a;
    }

    public final Unit b(Map r5, Continuation r6) {
        RewardItem r3 = this.f8496b.f9048l0;
        if (r3 == null) goto L10;
        Object r7 = this.f8495a.a(r3, r6);
        if (r7 != IntrinsicsKt.g()) goto L9;
        return (Unit) r7;
    L9:
        return Unit.f86163a;
    L10:
        int r4 = 1;
        String r8 = (String) r5.get(RewardPlus.AMOUNT);     // Catch: NumberFormatException -> L15
        if (r8 == null) goto L17;
        r4 = Integer.parseInt(r8);     // Catch: NumberFormatException -> L15
    L17:
        String r9 = (String) r5.get("type");
        if (r9 != null) goto L20;
        r9 = "";
    L20:
        Object r10 = this.f8495a.a(new jb3(r4, r9), r6);
        if (r10 != IntrinsicsKt.g()) goto L25;
        return (Unit) r10;
    L25:
        return Unit.f86163a;
    L15:
        e = move-exception;
        Splitter r11 = j21.f7516a;
        j21.d("Unable to parse reward amount: " + e);
        goto L17
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18733s;
    }

    @Override // ads_mobile_sdk.d71
    public final boolean i() {
        return true;
    }
}
