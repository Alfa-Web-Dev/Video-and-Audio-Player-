package com.mbridge.msdk.config.dynamic.utils;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: com.mbridge.msdk.config.dynamic.utils.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0242a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f52733a = null;

        static {
            int[] r3 = new int[c.values().length];
            f52733a = r3;
            r3[c.f52735a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L74
        L166:
            f52733a[c.f52739b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L75
        L188:
            f52733a[c.f52743c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L76
        L198:
            f52733a[c.f52747d.ordinal()] = 4;     // Catch: NoSuchFieldError -> L77
        L204:
            f52733a[c.f52751e.ordinal()] = 5;     // Catch: NoSuchFieldError -> L78
        L226:
            f52733a[c.f52755f.ordinal()] = 6;     // Catch: NoSuchFieldError -> L79
        L230:
            f52733a[c.f52759g.ordinal()] = 7;     // Catch: NoSuchFieldError -> L80
        L250:
            f52733a[c.f52763h.ordinal()] = 8;     // Catch: NoSuchFieldError -> L81
        L254:
            f52733a[c.f52767i.ordinal()] = 9;     // Catch: NoSuchFieldError -> L82
        L274:
            f52733a[c.f52771j.ordinal()] = 10;     // Catch: NoSuchFieldError -> L83
        L278:
            f52733a[c.f52775k.ordinal()] = 11;     // Catch: NoSuchFieldError -> L84
        L158:
            f52733a[c.f52805s.ordinal()] = 12;     // Catch: NoSuchFieldError -> L85
        L164:
            f52733a[c.f52808t.ordinal()] = 13;     // Catch: NoSuchFieldError -> L86
        L186:
            f52733a[c.f52811u.ordinal()] = 14;     // Catch: NoSuchFieldError -> L87
        L192:
            f52733a[c.f52814v.ordinal()] = 15;     // Catch: NoSuchFieldError -> L88
        L216:
            f52733a[c.f52817w.ordinal()] = 16;     // Catch: NoSuchFieldError -> L89
        L220:
            f52733a[c.f52820x.ordinal()] = 17;     // Catch: NoSuchFieldError -> L90
        L242:
            f52733a[c.f52826z.ordinal()] = 18;     // Catch: NoSuchFieldError -> L91
        L246:
            f52733a[c.B.ordinal()] = 19;     // Catch: NoSuchFieldError -> L92
        L266:
            f52733a[c.C.ordinal()] = 20;     // Catch: NoSuchFieldError -> L93
        L270:
            f52733a[c.D.ordinal()] = 21;     // Catch: NoSuchFieldError -> L94
        L150:
            f52733a[c.E.ordinal()] = 22;     // Catch: NoSuchFieldError -> L95
        L154:
            f52733a[c.F.ordinal()] = 23;     // Catch: NoSuchFieldError -> L96
        L178:
            f52733a[c.G.ordinal()] = 24;     // Catch: NoSuchFieldError -> L97
        L182:
            f52733a[c.H.ordinal()] = 25;     // Catch: NoSuchFieldError -> L98
        L208:
            f52733a[c.I.ordinal()] = 26;     // Catch: NoSuchFieldError -> L99
        L212:
            f52733a[c.J.ordinal()] = 27;     // Catch: NoSuchFieldError -> L100
        L234:
            f52733a[c.K.ordinal()] = 28;     // Catch: NoSuchFieldError -> L101
        L238:
            f52733a[c.L.ordinal()] = 29;     // Catch: NoSuchFieldError -> L102
        L258:
            f52733a[c.M.ordinal()] = 30;     // Catch: NoSuchFieldError -> L103
        L262:
            f52733a[c.N.ordinal()] = 31;     // Catch: NoSuchFieldError -> L104
        L282:
            f52733a[c.O.ordinal()] = 32;     // Catch: NoSuchFieldError -> L105
        L146:
            f52733a[c.Q.ordinal()] = 33;     // Catch: NoSuchFieldError -> L106
        L170:
            f52733a[c.R.ordinal()] = 34;     // Catch: NoSuchFieldError -> L107
        L174:
            f52733a[c.S.ordinal()] = 35;     // Catch: NoSuchFieldError -> L108
        L196:
            f52733a[c.T.ordinal()] = 36;     // Catch: NoSuchFieldError -> L109
        L202:
            f52733a[c.U.ordinal()] = 37;     // Catch: NoSuchFieldError -> L110
        L224:
            f52733a[c.X.ordinal()] = 38;     // Catch: NoSuchFieldError -> L111
        L228:
            f52733a[c.Y.ordinal()] = 39;     // Catch: NoSuchFieldError -> L112
        L248:
            f52733a[c.f52736a0.ordinal()] = 40;     // Catch: NoSuchFieldError -> L113
        L252:
            f52733a[c.f52740b0.ordinal()] = 41;     // Catch: NoSuchFieldError -> L114
        L272:
            f52733a[c.f52748d0.ordinal()] = 42;     // Catch: NoSuchFieldError -> L115
        L276:
            f52733a[c.f52752e0.ordinal()] = 43;     // Catch: NoSuchFieldError -> L116
        L156:
            f52733a[c.f52756f0.ordinal()] = 44;     // Catch: NoSuchFieldError -> L117
        L162:
            f52733a[c.f52760g0.ordinal()] = 45;     // Catch: NoSuchFieldError -> L118
        L184:
            f52733a[c.f52764h0.ordinal()] = 46;     // Catch: NoSuchFieldError -> L119
        L190:
            f52733a[c.f52768i0.ordinal()] = 47;     // Catch: NoSuchFieldError -> L120
        L214:
            f52733a[c.f52772j0.ordinal()] = 48;     // Catch: NoSuchFieldError -> L121
        L218:
            f52733a[c.f52776k0.ordinal()] = 49;     // Catch: NoSuchFieldError -> L122
        L240:
            f52733a[c.f52780l0.ordinal()] = 50;     // Catch: NoSuchFieldError -> L123
        L244:
            f52733a[c.f52784m0.ordinal()] = 51;     // Catch: NoSuchFieldError -> L124
        L264:
            f52733a[c.f52788n0.ordinal()] = 52;     // Catch: NoSuchFieldError -> L125
        L268:
            f52733a[c.f52792o0.ordinal()] = 53;     // Catch: NoSuchFieldError -> L126
        L148:
            f52733a[c.f52796p0.ordinal()] = 54;     // Catch: NoSuchFieldError -> L127
        L152:
            f52733a[c.f52806s0.ordinal()] = 55;     // Catch: NoSuchFieldError -> L128
        L176:
            f52733a[c.f52809t0.ordinal()] = 56;     // Catch: NoSuchFieldError -> L129
        L180:
            f52733a[c.f52812u0.ordinal()] = 57;     // Catch: NoSuchFieldError -> L130
        L206:
            f52733a[c.f52815v0.ordinal()] = 58;     // Catch: NoSuchFieldError -> L131
        L210:
            f52733a[c.f52818w0.ordinal()] = 59;     // Catch: NoSuchFieldError -> L132
        L232:
            f52733a[c.f52821x0.ordinal()] = 60;     // Catch: NoSuchFieldError -> L133
        L236:
            f52733a[c.f52824y0.ordinal()] = 61;     // Catch: NoSuchFieldError -> L134
        L256:
            f52733a[c.f52827z0.ordinal()] = 62;     // Catch: NoSuchFieldError -> L135
        L260:
            f52733a[c.A0.ordinal()] = 63;     // Catch: NoSuchFieldError -> L136
        L280:
            f52733a[c.B0.ordinal()] = 64;     // Catch: NoSuchFieldError -> L137
        L144:
            f52733a[c.D0.ordinal()] = 65;     // Catch: NoSuchFieldError -> L138
        L168:
            f52733a[c.F0.ordinal()] = 66;     // Catch: NoSuchFieldError -> L139
        L172:
            f52733a[c.G0.ordinal()] = 67;     // Catch: NoSuchFieldError -> L140
        L194:
            f52733a[c.f52786m2.ordinal()] = 68;     // Catch: NoSuchFieldError -> L141
        L200:
            f52733a[c.f52790n2.ordinal()] = 69;     // Catch: NoSuchFieldError -> L142
        L222:
            f52733a[c.f52794o2.ordinal()] = 70;     // Catch: NoSuchFieldError -> L143
            return;
        }
    }

    public static void a(View r6, AttributeSet r7, ViewGroup r8, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r9) {
        if (r6 == null) goto L22;
        if (r7 == null) goto L24;
        ViewGroup.LayoutParams r3 = a(r8);
        int r4 = r7.getAttributeCount();
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L15;
        String r10 = r7.getAttributeName(r5);
        String r11 = r7.getAttributeValue(r5);
        if (r10.startsWith("mbridge_") == false) goto L10;
        com.mbridge.msdk.config.dynamic.binddata.a.a(r11, r6, r9);
    L14:
        r5 = r5 + 1;
        goto L6
    L10:
        Object r12 = d.a(r10, r11, r6, r9);
        if (r12 == null) goto L14;
        a(r6, r10, r7.getAttributeValue(r5), r12);
        b.a(r10, r12, r3);
        goto L14
    L15:
        if (r8 == null) goto L23;
        r8.addView(r6, r3);
        return;
    L23:
        return;
    L24:
        return;
    }

    private static void b(View r3, Object r4) {
        if ((r4 instanceof String) == false) goto L6;
        r3.setContentDescription((String) r4);
        return;
    }

    private static void c(View r3, Object r4) {
        if ((r4 instanceof Integer) == false) goto L6;
        r3.setId(((Integer) r4).intValue());
        return;
    }

    private static void d(View r4, Object r5) {
    L7:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L4:
        if ((r5 instanceof Integer) == false) goto L9;
        r4.setPadding(((Integer) r5).intValue(), ((Integer) r5).intValue(), ((Integer) r5).intValue(), ((Integer) r5).intValue());     // Catch: Exception -> L7
        return;
    L9:
        q0.b("AttributeUtil", "padding 无效");     // Catch: Exception -> L7
    }

    private static void e(View r4, Object r5) {
    L6:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L4:
        if ((r5 instanceof Integer) == false) goto L8;
        int r6 = ((Integer) r5).intValue();     // Catch: Exception -> L6
    L9:
        r4.setPadding(r4.getPaddingLeft(), r4.getPaddingTop(), r4.getPaddingRight(), r6);     // Catch: Exception -> L6
        return;
    L8:
        q0.b("AttributeUtil", "bottomPadding 无效");     // Catch: Exception -> L6
        r6 = 0;
        goto L9
    }

    private static void f(View r4, Object r5) {
    L6:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L4:
        if ((r5 instanceof Integer) == false) goto L8;
        int r6 = ((Integer) r5).intValue();     // Catch: Exception -> L6
    L9:
        r4.setPaddingRelative(r4.getPaddingStart(), r4.getPaddingTop(), r6, r4.getPaddingBottom());     // Catch: Exception -> L6
        return;
    L8:
        q0.b("AttributeUtil", "endPadding 无效");     // Catch: Exception -> L6
        r6 = 0;
        goto L9
    }

    private static void g(View r4, Object r5) {
    L6:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L4:
        if ((r5 instanceof Integer) == false) goto L8;
        int r6 = ((Integer) r5).intValue();     // Catch: Exception -> L6
    L9:
        r4.setPadding(r6, r4.getPaddingTop(), r4.getPaddingRight(), r4.getPaddingBottom());     // Catch: Exception -> L6
        return;
    L8:
        q0.b("AttributeUtil", "leftPadding 无效");     // Catch: Exception -> L6
        r6 = 0;
        goto L9
    }

    private static void h(View r4, Object r5) {
    L6:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L4:
        if ((r5 instanceof Integer) == false) goto L8;
        int r6 = ((Integer) r5).intValue();     // Catch: Exception -> L6
    L9:
        r4.setPadding(r4.getPaddingLeft(), r4.getPaddingTop(), r6, r4.getPaddingBottom());     // Catch: Exception -> L6
        return;
    L8:
        q0.b("AttributeUtil", "rightPadding 无效");     // Catch: Exception -> L6
        r6 = 0;
        goto L9
    }

    private static void i(View r4, Object r5) {
    L6:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L4:
        if ((r5 instanceof Integer) == false) goto L8;
        int r6 = ((Integer) r5).intValue();     // Catch: Exception -> L6
    L9:
        r4.setPaddingRelative(r6, r4.getPaddingTop(), r4.getPaddingEnd(), r4.getPaddingBottom());     // Catch: Exception -> L6
        return;
    L8:
        q0.b("AttributeUtil", "startPadding 无效");     // Catch: Exception -> L6
        r6 = 0;
        goto L9
    }

    private static void j(View r4, Object r5) {
    L6:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L4:
        if ((r5 instanceof Integer) == false) goto L8;
        int r6 = ((Integer) r5).intValue();     // Catch: Exception -> L6
    L9:
        r4.setPadding(r4.getPaddingLeft(), r6, r4.getPaddingRight(), r4.getPaddingBottom());     // Catch: Exception -> L6
        return;
    L8:
        q0.b("AttributeUtil", "parsePaddingTop 无效");     // Catch: Exception -> L6
        r6 = 0;
        goto L9
    }

    private static void k(View r3, Object r4) {
    L7:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L4:
        if ((r4 instanceof String) == false) goto L10;
        r3.setRotation(Float.parseFloat((String) r4));     // Catch: Exception -> L7
        return;
    L10:
        if ((r4 instanceof Float) == false) goto L14;
        r3.setRotation(((Float) r4).floatValue());     // Catch: Exception -> L7
        return;
    L14:
        if ((r4 instanceof Double) == false) goto L18;
        r3.setRotation(((Double) r4).floatValue());     // Catch: Exception -> L7
        return;
    L18:
        if ((r4 instanceof Integer) == false) goto L21;
        r3.setRotation(((Integer) r4).floatValue());     // Catch: Exception -> L7
        return;
    L21:
        q0.b("AttributeUtil", "rotation 无效");     // Catch: Exception -> L7
    }

    private static void l(View r3, Object r4) {
    L7:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L4:
        if ((r4 instanceof String) == false) goto L10;
        r3.setScaleX(Float.parseFloat((String) r4));     // Catch: Exception -> L7
        return;
    L10:
        if ((r4 instanceof Float) == false) goto L14;
        r3.setScaleX(((Float) r4).floatValue());     // Catch: Exception -> L7
        return;
    L14:
        if ((r4 instanceof Double) == false) goto L18;
        r3.setScaleX(((Double) r4).floatValue());     // Catch: Exception -> L7
        return;
    L18:
        if ((r4 instanceof Integer) == false) goto L21;
        r3.setScaleX(((Integer) r4).floatValue());     // Catch: Exception -> L7
        return;
    L21:
        q0.b("AttributeUtil", "scaleX 无效");     // Catch: Exception -> L7
    }

    private static void m(View r3, Object r4) {
    L7:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L4:
        if ((r4 instanceof String) == false) goto L10;
        r3.setScaleY(Float.parseFloat((String) r4));     // Catch: Exception -> L7
        return;
    L10:
        if ((r4 instanceof Float) == false) goto L14;
        r3.setScaleY(((Float) r4).floatValue());     // Catch: Exception -> L7
        return;
    L14:
        if ((r4 instanceof Double) == false) goto L18;
        r3.setScaleY(((Double) r4).floatValue());     // Catch: Exception -> L7
        return;
    L18:
        if ((r4 instanceof Integer) == false) goto L21;
        r3.setScaleY(((Integer) r4).floatValue());     // Catch: Exception -> L7
        return;
    L21:
        q0.b("AttributeUtil", "scaleY 无效");     // Catch: Exception -> L7
    }

    private static void n(View r3, Object r4) {
        if ((r4 instanceof String) == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty((String) r4) == true) goto L9;
        r3.setTag(r4);
        return;
    }

    private static void o(View r3, Object r4) {
    L7:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L4:
        if ((r4 instanceof String) == false) goto L10;
        r3.setTranslationX(Float.parseFloat((String) r4));     // Catch: Exception -> L7
        return;
    L10:
        if ((r4 instanceof Float) == false) goto L14;
        r3.setTranslationX(((Float) r4).floatValue());     // Catch: Exception -> L7
        return;
    L14:
        if ((r4 instanceof Double) == false) goto L18;
        r3.setTranslationX(((Double) r4).floatValue());     // Catch: Exception -> L7
        return;
    L18:
        if ((r4 instanceof Integer) == false) goto L21;
        r3.setTranslationX(((Integer) r4).floatValue());     // Catch: Exception -> L7
        return;
    L21:
        q0.b("AttributeUtil", "translationX 无效");     // Catch: Exception -> L7
    }

    private static void p(View r3, Object r4) {
    L7:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L4:
        if ((r4 instanceof String) == false) goto L10;
        r3.setTranslationY(Float.parseFloat((String) r4));     // Catch: Exception -> L7
        return;
    L10:
        if ((r4 instanceof Float) == false) goto L14;
        r3.setTranslationY(((Float) r4).floatValue());     // Catch: Exception -> L7
        return;
    L14:
        if ((r4 instanceof Double) == false) goto L18;
        r3.setTranslationY(((Double) r4).floatValue());     // Catch: Exception -> L7
        return;
    L18:
        if ((r4 instanceof Integer) == false) goto L21;
        r3.setTranslationY(((Integer) r4).floatValue());     // Catch: Exception -> L7
        return;
    L21:
        q0.b("AttributeUtil", "translationY 无效");     // Catch: Exception -> L7
    }

    private static void q(View r3, Object r4) {
    L14:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L3:
        if ((r4 instanceof String) == true) goto L5;
        return;
    L5:
        if ("gone".equalsIgnoreCase((String) r4) == false) goto L9;
        r3.setVisibility(8);     // Catch: Exception -> L14
        return;
    L9:
        if ("invisible".equalsIgnoreCase((String) r4) == false) goto L12;
        r3.setVisibility(4);     // Catch: Exception -> L14
        return;
    L12:
        r3.setVisibility(0);     // Catch: Exception -> L14
    }

    private static ImageView.ScaleType b(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        String r4 = r3.toLowerCase();
        r4.getClass();
        byte r5 = -1;
        switch(r4.hashCode()) {
            case -1364013995: goto L38;
            case -1274267862: goto L34;
            case -1081239615: goto L30;
            case -492627215: goto L26;
            case 97442514: goto L22;
            case 575424657: goto L18;
            case 1162433637: goto L14;
            case 1436895142: goto L10;
            default: goto L41;
        };
    L41:
        switch(r5) {
            case 0: goto L59;
            case 1: goto L57;
            case 2: goto L55;
            case 3: goto L53;
            case 4: goto L51;
            case 5: goto L49;
            case 6: goto L47;
            case 7: goto L45;
            default: goto L43;
        };
    L43:
        return ImageView.ScaleType.FIT_CENTER;
    L45:
        return ImageView.ScaleType.FIT_CENTER;
    L47:
        return ImageView.ScaleType.CENTER_CROP;
    L49:
        return ImageView.ScaleType.CENTER_INSIDE;
    L51:
        return ImageView.ScaleType.FIT_XY;
    L53:
        return ImageView.ScaleType.FIT_START;
    L55:
        return ImageView.ScaleType.MATRIX;
    L57:
        return ImageView.ScaleType.FIT_END;
    L59:
        return ImageView.ScaleType.CENTER;
    L10:
        if (r4.equals("fitcenter") == false) goto L41;
        r5 = 7;
        goto L41
    L14:
        if (r4.equals("centercrop") == false) goto L41;
        r5 = 6;
        goto L41
    L18:
        if (r4.equals("centerinside") == false) goto L41;
        r5 = 5;
        goto L41
    L22:
        if (r4.equals("fitxy") == false) goto L41;
        r5 = 4;
        goto L41
    L26:
        if (r4.equals("fitstart") == false) goto L41;
        r5 = 3;
        goto L41
    L30:
        if (r4.equals("matrix") == false) goto L41;
        r5 = 2;
        goto L41
    L34:
        if (r4.equals("fitend") == false) goto L41;
        r5 = 1;
        goto L41
    L38:
        if (r4.equals("center") == false) goto L41;
        r5 = 0;
        goto L41
    L5:
        return ImageView.ScaleType.FIT_CENTER;
    }

    private static int c(String r3) {
        String r4 = r3.toLowerCase();
        r4.getClass();
        byte r5 = -1;
        switch(r4.hashCode()) {
            case -1682362719: goto L14;
            case -1506743656: goto L10;
            case 669866763: goto L6;
            default: goto L17;
        };
    L17:
        switch(r5) {
            case 0: goto L23;
            case 1: goto L21;
            case 2: goto L19;
            default: goto L18;
        };
    L18:
        return 0;
    L19:
        return 33554432;
    L21:
        return 50331648;
    L23:
        return 16777216;
    L6:
        if (r4.equals("outsideoverlay") == false) goto L17;
        r5 = 2;
        goto L17
    L10:
        if (r4.equals("outsideinset") == false) goto L17;
        r5 = 1;
        goto L17
    L14:
        if (r4.equals("insideinset") == false) goto L17;
        r5 = 0;
        goto L17
    }

    private static int d(String r5) {
        String r6 = r5.toLowerCase();
        r6.getClass();
        byte r4 = -1;
        switch(r6.hashCode()) {
            case -2012158909: goto L14;
            case -812908496: goto L10;
            case -256166895: goto L6;
            default: goto L17;
        };
    L17:
        switch(r4) {
            case 0: goto L22;
            case 1: goto L21;
            case 2: goto L19;
            default: goto L18;
        };
    L18:
        return 0;
    L19:
        return 3;
    L21:
        return 2;
    L22:
        return 1;
    L6:
        if (r6.equals("spacinguniform") == false) goto L17;
        r4 = 2;
        goto L17
    L10:
        if (r6.equals("columnwidth") == false) goto L17;
        r4 = 1;
        goto L17
    L14:
        if (r6.equals("spacing") == false) goto L17;
        r4 = 0;
        goto L17
    }

    private static int e(String r3) {
        String r4 = r3.toLowerCase();
        r4.getClass();
        if (r4.equals("normal") == false) goto L5;
        return 1;
    L5:
        if (r4.equals("alwaysscroll") == true) goto L8;
        return 0;
    L8:
        return 2;
    }

    public static void a(View r3, String r4, String r5, Object r6) {
        HashMap<String, c> r7 = com.mbridge.msdk.config.dynamic.c.a().c();
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.isEmpty() == true) goto L99;
        c r8 = r7.get(r4);
        if (r8 == null) goto L100;
    L16:
        e = move-exception;
        q0.b("AttributeUtil", "Error setting common attribute " + r4 + ": " + e.getMessage());
        return;
    L11:
        switch(C0242a.f52733a[r8.ordinal()]) {
            case 1: goto L92;
            case 2: goto L90;
            case 3: goto L88;
            case 4: goto L86;
            case 5: goto L84;
            case 6: goto L82;
            case 7: goto L80;
            case 8: goto L78;
            case 9: goto L76;
            case 10: goto L74;
            case 11: goto L72;
            case 12: goto L70;
            case 13: goto L68;
            case 14: goto L66;
            case 15: goto L64;
            case 16: goto L62;
            case 17: goto L60;
            case 18: goto L58;
            default: goto L13;
        };     // Catch: Exception -> L16
    L58:
        n(r3, r6);     // Catch: Exception -> L16
        return;
    L60:
        p(r3, r6);     // Catch: Exception -> L16
        return;
    L62:
        o(r3, r6);     // Catch: Exception -> L16
        return;
    L64:
        m(r3, r6);     // Catch: Exception -> L16
        return;
    L66:
        l(r3, r6);     // Catch: Exception -> L16
        return;
    L68:
        k(r3, r6);     // Catch: Exception -> L16
        return;
    L70:
        a(r3, r6);     // Catch: Exception -> L16
        return;
    L72:
        f(r3, r6);     // Catch: Exception -> L16
        return;
    L74:
        i(r3, r6);     // Catch: Exception -> L16
        return;
    L76:
        h(r3, r6);     // Catch: Exception -> L16
        return;
    L78:
        g(r3, r6);     // Catch: Exception -> L16
        return;
    L80:
        e(r3, r6);     // Catch: Exception -> L16
        return;
    L82:
        j(r3, r6);     // Catch: Exception -> L16
        return;
    L84:
        d(r3, r6);     // Catch: Exception -> L16
        return;
    L86:
        b(r3, r6);     // Catch: Exception -> L16
        return;
    L88:
        q(r3, r6);     // Catch: Exception -> L16
        return;
    L90:
        a(r3, r6, r5);     // Catch: Exception -> L16
        return;
    L92:
        c(r3, r6);     // Catch: Exception -> L16
        return;
    L13:
        if ((r3 instanceof EditText) == false) goto L19;
        a((EditText) r3, r8, r6);     // Catch: Exception -> L16
        return;
    L19:
        if ((r3 instanceof Button) == false) goto L23;
        a((Button) r3, r8, r6);     // Catch: Exception -> L16
        return;
    L23:
        if ((r3 instanceof TextView) == false) goto L27;
        a((TextView) r3, r8, r6);     // Catch: Exception -> L16
        return;
    L27:
        if ((r3 instanceof ImageView) == false) goto L31;
        a((ImageView) r3, r8, r6);     // Catch: Exception -> L16
        return;
    L31:
        if ((r3 instanceof ListView) == false) goto L35;
        a((ListView) r3, r8, r6, r5);     // Catch: Exception -> L16
        return;
    L35:
        if ((r3 instanceof GridView) == false) goto L39;
        a((GridView) r3, r8, r6);     // Catch: Exception -> L16
        return;
    L39:
        if ((r3 instanceof ScrollView) == false) goto L43;
        a((ScrollView) r3, r8, r6);     // Catch: Exception -> L16
        return;
    L43:
        if ((r3 instanceof LinearLayout) == false) goto L47;
        a((LinearLayout) r3, r8, r6);     // Catch: Exception -> L16
        return;
    L47:
        if ((r3 instanceof RelativeLayout) == false) goto L51;
        a((RelativeLayout) r3, r8, r6);     // Catch: Exception -> L16
        return;
    L51:
        if ((r3 instanceof FrameLayout) == false) goto L55;
        a((FrameLayout) r3, r8, r6);     // Catch: Exception -> L16
        return;
    L55:
        if ((r3 instanceof ProgressBar) == false) goto L98;
        a((ProgressBar) r3, r8, r6);     // Catch: Exception -> L16
        return;
    L98:
        return;
    L100:
        return;
    }

    private static void a(View r3, Object r4, String r5) {
        if ((r4 instanceof Integer) == true) goto L5;
        return;
    L5:
        if (r5.startsWith("#") == false) goto L9;
        r3.setBackgroundColor(((Integer) r4).intValue());
        return;
    L9:
        if (r5.startsWith("@drawable/") == false) goto L13;
        r3.setBackgroundResource(((Integer) r4).intValue());
        return;
    }

    private static void a(View r4, Object r5) {
    L11:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L4:
        if ((r5 instanceof String) == false) goto L14;
        float r6 = Float.parseFloat((String) r5);     // Catch: Exception -> L11
        if (r6 >= 0.0f) goto L8;
        return;
    L8:
        if (r6 > 1.0f) goto L35;
        r4.setAlpha(r6);     // Catch: Exception -> L11
        return;
    L35:
        return;
    L14:
        if ((r5 instanceof Float) == false) goto L22;
        float r7 = ((Float) r5).floatValue();     // Catch: Exception -> L11
        if (r7 >= 0.0f) goto L18;
        return;
    L18:
        if (r7 > 1.0f) goto L37;
        r4.setAlpha(r7);     // Catch: Exception -> L11
        return;
    L37:
        return;
    L22:
        if ((r5 instanceof Double) == false) goto L29;
        float r8 = ((Double) r5).floatValue();     // Catch: Exception -> L11
        if (r8 >= 0.0f) goto L26;
        return;
    L26:
        if (r8 > 1.0f) goto L39;
        r4.setAlpha(r8);     // Catch: Exception -> L11
        return;
    L39:
        return;
    L29:
        q0.b("AttributeUtil", "alpha 无效");     // Catch: Exception -> L11
    }

    private static void a(TextView r3, c r4, Object r5) {
    L10:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L4:
        switch(C0242a.f52733a[r4.ordinal()]) {
            case 19: goto L83;
            case 20: goto L79;
            case 21: goto L89;
            case 22: goto L67;
            case 23: goto L63;
            case 24: goto L59;
            case 25: goto L55;
            case 26: goto L37;
            case 27: goto L33;
            case 28: goto L29;
            case 29: goto L91;
            case 30: goto L91;
            case 31: goto L91;
            case 32: goto L91;
            case 33: goto L25;
            case 34: goto L21;
            case 35: goto L17;
            case 36: goto L13;
            case 37: goto L7;
            default: goto L91;
        };     // Catch: Exception -> L10
    L89:
    L76:
        e = move-exception;
        q0.b("AttributeUtil", "Failed to set textSize: " + e.getMessage());     // Catch: Exception -> L10
        return;
    L73:
        if ((r5 instanceof Integer) == false) goto L106;
        r3.setTextSize(0, ((Integer) r5).intValue());     // Catch: Exception -> L76
        return;
    L106:
        return;
    L91:
        return;
    L7:
        if ((r5 instanceof String) == false) goto L92;
        r3.setLineSpacing(0.0f, Float.parseFloat(r5.toString()));     // Catch: Exception -> L10
        return;
    L92:
        return;
    L13:
        if ((r5 instanceof String) == false) goto L93;
        r3.setLineSpacing(Integer.parseInt(r5.toString()), 1.0f);     // Catch: Exception -> L10
        return;
    L93:
        return;
    L17:
        if ((r5 instanceof String) == false) goto L94;
        r3.setIncludeFontPadding(Boolean.parseBoolean(r5.toString()));     // Catch: Exception -> L10
        return;
    L94:
        return;
    L21:
        if ((r5 instanceof String) == false) goto L95;
        r3.setMarqueeRepeatLimit(Integer.parseInt(r5.toString()));     // Catch: Exception -> L10
        return;
    L95:
        return;
    L25:
        if ((r5 instanceof String) == false) goto L96;
        r3.setSingleLine(Boolean.parseBoolean(r5.toString()));     // Catch: Exception -> L10
        return;
    L96:
        return;
    L29:
        if ((r5 instanceof Integer) == false) goto L97;
        r3.setCompoundDrawablePadding(((Integer) r5).intValue());     // Catch: Exception -> L10
        return;
    L97:
        return;
    L33:
        if ((r5 instanceof String) == false) goto L98;
        r3.setGravity(com.mbridge.msdk.config.dynamic.c.a().c(r5.toString()));     // Catch: Exception -> L10
        return;
    L98:
        return;
    L37:
        if ((r5 instanceof String) == true) goto L39;
        return;
    L39:
        if ("end".equalsIgnoreCase(r5.toString()) == false) goto L43;
        r3.setEllipsize(TextUtils.TruncateAt.END);     // Catch: Exception -> L10
        return;
    L43:
        if ("start".equalsIgnoreCase(r5.toString()) == false) goto L47;
        r3.setEllipsize(TextUtils.TruncateAt.START);     // Catch: Exception -> L10
        return;
    L47:
        if ("middle".equalsIgnoreCase(r5.toString()) == false) goto L51;
        r3.setEllipsize(TextUtils.TruncateAt.MIDDLE);     // Catch: Exception -> L10
        return;
    L51:
        if ("marquee".equalsIgnoreCase(r5.toString()) == false) goto L100;
        r3.setEllipsize(TextUtils.TruncateAt.MARQUEE);     // Catch: Exception -> L10
        return;
    L100:
        return;
    L55:
        if ((r5 instanceof String) == false) goto L101;
        r3.setLines(Integer.parseInt(r5.toString()));     // Catch: Exception -> L10
        return;
    L101:
        return;
    L59:
        if ((r5 instanceof String) == false) goto L102;
        r3.setMinLines(Integer.parseInt(r5.toString()));     // Catch: Exception -> L10
        return;
    L102:
        return;
    L63:
        if ((r5 instanceof String) == false) goto L103;
        r3.setMaxLines(Integer.parseInt(r5.toString()));     // Catch: Exception -> L10
        return;
    L103:
        return;
    L67:
        if ((r5 instanceof String) == true) goto L69;
        return;
    L69:
        if ("bold".equalsIgnoreCase(r5.toString()) == false) goto L105;
        r3.setTypeface(Typeface.defaultFromStyle(1));     // Catch: Exception -> L10
        return;
    L105:
        return;
    L79:
        if ((r5 instanceof Integer) == false) goto L108;
        r3.setTextColor(((Integer) r5).intValue());     // Catch: Exception -> L10
        return;
    L108:
        return;
    L83:
        if ((r5 instanceof String) == false) goto L109;
        r3.setText(r5.toString());     // Catch: Exception -> L10
        return;
    }

    private static void a(EditText r3, c r4, Object r5) {
    L7:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L4:
        if ((r5 instanceof String) == true) goto L9;
        q0.b("AttributeUtil", r4 + "无效");     // Catch: Exception -> L7
        return;
    L9:
        String r6 = r5.toString();     // Catch: Exception -> L7
        int r7 = C0242a.f52733a[r4.ordinal()];     // Catch: Exception -> L7
        switch(r7) {
            case 23: goto L25;
            case 24: goto L23;
            case 25: goto L21;
            default: goto L11;
        };     // Catch: Exception -> L7
    L11:
        switch(r7) {
            case 38: goto L19;
            case 39: goto L17;
            case 40: goto L15;
            case 41: goto L13;
            default: goto L12;
        };     // Catch: Exception -> L7
    L12:
        return;
    L13:
        r3.setCursorVisible(Boolean.parseBoolean(r6));     // Catch: Exception -> L7
        return;
    L15:
        r3.setTextIsSelectable(Boolean.parseBoolean(r6));     // Catch: Exception -> L7
        return;
    L17:
        r3.setInputType(a(r6));     // Catch: Exception -> L7
        return;
    L19:
        r3.setHint(r5.toString());     // Catch: Exception -> L7
        return;
    L21:
        r3.setLines(Integer.parseInt(r6));     // Catch: Exception -> L7
        return;
    L23:
        r3.setMinLines(Integer.parseInt(r6));     // Catch: Exception -> L7
        return;
    L25:
        r3.setMaxLines(Integer.parseInt(r6));     // Catch: Exception -> L7
    }

    private static void a(Button r3, c r4, Object r5) {
        int r6 = C0242a.f52733a[r4.ordinal()];     // Catch: Exception -> L28
        if (r6 == 42) goto L25;
        switch(r6) {
            case 19: goto L21;
            case 20: goto L17;
            case 21: goto L13;
            case 22: goto L7;
            default: goto L32;
        };     // Catch: Exception -> L28
    L32:
        return;
    L7:
        if ((r5 instanceof String) == true) goto L9;
        return;
    L9:
        if ("bold".equalsIgnoreCase(r5.toString()) == false) goto L34;
        r3.setTypeface(Typeface.defaultFromStyle(1));     // Catch: Exception -> L28
        return;
    L34:
        return;
    L13:
        if ((r5 instanceof Integer) == false) goto L35;
        r3.setTextSize(((Integer) r5).intValue());     // Catch: Exception -> L28
        return;
    L35:
        return;
    L17:
        if ((r5 instanceof Integer) == false) goto L36;
        r3.setTextColor(((Integer) r5).intValue());     // Catch: Exception -> L28
        return;
    L36:
        return;
    L21:
        if ((r5 instanceof String) == false) goto L37;
        r3.setText(r5.toString());     // Catch: Exception -> L28
        return;
    L37:
        return;
    L25:
        if ((r5 instanceof String) == false) goto L38;
        r3.setAllCaps(Boolean.parseBoolean(r5.toString()));     // Catch: Exception -> L28
        return;
    L38:
        return;
    L28:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
    }

    private static void a(ImageView r3, c r4, Object r5) {
    L29:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L3:
        switch(C0242a.f52733a[r4.ordinal()]) {
            case 43: goto L26;
            case 44: goto L22;
            case 45: goto L18;
            case 46: goto L14;
            case 47: goto L10;
            case 48: goto L6;
            default: goto L33;
        };     // Catch: Exception -> L29
    L33:
        return;
    L6:
        if ((r5 instanceof Integer) == false) goto L34;
        r3.setColorFilter(((Integer) r5).intValue());     // Catch: Exception -> L29
        return;
    L34:
        return;
    L10:
        if ((r5 instanceof Integer) == false) goto L35;
        r3.setMaxHeight(((Integer) r5).intValue());     // Catch: Exception -> L29
        return;
    L35:
        return;
    L14:
        if ((r5 instanceof Integer) == false) goto L36;
        r3.setMaxWidth(((Integer) r5).intValue());     // Catch: Exception -> L29
        return;
    L36:
        return;
    L18:
        if ((r5 instanceof String) == false) goto L37;
        r3.setAdjustViewBounds(Boolean.parseBoolean(r5.toString()));     // Catch: Exception -> L29
        return;
    L37:
        return;
    L22:
        if ((r5 instanceof String) == false) goto L38;
        r3.setScaleType(b(r5.toString()));     // Catch: Exception -> L29
        return;
    L38:
        return;
    L26:
        if ((r5 instanceof Integer) == false) goto L39;
        r3.setImageResource(((Integer) r5).intValue());     // Catch: Exception -> L29
        return;
    }

    private static void a(ListView r3, c r4, Object r5, String r6) {
    L36:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L3:
        switch(C0242a.f52733a[r4.ordinal()]) {
            case 49: goto L31;
            case 50: goto L27;
            case 51: goto L18;
            case 52: goto L14;
            case 53: goto L10;
            case 54: goto L6;
            default: goto L40;
        };     // Catch: Exception -> L36
    L40:
        return;
    L6:
        if (TextUtils.isEmpty(r6) == true) goto L41;
        r3.setTranscriptMode(e(r6));     // Catch: Exception -> L36
        return;
    L41:
        return;
    L10:
        if ((r5 instanceof String) == false) goto L42;
        r3.setStackFromBottom(Boolean.parseBoolean(r5.toString()));     // Catch: Exception -> L36
        return;
    L42:
        return;
    L14:
        if ((r5 instanceof Integer) == false) goto L43;
        r3.setSelector(((Integer) r5).intValue());     // Catch: Exception -> L36
        return;
    L43:
        return;
    L18:
        if ((r5 instanceof String) == true) goto L20;
        return;
    L20:
        if ("none".equalsIgnoreCase(r5.toString()) == false) goto L23;
        r3.setVerticalScrollBarEnabled(false);     // Catch: Exception -> L36
    L23:
        if ("false".equalsIgnoreCase(r5.toString()) == false) goto L45;
        r3.setScrollbarFadingEnabled(false);     // Catch: Exception -> L36
        return;
    L45:
        return;
    L27:
        if ((r5 instanceof Integer) == false) goto L46;
        r3.setDividerHeight(((Integer) r5).intValue());     // Catch: Exception -> L36
        return;
    L46:
        return;
    L31:
        if (TextUtils.isEmpty(r6) == false) goto L33;
        return;
    L33:
        if (r6.startsWith("@null") == false) goto L48;
        r3.setDivider(null);     // Catch: Exception -> L36
        return;
    }

    private static void a(GridView r3, c r4, Object r5) {
    L20:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L3:
        if ((r5 instanceof String) == false) goto L24;
        String r6 = (String) r5;     // Catch: Exception -> L20
        switch(C0242a.f52733a[r4.ordinal()]) {
            case 55: goto L18;
            case 56: goto L16;
            case 57: goto L14;
            case 58: goto L11;
            case 59: goto L8;
            default: goto L25;
        };     // Catch: Exception -> L20
    L8:
        r3.setColumnWidth(com.mbridge.msdk.config.dynamic.c.a().a(r6));     // Catch: Exception -> L20
        return;
    L14:
        r3.setHorizontalSpacing(com.mbridge.msdk.config.dynamic.c.a().a(r6));     // Catch: Exception -> L20
        return;
    L16:
        r3.setVerticalSpacing(com.mbridge.msdk.config.dynamic.c.a().a(r6));     // Catch: Exception -> L20
        return;
    L18:
        r3.setNumColumns(Integer.parseInt(r6));     // Catch: Exception -> L20
        return;
    L25:
        return;
    L11:
        if (TextUtils.isEmpty(r6) == true) goto L26;
        r3.setStretchMode(d(r6));     // Catch: Exception -> L20
        return;
    L26:
        return;
    }

    private static void a(ScrollView r3, c r4, Object r5) {
    L27:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L3:
        if ((r5 instanceof String) == false) goto L31;
        String r6 = (String) r5;     // Catch: Exception -> L27
        int r7 = C0242a.f52733a[r4.ordinal()];     // Catch: Exception -> L27
        if (r7 == 51) goto L19;
        if (r7 != 60) goto L10;
        r3.setFillViewport(Boolean.parseBoolean(r6));     // Catch: Exception -> L27
        return;
    L10:
        if (r7 == 61) goto L13;
        return;
    L13:
        if (TextUtils.isEmpty(r6) == true) goto L33;
        r3.setScrollBarStyle(c(r6));     // Catch: Exception -> L27
        return;
    L33:
        return;
    L19:
        if (TextUtils.isEmpty(r6) == false) goto L21;
        return;
    L21:
        if ("none".equalsIgnoreCase(r6) == false) goto L24;
        r3.setVerticalScrollBarEnabled(false);     // Catch: Exception -> L27
    L24:
        if ("false".equalsIgnoreCase(r6) == false) goto L35;
        r3.setScrollbarFadingEnabled(false);     // Catch: Exception -> L27
        return;
    L35:
        return;
    }

    private static void a(LinearLayout r3, c r4, Object r5) {
    L21:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L3:
        if ((r5 instanceof String) == false) goto L8;
        String r6 = (String) r5;     // Catch: Exception -> L21
        int r7 = C0242a.f52733a[r4.ordinal()];     // Catch: Exception -> L21
        if (r7 == 27) goto L19;
        switch(r7) {
            case 62: goto L14;
            case 63: goto L11;
            case 64: goto L9;
            default: goto L25;
        };     // Catch: Exception -> L21
    L9:
        r3.setBaselineAligned(Boolean.parseBoolean(r6));     // Catch: Exception -> L21
        return;
    L11:
        r3.setWeightSum(Float.parseFloat(r6));     // Catch: Exception -> L21
        return;
    L25:
        return;
    L14:
        if ("horizontal".equalsIgnoreCase(r6) == false) goto L17;
        r3.setOrientation(0);     // Catch: Exception -> L21
        return;
    L17:
        r3.setOrientation(1);     // Catch: Exception -> L21
        return;
    L19:
        r3.setGravity(com.mbridge.msdk.config.dynamic.c.a().c(r6));     // Catch: Exception -> L21
        return;
    }

    private static void a(RelativeLayout r3, c r4, Object r5) {
    L14:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L3:
        if ((r5 instanceof String) == false) goto L9;
        String r6 = (String) r5;     // Catch: Exception -> L14
        int r7 = C0242a.f52733a[r4.ordinal()];     // Catch: Exception -> L14
        if (r7 != 27) goto L8;
        r3.setGravity(com.mbridge.msdk.config.dynamic.c.a().c(r6));     // Catch: Exception -> L14
        return;
    L8:
        if (r7 != 65) goto L18;
        r3.setIgnoreGravity(com.mbridge.msdk.config.dynamic.c.a().d(r6));     // Catch: Exception -> L14
        return;
    L18:
        return;
    }

    private static void a(FrameLayout r3, c r4, Object r5) {
    L14:
        e = move-exception;
        q0.b("AttributeUtil", e.getMessage());
        return;
    L3:
        if ((r5 instanceof String) == false) goto L9;
        String r6 = (String) r5;     // Catch: Exception -> L14
        int r7 = C0242a.f52733a[r4.ordinal()];     // Catch: Exception -> L14
        if (r7 != 66) goto L8;
        r3.setForegroundGravity(com.mbridge.msdk.config.dynamic.c.a().c(r6));     // Catch: Exception -> L14
        return;
    L8:
        if (r7 != 67) goto L18;
        r3.setMeasureAllChildren(Boolean.parseBoolean(r6));     // Catch: Exception -> L14
        return;
    L18:
        return;
    }

    private static void a(ProgressBar r3, c r4, Object r5) {
    L9:
        th = move-exception;
        q0.b("AttributeUtil", th.getMessage());
        return;
    L4:
        switch(C0242a.f52733a[r4.ordinal()]) {
            case 68: goto L49;
            case 69: goto L45;
            case 70: goto L47;
            default: goto L53;
        };
    L45:
    L23:
        e = move-exception;
        q0.b("AttributeUtil", "Failed to set max: " + e.getMessage());     // Catch: Throwable -> L9
        return;
    L20:
        if ((r5 instanceof String) == false) goto L26;
        r3.setMax(Integer.parseInt(r5.toString()));     // Catch: Throwable -> L9 Exception -> L23
        return;
    L26:
        if ((r5 instanceof Integer) == false) goto L51;
        r3.setMax(((Integer) r5).intValue());     // Catch: Throwable -> L9 Exception -> L23
        return;
    L51:
        return;
    L47:
        Resources r6 = com.mbridge.msdk.foundation.controller.c.n().d().getResources();     // Catch: Throwable -> L9 Exception -> L11
        if ((r5 instanceof Integer) == false) goto L13;
        Drawable r7 = r6.getDrawable(((Integer) r5).intValue(), com.mbridge.msdk.foundation.controller.c.n().d().getTheme());     // Catch: Throwable -> L9 Exception -> L11
    L14:
        if (r7 == null) goto L50;
        r3.setProgressDrawable(r7);     // Catch: Throwable -> L9 Exception -> L11
        return;
    L50:
        return;
    L13:
        r7 = null;
    L11:
        e = move-exception;
        q0.b("AttributeUtil", "Failed to set progressDrawable: " + e.getMessage());     // Catch: Throwable -> L9
        return;
    L49:
    L35:
        e = move-exception;
        q0.b("AttributeUtil", "Failed to set progress: " + e.getMessage());     // Catch: Throwable -> L9
        return;
    L32:
        if ((r5 instanceof String) == false) goto L38;
        r3.setProgress(Integer.parseInt(r5.toString()));     // Catch: Throwable -> L9 Exception -> L35
        return;
    L38:
        if ((r5 instanceof Integer) == false) goto L52;
        r3.setProgress(((Integer) r5).intValue());     // Catch: Throwable -> L9 Exception -> L35
        return;
    L52:
        return;
    }

    private static int a(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return 1;
    L5:
        String r7 = r6.toLowerCase();
        r7.getClass();
        byte r5 = -1;
        switch(r7.hashCode()) {
            case -1034364087: goto L29;
            case 3076014: goto L25;
            case 3560141: goto L21;
            case 106642798: goto L17;
            case 884114120: goto L13;
            case 1793702779: goto L9;
            default: goto L32;
        };
    L32:
        switch(r5) {
            case 0: goto L42;
            case 1: goto L40;
            case 2: goto L38;
            case 3: goto L37;
            case 4: goto L35;
            case 5: goto L34;
            default: goto L33;
        };
    L33:
        return 1;
    L34:
        return 4;
    L35:
        return 129;
    L37:
        return 3;
    L38:
        return 36;
    L40:
        return 20;
    L42:
        return 2;
    L9:
        if (r7.equals("datetime") == false) goto L32;
        r5 = 5;
        goto L32
    L13:
        if (r7.equals("textpassword") == false) goto L32;
        r5 = 4;
        goto L32
    L17:
        if (r7.equals("phone") == false) goto L32;
        r5 = 3;
        goto L32
    L21:
        if (r7.equals("time") == false) goto L32;
        r5 = 2;
        goto L32
    L25:
        if (r7.equals("date") == false) goto L32;
        r5 = 1;
        goto L32
    L29:
        if (r7.equals("number") == false) goto L32;
        r5 = 0;
        goto L32
    }

    private static ViewGroup.LayoutParams a(ViewGroup r3) {
        if ((r3 instanceof LinearLayout) == false) goto L7;
        return new LinearLayout.LayoutParams(-1, -1);
    L7:
        if ((r3 instanceof RelativeLayout) == false) goto L11;
        return new RelativeLayout.LayoutParams(-1, -1);
    L11:
        if ((r3 instanceof FrameLayout) == false) goto L15;
        return new FrameLayout.LayoutParams(-1, -1);
    L15:
        if ((r3 instanceof GridLayout) == false) goto L19;
        return new GridLayout.LayoutParams();
    L19:
        return new ViewGroup.LayoutParams(-1, -1);
    }
}
