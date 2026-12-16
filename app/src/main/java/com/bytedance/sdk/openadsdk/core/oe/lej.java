package com.bytedance.sdk.openadsdk.core.oe;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.nih.wc.a;
import com.bytedance.adsdk.ugeno.nih.wc.b;
import com.bytedance.adsdk.ugeno.qgq.qgq;

/* JADX INFO: loaded from: classes3.dex */
public class lej {
    private Context bb;
    private boolean cd;
    private float dvi;
    private int jdl;
    private float lej;
    private int mug;
    protected int nf;
    private TextUtils.TruncateAt nih;
    private int no;
    private float oe;
    protected String qam;
    private int qgq;
    private float qi;
    private float qz;
    private float rmk;
    private float sh;
    private boolean vpf;
    private int wc;
    private int xi;
    private float xp;

    public lej(Context r3, boolean r4) {
        this.nf = ViewCompat.MEASURED_STATE_MASK;
        this.lej = 12.0f;
        this.sh = -1.0f;
        this.wc = Integer.MAX_VALUE;
        this.qgq = 8388611;
        this.bb = r3;
        this.vpf = r4;
    }

    private TextUtils.TruncateAt lej(String r3) {
        if (TextUtils.equals(r3, "none") == false) goto L7;
        return null;
    L7:
        return TextUtils.TruncateAt.END;
    }

    private int nf(String r3) {
        int r4 = r3.hashCode();
        if (r4 == (-1178781136)) goto L15;
        if (r4 != (-1039745817)) goto L7;
        r3.equals("normal");
        return 0;
    L7:
        if (r4 == 3029637) goto L10;
        return 0;
    L10:
        if (r3.equals("bold") == false) goto L18;
        return 1;
    L18:
        return 0;
    L15:
        if (r3.equals("italic") == false) goto L21;
        return 2;
    L21:
        return 0;
    }

    private int sh(String r3) {
        r3.getClass();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case -1026963764: goto L14;
            case -972521773: goto L10;
            case 3387192: goto L6;
            default: goto L18;
        };
    L6:
        if (r3.equals("none") == false) goto L18;
        r4 = 2;
        goto L18
    L10:
        if (r3.equals("strikethrough") == false) goto L18;
        r4 = 1;
        goto L18
    L14:
        if (r3.equals("underline") == false) goto L18;
        r4 = 0;
    L18:
        switch(r4) {
            case 0: goto L22;
            case 1: goto L20;
            case 2: goto L19;
            default: goto L19;
        };
    L19:
        return Integer.MAX_VALUE;
    L20:
        return 16;
    L22:
        return 8;
    }

    public void qam(com.bytedance.adsdk.ugeno.nih.wc.qam r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(this.qam) == false) goto L7;
    L11:
        r4.setTextSize(1, this.lej);
        r4.setMinTextSize(qgq.qam(this.bb, this.sh));
        r4.setTextColor(this.nf);
        r4.setGravity(this.qgq);
        r4.setLines(this.no);
        r4.setMaxLines(this.wc);
        int r3 = this.xi;
        if (r3 == Integer.MAX_VALUE) goto L14;
        r4.setPaintFlags(r3);
    L14:
        r4.setEllipsize(this.nih);
        if (this.dvi > 0.0f) goto L17;
    L20:
        r4.setTypeface(qam((int) this.oe));
        sh(r4);
        float r5 = qgq.qam(this.bb, this.lej);
        if (r5 <= 0.0f) goto L23;
        r4.setLetterSpacing(this.qz / r5);
    L23:
        r4.setIncludeFontPadding(false);
        return;
    L17:
        if (this.vpf == false) goto L19;
        lej(r4);
        goto L20
    L19:
        nf(r4);
        goto L20
    L7:
        if (TextUtils.equals("null", this.qam) == false) goto L9;
        String r6 = "";
    L10:
        r4.setText(r6);
        goto L11
    L9:
        r6 = this.qam;
        goto L10
    }

    private void lej(com.bytedance.adsdk.ugeno.nih.wc.qam r6) {
        float r3 = this.dvi;
        if (r3 > 3.0f) goto L7;
        r6.setLineSpacing(0.0f, r3);
        return;
    L7:
        if (Build.VERSION.SDK_INT < 28) goto L10;
        int r4 = Math.round(qgq.qam(this.bb, (r3 - (this.lej * 1.2f)) / 2.0f));
        r6.setPadding(r6.getPaddingLeft(), r6.getPaddingTop() + r4, r6.getPaddingRight(), r6.getPaddingBottom() + r4);
        a.a(r6, Math.round(qgq.qam(this.bb, this.dvi)));
        return;
    }

    private void nf(com.bytedance.adsdk.ugeno.nih.wc.qam r3) {
        r3.setLineSpacing(0.0f, this.dvi);
    }

    private void sh(com.bytedance.adsdk.ugeno.nih.wc.qam r5) {
        if (this.vpf == true) goto L5;
        r5.setShadowLayer(this.xp, this.qi, this.rmk, this.mug);
        return;
    L5:
        if (this.cd == false) goto L13;
        float r3 = this.xp;
        if (r3 > 0.0f) goto L9;
        r3 = 1.0E-5f;
    L9:
        r5.setShadowLayer(r3, this.qi, this.rmk, this.mug);
        return;
    }

    public void qam(String r6, String r7) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r6) == false) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r7) == true) goto L127;
        r6.getClass();
        byte r3 = -1;
        switch(r6.hashCode()) {
            case -1589741021: goto L77;
            case -1230714651: goto L73;
            case -1230714650: goto L69;
            case -1065511464: goto L65;
            case -1063571914: goto L61;
            case -1048634236: goto L57;
            case -1021145689: goto L53;
            case -1003668786: goto L49;
            case -879295043: goto L45;
            case -734428249: goto L41;
            case -515807685: goto L37;
            case 3556653: goto L33;
            case 102977279: goto L29;
            case 188702929: goto L25;
            case 351195968: goto L21;
            case 390232059: goto L17;
            case 2111078717: goto L13;
            default: goto L81;
        };
    L13:
        if (r6.equals("letterSpacing") == false) goto L81;
        r3 = 16;
        goto L81
    L17:
        if (r6.equals("maxLines") == false) goto L81;
        r3 = 15;
        goto L81
    L21:
        if (r6.equals("minTextSize") == false) goto L81;
        r3 = 14;
        goto L81
    L25:
        if (r6.equals("ellipsis") == false) goto L81;
        r3 = 13;
        goto L81
    L29:
        if (r6.equals("lines") == false) goto L81;
        r3 = 12;
        goto L81
    L33:
        if (r6.equals("text") == false) goto L81;
        r3 = 11;
        goto L81
    L37:
        if (r6.equals("lineHeight") == false) goto L81;
        r3 = 10;
        goto L81
    L41:
        if (r6.equals("fontWeight") == false) goto L81;
        r3 = 9;
        goto L81
    L45:
        if (r6.equals("textDecoration") == false) goto L81;
        r3 = 8;
        goto L81
    L49:
        if (r6.equals("textSize") == false) goto L81;
        r3 = 7;
        goto L81
    L53:
        if (r6.equals("shadowBlur") == false) goto L81;
        r3 = 6;
        goto L81
    L57:
        if (r6.equals("textStyle") == false) goto L81;
        r3 = 5;
        goto L81
    L61:
        if (r6.equals("textColor") == false) goto L81;
        r3 = 4;
        goto L81
    L65:
        if (r6.equals("textAlign") == false) goto L81;
        r3 = 3;
        goto L81
    L69:
        if (r6.equals("shadowOffsetY") == false) goto L81;
        r3 = 2;
        goto L81
    L73:
        if (r6.equals("shadowOffsetX") == false) goto L81;
        r3 = 1;
        goto L81
    L77:
        if (r6.equals("shadowColor") == false) goto L81;
        r3 = 0;
    L81:
        switch(r3) {
            case 0: goto L122;
            case 1: goto L120;
            case 2: goto L118;
            case 3: goto L116;
            case 4: goto L114;
            case 5: goto L112;
            case 6: goto L110;
            case 7: goto L108;
            case 8: goto L106;
            case 9: goto L100;
            case 10: goto L98;
            case 11: goto L96;
            case 12: goto L94;
            case 13: goto L92;
            case 14: goto L90;
            case 15: goto L85;
            case 16: goto L83;
            default: goto L128;
        };
    L83:
        this.qz = qgq.qam(this.bb, com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, 0.0f));
        return;
    L85:
        int r8 = Integer.MAX_VALUE;
        int r9 = com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, Integer.MAX_VALUE);
        if (r9 <= 0) goto L88;
        r8 = r9;
    L88:
        this.wc = r8;
        return;
    L90:
        this.sh = com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, -1.0f);
        return;
    L92:
        this.nih = lej(r7);
        return;
    L94:
        this.no = com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, 0);
        return;
    L96:
        this.qam = r7;
        return;
    L98:
        this.dvi = com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, 1.0f);
        return;
    L100:
        float r10 = com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, -1.0f);
        this.oe = r10;
        if (r10 >= 1.0f) goto L103;
    L104:
        this.oe = 400.0f;
        return;
    L103:
        if (r10 > 1000.0f) goto L104;
        return;
    L106:
        this.xi = sh(r7);
        return;
    L108:
        this.lej = com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, 0.0f);
        return;
    L110:
        this.xp = com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, 0.0f);
        return;
    L112:
        this.jdl = nf(r7);
        return;
    L114:
        this.nf = com.bytedance.adsdk.ugeno.qgq.qam.qam(r7);
        return;
    L116:
        this.qgq = qam(r7);
        return;
    L118:
        this.rmk = qgq.qam(this.bb, com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, 0.0f));
        return;
    L120:
        this.qi = qgq.qam(this.bb, com.bytedance.adsdk.ugeno.qgq.lej.qam(r7, 0.0f));
        return;
    L122:
        this.mug = com.bytedance.adsdk.ugeno.qgq.qam.qam(r7);
        this.cd = true;
        return;
    L128:
        return;
    }

    private int qam(String r5) {
        r5.getClass();
        byte r3 = -1;
        switch(r5.hashCode()) {
            case -1364013995: goto L22;
            case -348726240: goto L18;
            case 3317767: goto L14;
            case 108511772: goto L10;
            case 1063616078: goto L6;
            default: goto L25;
        };
    L25:
        switch(r3) {
            case 0: goto L33;
            case 1: goto L31;
            case 2: goto L30;
            case 3: goto L28;
            case 4: goto L27;
            default: goto L26;
        };
    L26:
        return 3;
    L27:
        return 1;
    L28:
        return 5;
    L30:
        return 3;
    L31:
        return 16;
    L33:
        return 17;
    L6:
        if (r5.equals("center_horizontal") == false) goto L25;
        r3 = 4;
        goto L25
    L10:
        if (r5.equals("right") == false) goto L25;
        r3 = 3;
        goto L25
    L14:
        if (r5.equals("left") == false) goto L25;
        r3 = 2;
        goto L25
    L18:
        if (r5.equals("center_vertical") == false) goto L25;
        r3 = 1;
        goto L25
    L22:
        if (r5.equals("center") == false) goto L25;
        r3 = 0;
        goto L25
    }

    private Typeface qam(int r3) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return b.a(Typeface.DEFAULT, r3, false);
    L7:
        if (r3 < 700) goto L11;
        return Typeface.DEFAULT_BOLD;
    L11:
        return Typeface.DEFAULT;
    }
}
