package com.bytedance.sdk.component.adexpress.dynamic.lej.qam;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes2.dex */
public class no implements View.OnTouchListener {
    private static int lej = 10;
    private int jdl;
    private float nf;
    private SoftReference<View> nih;
    private long no;
    private float qam;
    private final int qgq;
    private com.bytedance.sdk.component.adexpress.dynamic.lej.qgq sh;
    private RectF wc;
    private final int xi;

    static {
    }

    public no(com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r3, int r4, final ViewGroup r5) {
        this.jdl = lej;
        this.wc = new RectF();
        this.no = 0;
        this.qgq = 200;
        this.xi = 3;
        this.nih = new SoftReference(null);
        this.sh = r3;
        if (r4 <= 0) goto L5;
        this.jdl = r4;
    L5:
        if (r5 == null) goto L8;
        r5.post(new AnonymousClass1(this, r5));
        return;
    }

    static /* synthetic */ SoftReference qam(no r3, SoftReference r4) {
        r3.nih = r4;
        return r4;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r7, MotionEvent r8) {
        int r9 = r8.getAction();
        if (r9 == 0) goto L33;
        if (r9 != 1) goto L34;
        RectF r10 = this.wc;
        if (r10 != null) goto L9;
    L12:
        float r11 = r8.getRawX();
        float r12 = r8.getRawY();
        float r3 = Math.abs(r11 - this.qam);
        float r13 = Math.abs(r12 - this.nf);
        int r4 = com.bytedance.sdk.component.adexpress.sh.no.nf(com.bytedance.sdk.component.adexpress.sh.qam(), Math.abs(r11 - this.qam));
        int r5 = lej;
        if (r3 < r5) goto L25;
        if (r13 < r5) goto L25;
        if (r11 <= this.qam) goto L34;
        if (r4 <= this.jdl) goto L34;
        com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r14 = this.sh;
        if (r14 == null) goto L34;
        r14.qam();
    L25:
        if ((System.currentTimeMillis() - this.no) >= 200) goto L27;
    L30:
        com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r15 = this.sh;
        if (r15 == null) goto L34;
        r15.qam();
        goto L34
    L27:
        if (r3 >= 3.0f) goto L34;
        if (r13 >= 3.0f) goto L34;
    L9:
        if (r10.contains(this.qam, this.nf) == true) goto L12;
        return false;
    L34:
        return true;
    L33:
        this.wc = qam(this.nih.get());
        this.qam = r8.getRawX();
        this.nf = r8.getRawY();
        this.no = System.currentTimeMillis();
        goto L34
    }

    private RectF qam(View r8) {
        if (r8 == null) goto L4;
        int[] r3 = new int[2];
        r8.getLocationOnScreen(r3);
        int r4 = r3[0];
        return new RectF(r4, r3[1], r4 + r8.getWidth(), r3[1] + r8.getHeight());
    L4:
        return new RectF();
    }
}
