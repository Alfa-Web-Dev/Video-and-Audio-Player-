package ads_mobile_sdk;

import com.google.android.gms.ads.AdSize;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class uy1 {
    public static AdSize a(int r8, int r9, String r10, boolean r11, boolean r12, int r13) {
        Intrinsics.h(r10, "formatString");
        return new AdSize(r8, r9, r10, r11, r12, r13);
    }
}
