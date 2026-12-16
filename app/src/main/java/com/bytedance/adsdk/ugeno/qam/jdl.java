package com.bytedance.adsdk.ugeno.qam;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.motion.widget.Key;

/* JADX INFO: loaded from: classes2.dex */
public final enum jdl extends Enum<jdl> {
    public static final jdl cd = null;
    public static final jdl dvi = null;
    public static final jdl jdl = null;
    public static final jdl lej = null;
    public static final jdl mug = null;
    public static final jdl nf = null;
    public static final jdl nih = null;
    public static final jdl no = null;
    public static final jdl oe = null;
    public static final jdl qam = null;
    public static final jdl qgq = null;
    private static final /* synthetic */ jdl[] qz = null;
    public static final jdl sh = null;
    public static final jdl wc = null;
    public static final jdl xi = null;
    private final String qi;
    private final String rmk;
    private final String xp;

    static {
        qam = new jdl("TRANSLATE", 0, "translate", "translation", "point");
        nf = new jdl("TRANSLATE_X", 1, "translateX", "translationX", TypedValues.Custom.S_FLOAT);
        lej = new jdl("TRANSLATE_Y", 2, "translateY", "translationY", TypedValues.Custom.S_FLOAT);
        sh = new jdl("ROTATE_X", 3, "rotateX", "rotationX", TypedValues.Custom.S_FLOAT);
        jdl = new jdl("ROTATE_Y", 4, "rotateY", "rotationY", TypedValues.Custom.S_FLOAT);
        wc = new jdl("ROTATE_Z", 5, "rotateZ", Key.ROTATION, TypedValues.Custom.S_FLOAT);
        no = new jdl("SCALE", 6, "scale", "scale", "point");
        qgq = new jdl("SCALE_X", 7, "scaleX", "scaleX", TypedValues.Custom.S_FLOAT);
        xi = new jdl("SCALE_Y", 8, "scaleY", "scaleY", TypedValues.Custom.S_FLOAT);
        nih = new jdl("ALPHA", 9, "opacity", "alpha", TypedValues.Custom.S_FLOAT);
        dvi = new jdl("BACKGROUND_COLOR", 10, "backgroundColor", "backgroundColor", "int");
        oe = new jdl("BORDER_RADIUS", 11, "borderRadius", "borderRadius", TypedValues.Custom.S_FLOAT);
        mug = new jdl("RIPPLE", 12, "ripple", "ripple", TypedValues.Custom.S_FLOAT);
        cd = new jdl("SHINE", 13, "shine", "shine", TypedValues.Custom.S_FLOAT);
        qz = sh();
    }

    private jdl(String r3, int r4, String r5, String r6, String r7) {
        super(r3, r4);
        this.qi = r5;
        this.rmk = r6;
        this.xp = r7;
    }

    private static /* synthetic */ jdl[] sh() {
        return new jdl[]{qam, nf, lej, sh, jdl, wc, no, qgq, xi, nih, dvi, oe, mug, cd};
    }

    public static jdl valueOf(String r3) {
        return (jdl) Enum.valueOf(jdl.class, r3);
    }

    public static jdl[] values() {
        return (jdl[]) qz.clone();
    }

    public String lej() {
        return this.xp;
    }

    public String nf() {
        return this.rmk;
    }

    public String qam() {
        return this.qi;
    }

    public static jdl qam(String r3) {
        r3.getClass();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case -1721943862: goto L54;
            case -1721943861: goto L50;
            case -1267206133: goto L46;
            case -930826704: goto L42;
            case -908189618: goto L38;
            case -908189617: goto L34;
            case 109250890: goto L30;
            case 1052832078: goto L26;
            case 1287124693: goto L22;
            case 1349188574: goto L18;
            case 1384173149: goto L14;
            case 1384173150: goto L10;
            case 1384173151: goto L6;
            default: goto L57;
        };
    L57:
        switch(r4) {
            case 0: goto L85;
            case 1: goto L83;
            case 2: goto L81;
            case 3: goto L79;
            case 4: goto L77;
            case 5: goto L75;
            case 6: goto L73;
            case 7: goto L71;
            case 8: goto L69;
            case 9: goto L67;
            case 10: goto L65;
            case 11: goto L63;
            case 12: goto L61;
            default: goto L59;
        };
    L59:
        return nf;
    L61:
        return wc;
    L63:
        return jdl;
    L65:
        return sh;
    L67:
        return oe;
    L69:
        return dvi;
    L71:
        return qam;
    L73:
        return no;
    L75:
        return xi;
    L77:
        return qgq;
    L79:
        return mug;
    L81:
        return nih;
    L83:
        return lej;
    L85:
        return nf;
    L6:
        if (r3.equals("rotateZ") == false) goto L57;
        r4 = 12;
        goto L57
    L10:
        if (r3.equals("rotateY") == false) goto L57;
        r4 = 11;
        goto L57
    L14:
        if (r3.equals("rotateX") == false) goto L57;
        r4 = 10;
        goto L57
    L18:
        if (r3.equals("borderRadius") == false) goto L57;
        r4 = 9;
        goto L57
    L22:
        if (r3.equals("backgroundColor") == false) goto L57;
        r4 = 8;
        goto L57
    L26:
        if (r3.equals("translate") == false) goto L57;
        r4 = 7;
        goto L57
    L30:
        if (r3.equals("scale") == false) goto L57;
        r4 = 6;
        goto L57
    L34:
        if (r3.equals("scaleY") == false) goto L57;
        r4 = 5;
        goto L57
    L38:
        if (r3.equals("scaleX") == false) goto L57;
        r4 = 4;
        goto L57
    L42:
        if (r3.equals("ripple") == false) goto L57;
        r4 = 3;
        goto L57
    L46:
        if (r3.equals("opacity") == false) goto L57;
        r4 = 2;
        goto L57
    L50:
        if (r3.equals("translateY") == false) goto L57;
        r4 = 1;
        goto L57
    L54:
        if (r3.equals("translateX") == false) goto L57;
        r4 = 0;
        goto L57
    }
}
