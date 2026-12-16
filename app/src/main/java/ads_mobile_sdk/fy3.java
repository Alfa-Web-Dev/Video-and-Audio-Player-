package ads_mobile_sdk;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.libraries.ads.mobile.sdk.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class fy3 {
    public static String a(Context r3) {
        Intrinsics.h(r3, "context");
        String r4 = r3.getResources().getString(R.string.test_ad);     // Catch: Resources.NotFoundException -> L5
        Intrinsics.e(r4);     // Catch: Resources.NotFoundException -> L5
        return r4;
    L5:
        return "Test Ad";
    }
}
