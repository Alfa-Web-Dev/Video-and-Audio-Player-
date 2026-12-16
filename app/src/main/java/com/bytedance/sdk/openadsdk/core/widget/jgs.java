package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.ev;
import com.bytedance.sdk.openadsdk.utils.yfq;

/* JADX INFO: loaded from: classes3.dex */
public class jgs {
    private nf jdl;
    private Context lej;
    private TextView nf;
    private com.bykv.vk.openvk.qam.qam.qam.lej.nf no;
    private View qam;
    private ViewGroup qgq;
    private com.bytedance.sdk.openadsdk.core.cd.nf.qam sh;
    private boolean wc;

    public interface nf {
        void dvi();

        boolean nih();
    }

    public static final enum qam extends Enum<qam> {
        public static final qam lej = null;
        public static final qam nf = null;
        public static final qam qam = null;
        private static final /* synthetic */ qam[] sh = null;

        static {
            qam r3 = new qam("PAUSE_VIDEO", 0);
            qam = r3;
            qam r4 = new qam("RELEASE_VIDEO", 1);
            nf = r4;
            qam r5 = new qam("START_VIDEO", 2);
            lej = r5;
            sh = new qam[]{r3, r4, r5};
        }

        private qam(String r3, int r4) {
            super(r3, r4);
        }

        public static qam valueOf(String r3) {
            return (qam) Enum.valueOf(qam.class, r3);
        }

        public static qam[] values() {
            return (qam[]) sh.clone();
        }
    }

    public jgs() {
        this.wc = false;
    }

    private void lej() {
        if (this.lej != null) goto L5;
        return;
    L5:
        sh();
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.cd.nf.qam nf(jgs r3) {
        return r3.sh;
    }

    static /* synthetic */ void qam(jgs r3) {
        r3.lej();
    }

    private void sh() {
        View r3 = this.qam;
        if (r3 == null) goto L6;
        r3.setVisibility(8);
        return;
    }

    private void nf() {
        this.no = null;
    }

    public void qam(Context r3, ViewGroup r4) {
        if (r3 == null) goto L6;
        if (r4 == null) goto L7;
        this.qgq = r4;
        this.lej = com.bytedance.sdk.openadsdk.core.xp.qam().getApplicationContext();
        return;
    L7:
        return;
    }

    private void qam(Context r3, View r4, boolean r5) {
        if (r3 == null) goto L16;
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.qam != null) goto L18;
        ViewGroup.LayoutParams r6 = qam(this.qgq);
        if (r6 == null) goto L19;
        com.bytedance.sdk.openadsdk.qi.jdl r7 = new com.bytedance.sdk.openadsdk.qi.jdl(r3);
        this.qam = r7;
        r7.setLayoutParams(r6);
        this.qgq.addView(this.qam);
        this.nf = (TextView) this.qam.findViewById(com.bytedance.sdk.openadsdk.utils.xp.nh);
        View r8 = this.qam.findViewById(com.bytedance.sdk.openadsdk.utils.xp.jz);
        if (r5 == false) goto L14;
        r8.setClickable(true);
        r8.setOnClickListener(new AnonymousClass1(this));
        return;
    L14:
        r8.setOnClickListener(null);
        r8.setClickable(false);
        return;
    L19:
        return;
    L18:
        return;
    }

    private ViewGroup.LayoutParams qam(ViewGroup r3) {
        if ((r3 instanceof RelativeLayout) == false) goto L7;
        return new RelativeLayout.LayoutParams(-1, -1);
    L7:
        if ((r3 instanceof LinearLayout) == false) goto L11;
        return new LinearLayout.LayoutParams(-1, -1);
    L11:
        if ((r3 instanceof FrameLayout) == true) goto L13;
        return null;
    L13:
        return new FrameLayout.LayoutParams(-1, -1);
    }

    public void qam(com.bytedance.sdk.openadsdk.core.cd.nf.qam r3, nf r4) {
        this.jdl = r4;
        this.sh = r3;
    }

    public boolean qam(int r4, com.bykv.vk.openvk.qam.qam.qam.lej.nf r5, boolean r6) {
        Context r3 = this.lej;
        if (r3 == null) goto L13;
        if (r5 == null) goto L13;
        qam(r3, this.qgq, r6);
        this.no = r5;
        if (r4 == 1) goto L12;
        if (r4 == 2) goto L12;
        return true;
    L12:
        return qam(r4);
    L13:
        return true;
    }

    private boolean qam(int r4) {
        if (qam() == false) goto L6;
        return true;
    L6:
        if (this.wc == false) goto L8;
        return true;
    L8:
        if (this.sh == null) goto L15;
        nf r5 = this.jdl;
        if (r5 == null) goto L15;
        if (r5.nih() == false) goto L14;
        this.sh.jdl(null, null);
    L14:
        this.sh.qam(qam.qam, null);
    L15:
        qam(this.no, true);
        return false;
    }

    public void qam(boolean r3) {
        if (r3 == false) goto L4;
        nf();
    L4:
        sh();
    }

    public boolean qam() {
        View r3 = this.qam;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.getVisibility() != 0) goto L10;
        return true;
    L10:
        return false;
    }

    private void qam(com.bykv.vk.openvk.qam.qam.qam.lej.nf r5, boolean r6) {
        if (r5 == null) goto L24;
        View r3 = this.qam;
        if (r3 != null) goto L6;
        return;
    L6:
        if (this.lej != null) goto L9;
        return;
    L9:
        if (r3.getVisibility() == 0) goto L29;
        nf r4 = this.jdl;
        if (r4 == null) goto L14;
        r4.dvi();
    L14:
        double r7 = Math.ceil((r5.e() * 1.0d) / 1048576.0d);
        if (r6 == false) goto L17;
        String r8 = String.format(ev.qam(this.lej, "tt_video_without_wifi_tips"), new Object[]{Float.valueOf(Double.valueOf(r7).floatValue())});
    L18:
        yfq.qam(this.qam, 0);
        yfq.qam(this.nf, r8);
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: ");
        if (yfq.sh(this.qam) == false) goto L26;
        View r9 = this.qam;
        if (r9 == null) goto L27;
        r9.bringToFront();
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: bringToFront");
        return;
    L27:
        return;
    L26:
        return;
    L17:
        r8 = ev.qam(this.lej, "tt_video_without_wifi_tips") + ev.qam(this.lej, "tt_video_bytesize");
        goto L18
    L29:
        return;
    }
}
