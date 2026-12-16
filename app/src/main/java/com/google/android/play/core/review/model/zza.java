package com.google.android.play.core.review.model;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zza {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f34626a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f34627b = null;

    static {
        HashMap r3 = new HashMap();
        f34626a = r3;
        HashMap r4 = new HashMap();
        f34627b = r4;
        r3.put(-1, "The Play Store app is either not installed or not the official version.");
        r3.put(-2, "Call first requestReviewFlow to get the ReviewInfo.");
        r3.put(-100, "Retry with an exponential backoff. Consider filing a bug if fails consistently.");
        r4.put(-1, "PLAY_STORE_NOT_FOUND");
        r4.put(-2, "INVALID_REQUEST");
        r4.put(-100, "INTERNAL_ERROR");
    }

    public static String a(int r3) {
        Map r4 = f34626a;
        Integer r5 = Integer.valueOf(r3);
        if (r4.containsKey(r5) == true) goto L7;
        return "";
    L7:
        return ((String) r4.get(r5)) + " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#" + ((String) f34627b.get(r5)) + ")";
    }
}
