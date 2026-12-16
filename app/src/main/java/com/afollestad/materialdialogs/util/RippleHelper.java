package com.afollestad.materialdialogs.util;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(21)
public class RippleHelper {
    public static void a(Drawable r3, int r4) {
        if ((r3 instanceof RippleDrawable) == false) goto L6;
        ((RippleDrawable) r3).setColor(ColorStateList.valueOf(r4));
        return;
    }
}
