package com.unity3d.ads.core.extensions;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0003"}, d2 = {"removeViewFromParent", "", "Landroid/view/View;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ViewExtensionsKt {
    public static final void removeViewFromParent(@Nullable View r3) {
        ViewGroup r4 = null;
        if (r3 == null) goto L5;
        ViewParent r5 = r3.getParent();
    L7:
        if ((r5 instanceof ViewGroup) == false) goto L9;
        r4 = (ViewGroup) r5;
    L9:
        if (r4 == null) goto L12;
        r4.removeView(r3);
        return;
    L12:
        return;
    L5:
        r5 = null;
        goto L7
    }
}
