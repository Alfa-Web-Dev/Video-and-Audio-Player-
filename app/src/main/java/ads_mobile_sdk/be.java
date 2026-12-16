package ads_mobile_sdk;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class be extends ot {
    public be(Context r12, CoroutineScope r13, wd r14, dq0 r15, View r16, zy r17, iz0 r18, ma3 r19, i0 r20, l2 r21) {
        Intrinsics.h(r12, "context");
        Intrinsics.h(r13, "uiScope");
        Intrinsics.h(r14, "adViewabilityEventEmitter");
        Intrinsics.h(r15, "displayUtil");
        Intrinsics.h(r16, "view");
        Intrinsics.h(r17, "clock");
        Intrinsics.h(r18, "flags");
        Intrinsics.h(r19, "requestType");
        Intrinsics.h(r20, "activityTracker");
        Intrinsics.h(r21, "adConfiguration");
        super(r12, r13, r14, r15, r17, r18, r19, r20, r21);
        c(r16);
        a(r16);
    }
}
