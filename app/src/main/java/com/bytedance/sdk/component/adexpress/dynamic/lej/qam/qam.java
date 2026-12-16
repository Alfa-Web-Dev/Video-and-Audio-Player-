package com.bytedance.sdk.component.adexpress.dynamic.lej.qam;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes2.dex */
public class qam implements View.OnTouchListener {
    private static int lej = 10;
    private int jdl;
    private float nf;
    private SoftReference<ViewGroup> nih;
    private long no;
    private float qam;
    private final int qgq;
    private com.bytedance.sdk.component.adexpress.dynamic.lej.qgq sh;
    private RectF wc;
    private final int xi;

    static {
    }

    public qam(com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r3, int r4, final ViewGroup r5) {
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

    static /* synthetic */ SoftReference qam(qam r3, SoftReference r4) {
        r3.nih = r4;
        return r4;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r6, MotionEvent r7) {
        int r8 = r7.getAction();
        if (r8 == 0) goto L29;
        if (r8 != 1) goto L30;
        RectF r9 = this.wc;
        if (r9 != null) goto L9;
    L12:
        float r10 = r7.getRawX();
        float r11 = r7.getRawY();
        float r12 = Math.abs(r10 - this.qam);
        float r13 = Math.abs(r11 - this.nf);
        int r3 = this.jdl;
        if (r12 < r3) goto L21;
        if (r13 < r3) goto L21;
        com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r14 = this.sh;
        if (r14 == null) goto L30;
        r14.qam();
    L21:
        if ((System.currentTimeMillis() - this.no) >= 200) goto L23;
    L26:
        com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r15 = this.sh;
        if (r15 == null) goto L30;
        r15.qam();
        goto L30
    L23:
        if (r12 >= 3.0f) goto L30;
        if (r13 >= 3.0f) goto L30;
    L9:
        if (r9.contains(this.qam, this.nf) == true) goto L12;
        return false;
    L30:
        return true;
    L29:
        this.wc = qam(this.nih.get());
        this.qam = r7.getRawX();
        this.nf = r7.getRawY();
        this.no = System.currentTimeMillis();
        goto L30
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
