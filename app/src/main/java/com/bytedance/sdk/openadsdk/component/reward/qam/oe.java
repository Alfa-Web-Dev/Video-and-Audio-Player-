package com.bytedance.sdk.openadsdk.component.reward.qam;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.Window;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.xb;
import com.bytedance.sdk.openadsdk.core.model.as;
import com.bytedance.sdk.openadsdk.utils.yfq;

/* JADX INFO: loaded from: classes3.dex */
public class oe {
    private boolean jdl;
    private as lej;
    private Activity nf;
    protected int qam;
    private int sh;

    public static class nf {
        private qam qam;

        public nf() {
        }

        private static boolean nf(View r3, int r4, int r5, int r6, int r7, float r8) {
            if (r3 != null) goto L6;
            return false;
        L6:
            if (r3.isAttachedToWindow() == true) goto L8;
            r3.isAttachedToWindow();
            return false;
        L8:
            if (r3.getPaddingLeft() == r4) goto L10;
        L15:
            r3.setPadding(r4, r5, r6, r7);
        L17:
            if (r8 != 100.0f) goto L23;
            r3.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            return true;
        L23:
            return true;
        L10:
            if (r3.getPaddingTop() != r5) goto L15;
            if (r3.getPaddingRight() != r6) goto L15;
            if (r3.getPaddingBottom() == r7) goto L17;
            goto L15
        }

        static /* synthetic */ void qam(View r3) {
            nf(r3);
        }

        static /* synthetic */ boolean qam(View r3, int r4, int r5, int r6, int r7, float r8) {
            return nf(r3, r4, r5, r6, r7, r8);
        }

        static /* synthetic */ int[] qam(Activity r3, View r4, int r5, boolean r6, boolean r7) {
            return nf(r3, r4, r5, r6, r7);
        }

        public void qam(Activity r3) {
            if (this.qam == null) goto L11;
            if (r3 == null) goto L12;
            Window r4 = r3.getWindow();
            if (r4 == null) goto L13;
            r4.getDecorView().removeOnLayoutChangeListener(this.qam);
            this.qam = null;
            return;
        L13:
            return;
        L12:
            return;
        }

        private static int[] nf(Activity r10, View r11, int r12, boolean r13, boolean r14) {
            int[] r3 = new int[5];
            if (r11 == null) goto L5;
            int r4 = r11.getPaddingLeft();
            int r5 = r11.getPaddingTop();
            int r6 = r11.getPaddingRight();
            int r7 = r11.getPaddingBottom();
        L7:
            if (r10 == null) goto L30;
            if (r11 == null) goto L30;
            if (r10.getResources() == null) goto L30;
            if (r10.getResources().getConfiguration() == null) goto L30;
            int r15 = r10.getResources().getConfiguration().orientation;
            int r16 = (int) yfq.qam();
            if (r12 != 1) goto L20;
            if (r15 != 1) goto L18;
        L17:
            r5 = r5 + r16;
            int r17 = 1;
        L28:
            r3[0] = r4;
            r3[1] = r5;
            r3[2] = r6;
            r3[3] = r7;
            r3[4] = r17;
            return r3;
        L18:
            r4 = r4 + r16;
        L19:
            r17 = 0;
            goto L28
        L20:
            if (r12 != 2) goto L19;
            if (r15 != 2) goto L27;
            if (r13 == false) goto L24;
            r4 = r4 + r16;
            r17 = 1;
        L25:
            if (r14 == false) goto L28;
        L24:
            r17 = 0;
            goto L25
        L27:
            r5 = r5 + r16;
        L30:
            r3[0] = r4;
            r3[1] = r5;
            r3[2] = r6;
            r3[3] = r7;
            r3[4] = 0;
            return r3;
        L5:
            r4 = 0;
            r5 = 0;
            r6 = 0;
            r7 = 0;
            goto L7
        }

        public void qam(final Activity r11, final int r12, final float r13) {
            if (this.qam != null) goto L35;
            if (r11 == null) goto L35;
            if (r11.getWindow() == null) goto L35;
        L27:
            e = e;
        L29:
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuRenhSlJnbvI5QEuXuDs0nFWIkfkClf6iSbBJ1tzZVZw1ie", "WuongBCoTcKDRcVrhRS3GFrqKZwNuw==", 402);
            return;
        L9:
            if (com.bytedance.sdk.openadsdk.core.xi.nf.qam.nf(r11) == true) goto L35;
            boolean r3 = true;
            if (com.bytedance.sdk.openadsdk.core.xp.sh().bko() != 1) goto L14;
        L13:
            final boolean r9 = r3;
            final boolean r8 = yfq.sh(r11);     // Catch: Exception -> L27
            if (r8 == true) goto L19;
            if (r9 == false) goto L35;
        L19:
            final View r5 = r11.getWindow().getDecorView();     // Catch: Exception -> L27
            qam r4 = new AnonymousClass1(this, r11, r5, r12, r13, r8, r9);     // Catch: Exception -> L25
            this.qam = r4;     // Catch: Exception -> L25
            if (r5 == null) goto L36;
            r5.addOnLayoutChangeListener(r4);     // Catch: Exception -> L25
            return;
        L36:
            return;
        L25:
            e = e;
            goto L29
        L14:
            r3 = false;
        }

        private static void nf(View r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            r4.setPadding(r4.getPaddingLeft(), 0, r4.getPaddingRight(), r4.getPaddingBottom());
        }
    }

    private static abstract class qam implements View.OnLayoutChangeListener {
        private int nf;
        private int qam;

        private qam() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
            int r12 = r6 - r4;
            int r13 = r7 - r5;
            if (r12 == this.qam) goto L5;
        L8:
            this.qam = r12;
            this.nf = r13;
            qam(r12, r13);
            return;
        L5:
            if (r13 != this.nf) goto L8;
        }

        abstract void qam(int r3, int r4);

        /* synthetic */ qam(AnonymousClass1 r3) {
            this();
        }
    }

    public oe(com.bytedance.sdk.openadsdk.component.reward.qam.nf r7) {
        this(r7.il, r7.nf, r7.ge, r7.aqc, r7);
    }

    private float lej() {
        return yfq.lej(this.nf, yfq.cd(this.nf));
    }

    private static boolean qam(int r3, int r4) {
        if (r3 != 2) goto L7;
        if (r4 != 2) goto L9;
        return true;
    L9:
        return false;
    L7:
        return false;
    }

    private float sh() {
        return yfq.lej(this.nf, yfq.mug(this.nf));
    }

    public void nf() {
        yfq.nf(this.nf);
        this.nf.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new AnonymousClass2(this));
    }

    public oe(Activity r3, as r4, int r5, boolean r6, com.bytedance.sdk.openadsdk.component.reward.qam.nf r7) {
        this.qam = 0;
        this.nf = r3;
        this.lej = r4;
        this.jdl = r6;
        if (r7 == null) goto L5;
        qam(r7);
        r5 = r7.ge;
    L5:
        this.sh = r5;
        this.qam = yfq.lej(r3, yfq.qam());     // Catch: Throwable -> L9
        if (r3.getWindow().hasFeature(1) == true) goto L11;
        r3.requestWindowFeature(1);     // Catch: Throwable -> L9
    L11:
        r3.getWindow().addFlags(16777344);     // Catch: Throwable -> L9
        if (this.sh != 2) goto L14;
    L17:
        r3.getWindow().addFlags(1024);     // Catch: Throwable -> L9
        return;
    L14:
        if (yfq.sh(r3) == false) goto L17;
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuRenhSlJnbvI5QEuXs=", "B+cjnBfi", 68);
        Log.e("TTAD.RFSM", "init: ", th);
    }

    static /* synthetic */ int qam(Activity r3, int r4) {
        return nf(r3, r4);
    }

    private static int nf(Activity r3, int r4) {
        int r5 = r3.getResources().getConfiguration().orientation;
        View r6 = r3.getWindow().getDecorView();
        if (qam(r4, r5) == false) goto L6;
        int r7 = r6.getWidth();
        return Math.abs(yfq.cd(r3) - r7);
    L6:
        int r8 = r6.getHeight();
        return Math.abs(yfq.mug(r3) - r8);
    }

    static /* synthetic */ Activity qam(oe r3) {
        return r3.nf;
    }

    public void qam(xb r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        r4.postDelayed(new AnonymousClass1(this), 300);
    }

    private void qam(com.bytedance.sdk.openadsdk.component.reward.qam.nf r3) {
        r3.sum = r3.nf.nh();
        r3.ge = qam(r3.il, r3.nf);
    }

    public static int qam(Activity r3, as r4) {
        if (26 != Build.VERSION.SDK_INT) goto L17;
        Configuration r5 = null;
        if (r3 == null) goto L7;
        Resources r6 = r3.getResources();
    L8:
        if (r6 == null) goto L10;
        r5 = r6.getConfiguration();
    L10:
        if (r5 != null) goto L12;
        return 1;
    L12:
        if (r5.orientation != 1) goto L14;
        return 1;
    L14:
        return 2;
    L7:
        r6 = null;
        goto L8
    L17:
        if (r4 != null) goto L19;
        return 1;
    L19:
        return r4.qlh();
    }

    private static float[] nf(int r11, Activity r12, as r13) {
        float[] r3 = new float[2];
        if (r12 != null) goto L5;
    L59:
        return r3;
    L5:
        if (r12.getWindow() == null) goto L59;
        View r4 = r12.getWindow().getDecorView();
        int r5 = r4.getPaddingLeft();
        int r6 = r4.getPaddingTop();
        if (r5 != 0) goto L11;
        if (r6 != 0) goto L11;
        boolean r7 = true;
    L13:
        if (com.bytedance.sdk.openadsdk.core.xp.sh().bko() != 1) goto L15;
        boolean r8 = true;
    L16:
        boolean r9 = yfq.sh(r12);
        if (r7 == false) goto L23;
        if (r8 == true) goto L21;
        if (r9 == false) goto L23;
    L21:
        if (nf(r12, r11) != 0) goto L23;
        int[] r10 = nf.qam(r12, r4, r11, r9, r8);
        int r14 = r10[0];
        r6 = r10[1];
        r5 = r14;
    L23:
        r4.getWidth();
        r4.getHeight();
        int r15 = Build.VERSION.SDK_INT;
        if (r15 < 35) goto L29;
        if (r13 == null) goto L29;
        if (r13.nh() != 100.0f) goto L29;
        r3[0] = r4.getWidth() - r5;
        r3[1] = r4.getHeight() - r6;
    L30:
        r3[0] = yfq.lej(r12, r3[0]);
        float r16 = yfq.lej(r12, r3[1]);
        r3[1] = r16;
        if (r3[0] >= 10.0f) goto L33;
    L34:
        r3 = com.bytedance.sdk.openadsdk.core.xi.nf.qam.qam(r12, yfq.lej(r12, yfq.qam()), r11);
    L36:
        if (r15 != 26) goto L38;
    L58:
        float r17 = r3[0];
        float r18 = r3[1];
        goto L59
    L38:
        if (r15 == 27) goto L58;
        if (r12.getResources() != null) goto L43;
    L56:
        float r19 = r3[0];
        float r110 = r3[1];
        return r3;
    L43:
        if (r12.getResources().getConfiguration() == null) goto L56;
        if (r12.getResources().getConfiguration().orientation != 2) goto L47;
        int r111 = 2;
    L48:
        if (r111 == r11) goto L56;
        if (r11 != 2) goto L53;
        float r112 = r3[0];
        float r113 = r3[1];
        if (r112 >= r113) goto L56;
        r3[1] = r112;
        r3[0] = r113;
        goto L56
    L53:
        float r114 = r3[0];
        float r115 = r3[1];
        if (r114 <= r115) goto L56;
        r3[1] = r114;
        r3[0] = r115;
        goto L56
    L47:
        r111 = 1;
        goto L48
    L33:
        if (r16 >= 10.0f) goto L36;
    L29:
        r3[0] = r4.getWidth() - (r5 * 2);
        r3[1] = r4.getHeight() - (r6 * 2);
        goto L30
    L15:
        r8 = false;
    L11:
        r7 = false;
        goto L13
    }

    public void qam(com.bytedance.sdk.openadsdk.component.reward.qam.nf r10, boolean r11) {
        int r3 = 0;
        if (com.bytedance.sdk.openadsdk.core.xi.nf.qam.nf(this.nf) == false) goto L6;
        float[] r12 = qam(this.nf, this.sh, true);
        r10.vkm = (int) r12[0];
        r10.cnh = (int) r12[1];
        return;
    L6:
        qam();
        float r4 = lej();
        float r5 = sh();
        if (this.sh != 2) goto L9;
        float r6 = Math.max(r4, r5);
        float r7 = Math.min(r4, r5);
    L10:
        int r8 = yfq.lej(this.nf, yfq.qam());
        if (this.sh == 2) goto L16;
        if (yfq.sh(this.nf) == false) goto L18;
        r7 = r7 - r8;
    L18:
        if (r11 == false) goto L21;
        r10.vkm = (int) r6;
        r10.cnh = (int) r7;
        return;
    L21:
        int r9 = 20;
        if (this.sh == 2) goto L28;
        float r13 = r10.sum;
        if (r13 != 0.0f) goto L26;
    L33:
        int r14 = 0;
        int r15 = 0;
        r9 = 0;
    L34:
        float r16 = r3;
        float r17 = r9;
        r10.vkm = (int) ((r6 - r16) - r17);
        float r18 = r14;
        float r19 = r15;
        r10.cnh = (int) ((r7 - r18) - r19);
        com.bytedance.sdk.openadsdk.activity.single.qgq r110 = r10.cux;
        if (r110 != null) goto L37;
    L39:
        int r111 = yfq.nf(this.nf, r18);
        int r112 = yfq.nf(this.nf, r19);
        this.nf.getWindow().getDecorView().setPadding(yfq.nf(this.nf, r16), r111, yfq.nf(this.nf, r17), r112);
        return;
    L37:
        if (r110.nih == 0) goto L39;
        return;
    L26:
        if (r13 == 100.0f) goto L33;
        r14 = (int) Math.max((r7 - (((r6 - 20.0f) - 20.0f) / r13)) / 2.0f, 0.0f);
        r15 = r14;
        r3 = 20;
        goto L34
    L28:
        float r113 = r10.sum;
        if (r113 == 0.0f) goto L33;
        if (r113 == 100.0f) goto L33;
        r3 = (int) Math.max((r6 - (((r7 - 20.0f) - 20.0f) * r113)) / 2.0f, 0.0f);
        r14 = 20;
        r15 = 20;
        r9 = r3;
        goto L34
    L16:
        if (yfq.sh(this.nf) == false) goto L18;
        r6 = r6 - r8;
        goto L18
    L9:
        r6 = Math.min(r4, r5);
        r7 = Math.max(r4, r5);
        goto L10
    }

    public void qam() {
        bb.qam(this.nf, this.sh, this.jdl, 1);
    }

    public float[] qam(int r3) {
        if (com.bytedance.sdk.openadsdk.core.xi.nf.qam.nf(this.nf) == false) goto L7;
        return qam(this.nf, r3, true);
    L7:
        return qam(r3, this.nf, this.lej);
    }

    public static float[] qam(int r3, Activity r4, as r5) {
        return nf(r3, r4, r5);
    }

    public static float[] qam(Activity r8, int r9, boolean r10) {
        float[] r3 = {0.0f, 0.0f};
        if (r8 != null) goto L5;
    L28:
        return r3;
    L5:
        if (r8.getWindow() == null) goto L28;
        View r4 = r8.getWindow().getDecorView();
        int r5 = r4.getWidth();
        int r6 = r4.getHeight();
        if (com.bytedance.sdk.openadsdk.core.xp.sh().bko() != 1) goto L10;
        boolean r7 = true;
    L11:
        boolean r11 = yfq.sh(r8);
        int r12 = (int) yfq.qam();
        if (r9 != 1) goto L14;
    L13:
        boolean r13 = true;
    L19:
        if (r5 < 10) goto L21;
        if (r6 < 10) goto L21;
    L22:
        int r14 = Math.min(r5, r6);
        if (r13 == false) goto L25;
        r14 = Math.max(r14 - r12, 0);
    L25:
        if (r10 == false) goto L27;
        float r15 = r14;
        r3[0] = yfq.lej(r8, r15);
        r3[1] = yfq.lej(r8, r15);
        goto L28
    L27:
        float r16 = r14;
        r3[0] = r16;
        r3[1] = r16;
    L21:
        Point r17 = yfq.nf(r8);
        r5 = r17.x;
        r6 = r17.y;
        goto L22
    L14:
        if (r11 == true) goto L13;
        if (r7 == true) goto L13;
        r13 = false;
        goto L19
    L10:
        r7 = false;
        goto L11
    }
}
