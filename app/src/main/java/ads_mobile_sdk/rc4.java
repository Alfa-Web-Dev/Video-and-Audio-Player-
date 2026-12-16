package ads_mobile_sdk;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class rc4 {
    public static tc4 a(Context r8, AdSize r9) {
        Intrinsics.h(r8, "context");
        Intrinsics.h(r9, "adSize");
        int r3 = r9.f();
        int r4 = r9.c();
        boolean r10 = r9.i();
        if (r10 == false) goto L5;
        r3 = 320;
        r4 = 50;
    L5:
        Intrinsics.h(r8, "<this>");
        Intrinsics.h(r8, "<this>");
        DisplayMetrics r5 = r8.getResources().getDisplayMetrics();
        Intrinsics.g(r5, "getDisplayMetrics(...)");
        int r6 = (int) Math.ceil(TypedValue.applyDimension(1, r3, r5));
        Intrinsics.h(r8, "<this>");
        Intrinsics.h(r8, "<this>");
        DisplayMetrics r11 = r8.getResources().getDisplayMetrics();
        Intrinsics.g(r11, "getDisplayMetrics(...)");
        int r12 = (int) Math.ceil(TypedValue.applyDimension(1, r4, r11));
        if (r10 == false) goto L10;
        return new tc4(sc4.f14355c, r6, r12, true);
    L10:
        return new tc4(sc4.f14354b, r6, r12, 8);
    }
}
