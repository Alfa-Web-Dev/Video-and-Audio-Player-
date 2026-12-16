package com.bytedance.adsdk.nf.qam;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.nf.wc.jdl;

/* JADX INFO: loaded from: classes2.dex */
public class qam extends Paint {
    public qam() {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int r5) {
        if (Build.VERSION.SDK_INT >= 29) goto L6;
        int r3 = getColor();
        setColor((jdl.qam(r5, 0, 255) << 24) | (r3 & ViewCompat.MEASURED_SIZE_MASK));
        return;
    L6:
        super.setAlpha(jdl.qam(r5, 0, 255));
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList r3) {
    }

    public qam(int r3) {
        super(r3);
    }

    public qam(PorterDuff.Mode r3) {
        setXfermode(new PorterDuffXfermode(r3));
    }

    public qam(int r3, PorterDuff.Mode r4) {
        super(r3);
        setXfermode(new PorterDuffXfermode(r4));
    }
}
