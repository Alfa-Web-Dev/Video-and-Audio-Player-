package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class sj2 {
    public static String a(View r3) {
        if (r3.isAttachedToWindow() == true) goto L6;
        return "notAttached";
    L6:
        int r4 = r3.getVisibility();
        if (r4 != 8) goto L11;
        return "viewGone";
    L11:
        if (r4 != 4) goto L14;
        return "viewInvisible";
    L14:
        if (r4 == 0) goto L18;
        return "viewNotVisible";
    L18:
        if (r3.getAlpha() != 0.0f) goto L21;
        return "viewAlphaZero";
    L21:
        return null;
    }

    public static float b(View r3) {
        return r3.getZ();
    }

    public static boolean c(View r3) {
        Context r4 = r3.getContext();
    L4:
        if ((r4 instanceof ContextWrapper) == false) goto L9;
        if ((r4 instanceof Activity) == true) goto L7;
        r4 = ((ContextWrapper) r4).getBaseContext();
        goto L4
    L7:
        Activity r5 = (Activity) r4;
    L10:
        if (r5 != null) goto L12;
        return false;
    L12:
        return r5.isInPictureInPictureMode();
    L9:
        r5 = null;
        goto L10
    }

    public static boolean d(View r3) {
        if (r3.isAttachedToWindow() == true) goto L6;
        return false;
    L6:
        if (r3.isShown() == true) goto L8;
        return false;
    L8:
        if (r3 == null) goto L16;
        if (r3.getAlpha() == 0.0f) goto L11;
        Object r4 = r3.getParent();
        if ((r4 instanceof View) == true) goto L14;
        r3 = null;
        goto L8
    L14:
        r3 = (View) r4;
        goto L8
    L11:
        return false;
    L16:
        return true;
    }
}
