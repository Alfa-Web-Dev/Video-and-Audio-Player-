package com.inmobi.media;

import ads_mobile_sdk.pl4;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class oo {
    public static boolean a(WebView r4, RenderProcessGoneDetail r5, String r6) {
        Intrinsics.h(r4, "view");
        Intrinsics.h(r6, "source");
        boolean r3 = false;
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return false;
    L5:
        Pair r7 = TuplesKt.a("source", r6);
        if (r5 == null) goto L8;
        r3 = pl4.a(r5);
    L8:
        Map r8 = MapsKt.p(new Pair[]{r7, TuplesKt.a("isCrashed", Boolean.valueOf(r3))});
        Wj r9 = Wj.f47662a;
        Wj.b("WebViewRenderProcessGoneEvent", r8, EnumC2790ak.f47917a);
        r4.destroy();
        return true;
    }
}
