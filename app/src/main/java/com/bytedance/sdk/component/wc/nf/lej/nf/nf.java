package com.bytedance.sdk.component.wc.nf.lej.nf;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.bytedance.sdk.component.wc.nf.lej.wc;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    public static final Bitmap.Config nf = null;
    public static final ImageView.ScaleType qam = null;
    private int jdl;
    private final Bitmap.Config lej;
    private final int nih;
    private final int no;
    private final ImageView.ScaleType qgq;
    private int sh;
    private final int wc;
    private final int xi;

    static {
        qam = ImageView.ScaleType.CENTER_INSIDE;
        nf = Bitmap.Config.ARGB_4444;
    }

    public nf(int r3, int r4, ImageView.ScaleType r5, Bitmap.Config r6, int r7, int r8) {
        this.xi = 1280;
        this.nih = 83886080;
        this.lej = r6;
        this.sh = r3;
        this.jdl = r4;
        this.qgq = r5;
        this.wc = r7;
        this.no = r8;
        qam(r3, r4);
    }

    private static int qam(int r4, int r5, int r6, int r7) {
        if (r4 != 0) goto L5;
        if (r5 != 0) goto L5;
        return r6;
    L5:
        if (r4 == 0) goto L7;
        if (r5 == 0) goto L15;
        double r3 = ((double) r7) / ((double) r6);
        double r8 = r5;
        if ((((double) r4) * r3) > r8) goto L13;
        return r4;
    L13:
        return (int) (r8 / r3);
    L15:
        return r4;
    L7:
        return (int) (r6 * (((double) r5) / ((double) r7)));
    }

    static int qam(int r4, int r5, int r6, int r7, int r8, int r9) {
        double r10 = Math.min(((double) r4) / ((double) r6), ((double) r5) / ((double) r7));
        if (r8 <= 0) goto L7;
        if (r9 <= 0) goto L7;
        r10 = Math.max(r10, Math.min(((double) Math.max(r4, r5)) / ((double) Math.max(r8, r9)), ((double) Math.min(r4, r5)) / ((double) Math.min(r8, r9))));
    L7:
        return Integer.highestOneBit((int) r10);
    }

    private float qam(int r3, int r4, int r5, int r6, int r7) {
        float r8 = r3;
        return Math.max(r6 / (r4 / r8), r7 / (r5 / r8));
    }

    public Bitmap qam(byte[] r12, wc r13) {
        if (r13 == null) goto L5;
        Context r3 = r13.qam();
        boolean r14 = r13.nf();
    L6:
        BitmapFactory.Options r4 = new BitmapFactory.Options();
        if (this.sh == 0) goto L9;
    L11:
        r4.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(r12, 0, r12.length, r4);
        int r5 = r4.outWidth;
        int r6 = r4.outHeight;
        int r7 = qam(this.sh, this.jdl, r5, r6);
        int r8 = qam(this.jdl, this.sh, r6, r5);
        r4.inJustDecodeBounds = false;
        int r9 = qam(r5, r6, r7, r8, this.wc, this.no);
        r4.inSampleSize = r9;
        float r10 = qam(r9, r5, r6, r7, r8);
        if (r10 > 0.0f) goto L14;
    L18:
        boolean r15 = false;
    L19:
        if (r15 == false) goto L21;
        r4.inScaled = true;
        r4.inDensity = Integer.MAX_VALUE;
        r4.inTargetDensity = Math.round(r10 * 2.1474836E9f);
    L21:
        Bitmap r16 = BitmapFactory.decodeByteArray(r12, 0, r12.length, r4);
        if (r15 == false) goto L25;
        if (r16 == null) goto L25;
        r16.setDensity(r3.getResources().getDisplayMetrics().densityDpi);
    L25:
        if (r16 != null) goto L27;
    L34:
        if (r16 != null) goto L36;
    L44:
        return r16;
    L36:
        if (r16.getByteCount() <= 83886080) goto L44;
        int r17 = r16.getWidth() / 2;
        int r11 = r16.getHeight() / 2;
        if (r17 <= 0) goto L44;
        if (r11 <= 0) goto L44;
        Bitmap r18 = Bitmap.createScaledBitmap(r16, r17, r11, true);
        if (r18 == r16) goto L43;
        r16.recycle();
    L43:
        return r18;
    L27:
        if (r16.getWidth() <= r7) goto L29;
    L30:
        Bitmap r19 = Bitmap.createScaledBitmap(r16, r7, r8, true);
        if (r19 == r16) goto L33;
        r16.recycle();
    L33:
        r16 = r19;
        goto L34
    L29:
        if (r16.getHeight() <= r8) goto L34;
    L14:
        if (r10 >= 1.0f) goto L18;
        if (r3 == null) goto L18;
        if (r14 == false) goto L18;
        r15 = true;
        goto L19
    L9:
        if (this.jdl != 0) goto L11;
        r4.inPreferredConfig = this.lej;
        r16 = BitmapFactory.decodeByteArray(r12, 0, r12.length, r4);
        goto L34
    L5:
        r3 = null;
        r14 = false;
        goto L6
    }

    private void qam(int r3, int r4) {
        if (r3 <= 1280) goto L10;
        if (r4 <= 1280) goto L10;
        if (r3 <= r4) goto L8;
        this.sh = 1280;
        this.jdl = (r4 * 1280) / r3;
        return;
    L8:
        this.sh = (r3 * 1280) / r4;
        this.jdl = 1280;
        return;
    L10:
        if (r3 <= 1280) goto L13;
        this.sh = 1280;
        this.jdl = (r4 * 1280) / r3;
        return;
    L13:
        if (r4 <= 1280) goto L16;
        this.sh = (r3 * 1280) / r4;
        this.jdl = 1280;
        return;
    }
}
