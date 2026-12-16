package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.NinePatchDrawable;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"AppCompatCustomView"})
public class qam extends com.bytedance.sdk.openadsdk.core.jdl.sh {
    private int nf;
    private int qam;

    public qam(Context r3) {
        super(r3);
        this.qam = 0;
        this.nf = 0;
    }

    private Paint getPaint() {
        Paint r3 = new Paint();
        r3.setAntiAlias(true);
        r3.setFilterBitmap(true);
        r3.setDither(true);
        return r3;
    }

    private int getRadius() {
        if (this.qam != 0) goto L6;
        this.qam = getWidth();
    L6:
        if (this.nf != 0) goto L8;
        this.nf = getHeight();
    L8:
        int r3 = this.qam;
        int r4 = this.nf;
        if (r3 < r4) goto L13;
        r3 = r4;
    L13:
        return r3 / 2;
    }

    private boolean nf() {
        if (getDrawable().getClass() != NinePatchDrawable.class) goto L5;
        return true;
    L5:
        if ((getDrawable() instanceof BitmapDrawable) == true) goto L7;
        return false;
    L7:
        if (((BitmapDrawable) getDrawable()).getBitmap() == null) goto L14;
        return false;
    L14:
        return true;
    }

    private boolean qam() {
        if (getDrawable() != null) goto L5;
        return true;
    L5:
        if (getWidth() != 0) goto L7;
        return true;
    L7:
        if (getHeight() == 0) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r8) {
        if (qam() == true) goto L30;
        measure(0, 0);
        if (nf() == false) goto L28;
        return;
    L28:
        Bitmap r4 = ((BitmapDrawable) getDrawable()).getBitmap().copy(Bitmap.Config.ARGB_8888, true);     // Catch: Throwable -> L11
    L13:
        if (r4 != null) goto L16;
        super.onDraw(r8);
        return;
    L16:
        int r5 = getRadius();
        Bitmap r3 = qam(r4, r5);     // Catch: Throwable -> L19
    L21:
        if (r3 != null) goto L24;
        super.onDraw(r8);
        return;
    L24:
        r8.drawBitmap(r3, (this.qam / 2) - r5, (this.nf / 2) - r5, null);
        return;
    L19:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9", "eOE/mwauQPE=", "VOAJhwKr", 58);
        r3 = null;
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9", "eOE/mwauQPE=", "VOAJhwKr", 48);
        r4 = null;
        goto L13
    }

    private Bitmap qam(Bitmap r7, int r8) {
        int r9 = r8 * 2;
        int r3 = r7.getWidth();
        int r4 = r7.getHeight();
        if (r4 <= r3) goto L5;
        Bitmap r5 = Bitmap.createBitmap(r7, 0, (r4 - r3) / 2, r3, r3);
    L8:
        if (r5 == null) goto L12;
        r7 = r5;
    L12:
        if (r7.getWidth() == r9) goto L14;
    L15:
        r7 = Bitmap.createScaledBitmap(r7, r9, r9, true);
    L16:
        Bitmap r10 = Bitmap.createBitmap(r7.getWidth(), r7.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas r6 = new Canvas(r10);
        Paint r11 = getPaint();
        Rect r12 = new Rect(0, 0, r7.getWidth(), r7.getHeight());
        r6.drawARGB(0, 0, 0, 0);
        r6.drawCircle(r7.getWidth() / 2, r7.getHeight() / 2, r7.getWidth() / 2, r11);
        r11.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        r6.drawBitmap(r7, r12, r12, r11);
        return r10;
    L14:
        if (r7.getHeight() == r9) goto L16;
    L5:
        if (r4 >= r3) goto L7;
        r5 = Bitmap.createBitmap(r7, (r3 - r4) / 2, 0, r4, r4);
        goto L8
    L7:
        r5 = null;
        goto L8
    }
}
