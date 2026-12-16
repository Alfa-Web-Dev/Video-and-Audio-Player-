package me.zhanghai.android.materialprogressbar.internal;

import android.graphics.PorterDuff;

/* JADX INFO: loaded from: classes7.dex */
public class DrawableCompat {
    public DrawableCompat() {
    }

    public static PorterDuff.Mode parseTintMode(int r3, PorterDuff.Mode r4) {
        if (r3 == 3) goto L21;
        if (r3 == 5) goto L19;
        if (r3 == 9) goto L17;
        switch(r3) {
            case 14: goto L15;
            case 15: goto L13;
            case 16: goto L11;
            default: goto L9;
        };
    L9:
        return r4;
    L11:
        return PorterDuff.Mode.ADD;
    L13:
        return PorterDuff.Mode.SCREEN;
    L15:
        return PorterDuff.Mode.MULTIPLY;
    L17:
        return PorterDuff.Mode.SRC_ATOP;
    L19:
        return PorterDuff.Mode.SRC_IN;
    L21:
        return PorterDuff.Mode.SRC_OVER;
    }
}
