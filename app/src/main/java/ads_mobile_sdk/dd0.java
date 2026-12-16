package ads_mobile_sdk;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class dd0 {
    public static final /* synthetic */ String a() {
        return b();
    }

    public static String b() {
        String r3 = Build.MANUFACTURER;
        String r4 = Build.MODEL;
        Intrinsics.e(r4);
        Intrinsics.e(r3);
        if (StringsKt.a0(r4, r3, false, 2, null) == false) goto L6;
        return r4;
    L6:
        return r3 + " " + r4;
    }
}
