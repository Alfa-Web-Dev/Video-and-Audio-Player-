package com.google.firebase.dynamiclinks.internal;

import android.os.Bundle;
import android.text.TextUtils;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;

/* JADX INFO: loaded from: classes4.dex */
public class DynamicLinkUTMParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DynamicLinkData f43779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bundle f43780b;

    public DynamicLinkUTMParams(DynamicLinkData r3) {
        this.f43779a = r3;
        this.f43780b = b(r3);
    }

    private static void a(String r3, String r4, Bundle r5, Bundle r6) {
        String r7 = r5.getString(r3);
        if (TextUtils.isEmpty(r7) == true) goto L6;
        r6.putString(r4, r7);
        return;
    }

    private static Bundle b(DynamicLinkData r3) {
        Bundle r4 = new Bundle();
        if (r3 != null) goto L5;
    L14:
        return r4;
    L5:
        if (r3.y() == null) goto L14;
        Bundle r5 = r3.y().getBundle("scionData");
        if (r5 == null) goto L14;
        Bundle r6 = r5.getBundle("_cmp");
        if (r6 == null) goto L14;
        a("medium", "utm_medium", r6, r4);
        a("source", "utm_source", r6, r4);
        a(MBInterstitialActivity.INTENT_CAMAPIGN, "utm_campaign", r6, r4);
        goto L14
    }
}
