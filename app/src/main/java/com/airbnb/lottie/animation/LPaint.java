package com.airbnb.lottie.animation;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes2.dex */
public class LPaint extends Paint {
    public LPaint() {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int r5) {
        if (Build.VERSION.SDK_INT >= 30) goto L6;
        int r3 = getColor();
        setColor((MiscUtils.c(r5, 0, 255) << 24) | (r3 & ViewCompat.MEASURED_SIZE_MASK));
        return;
    L6:
        super.setAlpha(MiscUtils.c(r5, 0, 255));
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList r3) {
    }

    public LPaint(int r3) {
        super(r3);
    }

    public LPaint(PorterDuff.Mode r3) {
        setXfermode(new PorterDuffXfermode(r3));
    }

    public LPaint(int r3, PorterDuff.Mode r4) {
        super(r3);
        setXfermode(new PorterDuffXfermode(r4));
    }
}
