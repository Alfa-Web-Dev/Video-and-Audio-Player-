package com.malmstein.fenster.zoomable;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public final class MeasureHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference f51333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f51334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f51335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f51336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f51337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f51338f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f51339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f51340h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f51341i;

    public MeasureHelper(View r3) {
        this.f51341i = 0;
        this.f51333a = new WeakReference(r3);
    }

    public void a(int r11, int r12) {
        int r3 = this.f51338f;
        if (r3 == 90) goto L5;
        if (r3 == 270) goto L5;
    L6:
        int r4 = View.getDefaultSize(this.f51334b, r11);
        int r5 = View.getDefaultSize(this.f51335c, r12);
        if (this.f51341i != 3) goto L10;
    L83:
        this.f51339g = r11;
        this.f51340h = r12;
        return;
    L10:
        if (this.f51334b > 0) goto L12;
    L82:
        r11 = r4;
        r12 = r5;
        goto L83
    L12:
        if (this.f51335c <= 0) goto L82;
        int r6 = View.MeasureSpec.getMode(r11);
        r11 = View.MeasureSpec.getSize(r11);
        int r7 = View.MeasureSpec.getMode(r12);
        r12 = View.MeasureSpec.getSize(r12);
        if (r6 != Integer.MIN_VALUE) goto L53;
        if (r7 != Integer.MIN_VALUE) goto L53;
        float r8 = r11;
        float r9 = r12;
        float r10 = r8 / r9;
        int r13 = this.f51341i;
        if (r13 == 4) goto L30;
        if (r13 == 5) goto L24;
        float r14 = this.f51334b / this.f51335c;
        int r15 = this.f51336d;
        if (r15 <= 0) goto L37;
        int r16 = this.f51337e;
        if (r16 <= 0) goto L37;
        r14 = (r14 * r15) / r16;
    L37:
        if (r14 <= r10) goto L39;
        boolean r17 = true;
    L40:
        if (r13 == 0) goto L50;
        if (r13 == 1) goto L47;
        if (r13 == 4) goto L50;
        if (r13 == 5) goto L50;
        if (r17 == false) goto L46;
        r11 = Math.min(this.f51334b, r11);
        r12 = (int) (r11 / r14);
        goto L83
    L46:
        int r18 = Math.min(this.f51335c, r12);
        r12 = r18;
        r11 = (int) (r18 * r14);
        goto L83
    L47:
        if (r17 == false) goto L49;
    L48:
        r11 = (int) (r9 * r14);
    L49:
        r12 = (int) (r8 / r14);
    L50:
        if (r17 == false) goto L48;
    L39:
        r17 = false;
        goto L40
    L24:
        int r19 = this.f51338f;
        if (r19 == 90) goto L29;
        if (r19 == 270) goto L29;
        r14 = 1.3333334f;
    L29:
        r14 = 0.75f;
        goto L37
    L30:
        int r20 = this.f51338f;
        if (r20 == 90) goto L35;
        if (r20 == 270) goto L35;
        r14 = 1.7777778f;
    L35:
        r14 = 0.5625f;
    L53:
        if (r6 != 1073741824) goto L61;
        if (r7 != 1073741824) goto L61;
        int r21 = this.f51334b;
        int r22 = r21 * r12;
        int r23 = this.f51335c;
        if (r22 >= (r11 * r23)) goto L59;
        r11 = (r21 * r12) / r23;
        goto L83
    L59:
        if ((r21 * r12) <= (r11 * r23)) goto L83;
        r12 = (r23 * r11) / r21;
    L61:
        if (r6 != 1073741824) goto L67;
        int r24 = (this.f51335c * r11) / this.f51334b;
        if (r7 != Integer.MIN_VALUE) goto L66;
        if (r24 > r12) goto L83;
    L66:
        r12 = r24;
        goto L83
    L67:
        if (r7 != 1073741824) goto L73;
        int r25 = (this.f51334b * r12) / this.f51335c;
        if (r6 != Integer.MIN_VALUE) goto L72;
        if (r25 > r11) goto L83;
    L72:
        r11 = r25;
        goto L83
    L73:
        int r26 = this.f51334b;
        int r27 = this.f51335c;
        if (r7 != Integer.MIN_VALUE) goto L77;
        if (r27 <= r12) goto L77;
        int r28 = (r12 * r26) / r27;
    L78:
        if (r6 != Integer.MIN_VALUE) goto L81;
        if (r28 <= r11) goto L81;
        r12 = (r27 * r11) / r26;
    L81:
        r11 = r28;
    L77:
        r28 = r26;
        r12 = r27;
    L5:
        r12 = r11;
        r11 = r12;
        goto L6
    }

    public int b() {
        return this.f51340h;
    }

    public int c() {
        return this.f51339g;
    }

    public void d(int r3) {
        this.f51341i = r3;
    }

    public void e(int r3, int r4) {
        this.f51334b = r3;
        this.f51335c = r4;
    }
}
