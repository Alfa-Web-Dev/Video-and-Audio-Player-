package com.unity3d.services.core.misc;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.unity3d.services.core.log.DeviceLog;

/* JADX INFO: loaded from: classes6.dex */
public class ViewUtilities {
    public ViewUtilities() {
    }

    public static float dpFromPx(Context r3, float r4) {
        return r4 / r3.getResources().getDisplayMetrics().density;
    }

    public static float pxFromDp(Context r3, float r4) {
        return r4 * r3.getResources().getDisplayMetrics().density;
    }

    public static void removeViewFromParent(View r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.getParent() == null) goto L13;
        ((ViewGroup) r3.getParent()).removeView(r3);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        DeviceLog.exception("Error while removing view from it's parent", e);
        return;
    }

    public static void setBackground(View r3, Drawable r4) {
        View.class.getMethod("setBackground", new Class[]{Drawable.class}).invoke(r3, new Object[]{r4});     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        DeviceLog.exception("Couldn't runsetBackground", e);
    }
}
