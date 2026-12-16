package com.google.ads.mediation.pangle;

import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.google.android.gms.ads.mediation.MediationAdConfiguration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class PangleRequestHelper {

    @VisibleForTesting
    public static final String ADMOB_WATERMARK_KEY = "admob_watermark";

    public static void setWatermarkString(PAGRequest r3, String r4, MediationAdConfiguration r5) {
        if (TextUtils.isEmpty(r4) == true) goto L13;
        String r6 = r5.getWatermark();
        if (TextUtils.isEmpty(r6) == false) goto L8;
        return;
    L8:
        Map<String, Object> r7 = r3.getExtraInfo();
        if (r7 != null) goto L11;
        r7 = new HashMap();
    L11:
        r7.put(ADMOB_WATERMARK_KEY, r6);
        r3.setExtraInfo(r7);
        return;
    }
}
