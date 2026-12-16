package com.mbridge.msdk.config.dynamic.utils;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.GravityCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.tools.q0;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f52734a = null;

        static {
            int[] r3 = new int[c.values().length];
            f52734a = r3;
            r3[c.H0.ordinal()] = 1;     // Catch: NoSuchFieldError -> L42
        L104:
            f52734a[c.I0.ordinal()] = 2;     // Catch: NoSuchFieldError -> L43
        L126:
            f52734a[c.f52779l.ordinal()] = 3;     // Catch: NoSuchFieldError -> L44
        L136:
            f52734a[c.f52791o.ordinal()] = 4;     // Catch: NoSuchFieldError -> L45
        L142:
            f52734a[c.f52783m.ordinal()] = 5;     // Catch: NoSuchFieldError -> L46
        L88:
            f52734a[c.f52795p.ordinal()] = 6;     // Catch: NoSuchFieldError -> L47
        L92:
            f52734a[c.f52787n.ordinal()] = 7;     // Catch: NoSuchFieldError -> L48
        L116:
            f52734a[c.f52799q.ordinal()] = 8;     // Catch: NoSuchFieldError -> L49
        L120:
            f52734a[c.f52802r.ordinal()] = 9;     // Catch: NoSuchFieldError -> L50
        L146:
            f52734a[c.N0.ordinal()] = 10;     // Catch: NoSuchFieldError -> L51
        L150:
            f52734a[c.f52741b1.ordinal()] = 11;     // Catch: NoSuchFieldError -> L52
        L96:
            f52734a[c.J0.ordinal()] = 12;     // Catch: NoSuchFieldError -> L53
        L102:
            f52734a[c.K0.ordinal()] = 13;     // Catch: NoSuchFieldError -> L54
        L124:
            f52734a[c.V0.ordinal()] = 14;     // Catch: NoSuchFieldError -> L55
        L130:
            f52734a[c.U0.ordinal()] = 15;     // Catch: NoSuchFieldError -> L56
        L154:
            f52734a[c.M0.ordinal()] = 16;     // Catch: NoSuchFieldError -> L57
        L82:
            f52734a[c.T0.ordinal()] = 17;     // Catch: NoSuchFieldError -> L58
        L108:
            f52734a[c.Z0.ordinal()] = 18;     // Catch: NoSuchFieldError -> L59
        L112:
            f52734a[c.X0.ordinal()] = 19;     // Catch: NoSuchFieldError -> L60
        L134:
            f52734a[c.f52737a1.ordinal()] = 20;     // Catch: NoSuchFieldError -> L61
        L140:
            f52734a[c.Y0.ordinal()] = 21;     // Catch: NoSuchFieldError -> L62
        L86:
            f52734a[c.P0.ordinal()] = 22;     // Catch: NoSuchFieldError -> L63
        L90:
            f52734a[c.O0.ordinal()] = 23;     // Catch: NoSuchFieldError -> L64
        L114:
            f52734a[c.Q0.ordinal()] = 24;     // Catch: NoSuchFieldError -> L65
        L118:
            f52734a[c.R0.ordinal()] = 25;     // Catch: NoSuchFieldError -> L66
        L144:
            f52734a[c.f52753e1.ordinal()] = 26;     // Catch: NoSuchFieldError -> L67
        L148:
            f52734a[c.W0.ordinal()] = 27;     // Catch: NoSuchFieldError -> L68
        L94:
            f52734a[c.f52757f1.ordinal()] = 28;     // Catch: NoSuchFieldError -> L69
        L100:
            f52734a[c.f52745c1.ordinal()] = 29;     // Catch: NoSuchFieldError -> L70
        L122:
            f52734a[c.f52761g1.ordinal()] = 30;     // Catch: NoSuchFieldError -> L71
        L128:
            f52734a[c.f52765h1.ordinal()] = 31;     // Catch: NoSuchFieldError -> L72
        L152:
            f52734a[c.f52769i1.ordinal()] = 32;     // Catch: NoSuchFieldError -> L73
        L80:
            f52734a[c.S0.ordinal()] = 33;     // Catch: NoSuchFieldError -> L74
        L106:
            f52734a[c.f52773j1.ordinal()] = 34;     // Catch: NoSuchFieldError -> L75
        L110:
            f52734a[c.f52777k1.ordinal()] = 35;     // Catch: NoSuchFieldError -> L76
        L132:
            f52734a[c.f52793o1.ordinal()] = 36;     // Catch: NoSuchFieldError -> L77
        L138:
            f52734a[c.f52797p1.ordinal()] = 37;     // Catch: NoSuchFieldError -> L78
        L84:
            f52734a[c.L0.ordinal()] = 38;     // Catch: NoSuchFieldError -> L79
            return;
        }
    }

    private static void A(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L8;
        ((ViewGroup.MarginLayoutParams) r3).leftMargin = ((Integer) r4).intValue();
        return;
    L8:
        q0.b("ComponentLayoutParams", "handleMarginLeft 无效");
    }

    private static void B(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L8;
        ((ViewGroup.MarginLayoutParams) r3).rightMargin = ((Integer) r4).intValue();
        return;
    L8:
        q0.b("ComponentLayoutParams", "handleMarginRight 无效");
    }

    private static void C(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L8;
        ViewGroup.MarginLayoutParams r5 = (ViewGroup.MarginLayoutParams) r3;
        r5.setMarginStart(((Integer) r4).intValue());
        return;
    L8:
        q0.b("ComponentLayoutParams", "handleMarginStart 无效");
    }

    private static void D(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L8;
        ((ViewGroup.MarginLayoutParams) r3).topMargin = ((Integer) r4).intValue();
        return;
    L8:
        q0.b("ComponentLayoutParams", "handleMarginTop 无效");
    }

    private static void E(ViewGroup.LayoutParams r3, Object r4) {
        if ((r4 instanceof String) == true) goto L5;
        return;
    L5:
        if ((r3 instanceof LinearLayout.LayoutParams) == true) goto L7;
        return;
    L7:
        if ("horizontal".equalsIgnoreCase(r4.toString()) == false) goto L11;
        ((LinearLayout.LayoutParams) r3).gravity = 16;
        return;
    L11:
        if ("vertical".equalsIgnoreCase(r4.toString()) == false) goto L16;
        ((LinearLayout.LayoutParams) r3).gravity = 1;
        return;
    }

    private static void F(ViewGroup.LayoutParams r3, Object r4) {
        if ((r4 instanceof String) == true) goto L5;
        return;
    L5:
        if ((r3 instanceof GridLayout.LayoutParams) == false) goto L14;
        GridLayout.Spec r5 = GridLayout.spec(Integer.parseInt(r4.toString()));     // Catch: NumberFormatException -> L8
        ((GridLayout.LayoutParams) r3).rowSpec = r5;     // Catch: NumberFormatException -> L8
        return;
    L8:
        e = move-exception;
        q0.b("ComponentLayoutParams", e.getMessage());
        return;
    }

    private static void G(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L9;
        ((RelativeLayout.LayoutParams) r3).addRule(17, ((Integer) r4).intValue());
        return;
    }

    private static void H(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L9;
        ((RelativeLayout.LayoutParams) r3).addRule(0, ((Integer) r4).intValue());
        return;
    }

    private static void I(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L9;
        ((RelativeLayout.LayoutParams) r3).addRule(1, ((Integer) r4).intValue());
        return;
    }

    private static void J(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L9;
        ((RelativeLayout.LayoutParams) r3).addRule(16, ((Integer) r4).intValue());
        return;
    }

    private static void K(ViewGroup.LayoutParams r3, Object r4) {
        if ((r4 instanceof String) == true) goto L5;
        return;
    L5:
        if ((r3 instanceof LinearLayout.LayoutParams) == false) goto L14;
        float r5 = Float.parseFloat(r4.toString());     // Catch: NumberFormatException -> L8
        ((LinearLayout.LayoutParams) r3).weight = r5;     // Catch: NumberFormatException -> L8
        return;
    L8:
        e = move-exception;
        q0.b("ComponentLayoutParams", e.getMessage());
        return;
    }

    private static void L(ViewGroup.LayoutParams r3, Object r4) {
    L14:
        e = move-exception;
        q0.b("ComponentLayoutParams", e.getMessage());
        return;
    L4:
        if ((r4 instanceof String) == false) goto L20;
        String r5 = r4.toString();     // Catch: Exception -> L14
        if (r5.startsWith("f") == false) goto L8;
    L17:
        r3.width = -1;     // Catch: Exception -> L14
        return;
    L8:
        if (r5.startsWith(CmcdData.OBJECT_TYPE_MANIFEST) == true) goto L17;
        if (r5.startsWith("wrap") == false) goto L16;
        r3.width = -2;     // Catch: Exception -> L14
        return;
    L16:
        return;
    L20:
        if ((r4 instanceof Integer) == false) goto L23;
        r3.width = ((Integer) r4).intValue();     // Catch: Exception -> L14
        return;
    L23:
        q0.b("ComponentLayoutParams", "width 无效");     // Catch: Exception -> L14
    }

    public static ViewGroup.LayoutParams a(String r3, Object r4, ViewGroup.LayoutParams r5) {
        c r6 = (c) com.mbridge.msdk.config.dynamic.c.a().b().get(r3);     // Catch: Exception -> L11
        if (r6 != null) goto L7;
        return null;
    L7:
        switch(a.f52734a[r6.ordinal()]) {
            case 1: goto L85;
            case 2: goto L83;
            case 3: goto L81;
            case 4: goto L79;
            case 5: goto L77;
            case 6: goto L75;
            case 7: goto L73;
            case 8: goto L71;
            case 9: goto L69;
            case 10: goto L67;
            case 11: goto L65;
            case 12: goto L63;
            case 13: goto L61;
            case 14: goto L59;
            case 15: goto L57;
            case 16: goto L55;
            case 17: goto L53;
            case 18: goto L51;
            case 19: goto L49;
            case 20: goto L47;
            case 21: goto L45;
            case 22: goto L43;
            case 23: goto L41;
            case 24: goto L39;
            case 25: goto L37;
            case 26: goto L35;
            case 27: goto L33;
            case 28: goto L31;
            case 29: goto L29;
            case 30: goto L27;
            case 31: goto L25;
            case 32: goto L23;
            case 33: goto L21;
            case 34: goto L19;
            case 35: goto L17;
            case 36: goto L15;
            case 37: goto L13;
            case 38: goto L9;
            default: goto L8;
        };     // Catch: Exception -> L11
    L8:
        return r5;
    L9:
        v(r5, r4);     // Catch: Exception -> L11
        return r5;
    L13:
        t(r5, r4);     // Catch: Exception -> L11
        return r5;
    L15:
        F(r5, r4);     // Catch: Exception -> L11
        return r5;
    L17:
        u(r5, r4);     // Catch: Exception -> L11
        return r5;
    L19:
        E(r5, r4);     // Catch: Exception -> L11
        return r5;
    L21:
        G(r5, r4);     // Catch: Exception -> L11
        return r5;
    L23:
        J(r5, r4);     // Catch: Exception -> L11
        return r5;
    L25:
        d(r5, r4);     // Catch: Exception -> L11
        return r5;
    L27:
        m(r5, r4);     // Catch: Exception -> L11
        return r5;
    L29:
        g(r5, r4);     // Catch: Exception -> L11
        return r5;
    L31:
        j(r5, r4);     // Catch: Exception -> L11
        return r5;
    L33:
        o(r5, r4);     // Catch: Exception -> L11
        return r5;
    L35:
        b(r5, r4);     // Catch: Exception -> L11
        return r5;
    L37:
        I(r5, r4);     // Catch: Exception -> L11
        return r5;
    L39:
        H(r5, r4);     // Catch: Exception -> L11
        return r5;
    L41:
        p(r5, r4);     // Catch: Exception -> L11
        return r5;
    L43:
        a(r5, r4);     // Catch: Exception -> L11
        return r5;
    L45:
        c(r5, r4);     // Catch: Exception -> L11
        return r5;
    L47:
        l(r5, r4);     // Catch: Exception -> L11
        return r5;
    L49:
        n(r5, r4);     // Catch: Exception -> L11
        return r5;
    L51:
        e(r5, r4);     // Catch: Exception -> L11
        return r5;
    L53:
        f(r5, r4);     // Catch: Exception -> L11
        return r5;
    L55:
        i(r5, r4);     // Catch: Exception -> L11
        return r5;
    L57:
        k(r5, r4);     // Catch: Exception -> L11
        return r5;
    L59:
        h(r5, r4);     // Catch: Exception -> L11
        return r5;
    L61:
        s(r5, r4);     // Catch: Exception -> L11
        return r5;
    L63:
        q(r5, r4);     // Catch: Exception -> L11
        return r5;
    L65:
        r(r5, r4);     // Catch: Exception -> L11
        return r5;
    L67:
        K(r5, r4);     // Catch: Exception -> L11
        return r5;
    L69:
        z(r5, r4);     // Catch: Exception -> L11
        return r5;
    L71:
        C(r5, r4);     // Catch: Exception -> L11
        return r5;
    L73:
        y(r5, r4);     // Catch: Exception -> L11
        return r5;
    L75:
        B(r5, r4);     // Catch: Exception -> L11
        return r5;
    L77:
        D(r5, r4);     // Catch: Exception -> L11
        return r5;
    L79:
        A(r5, r4);     // Catch: Exception -> L11
        return r5;
    L81:
        x(r5, r4);     // Catch: Exception -> L11
        return r5;
    L83:
        w(r5, r4);     // Catch: Exception -> L11
        return r5;
    L85:
        L(r5, r4);     // Catch: Exception -> L11
        return r5;
    L11:
        e = move-exception;
        e.printStackTrace();
        return r5;
    }

    private static void b(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L9;
        ((RelativeLayout.LayoutParams) r3).addRule(4, ((Integer) r4).intValue());
        return;
    }

    private static void c(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L9;
        ((RelativeLayout.LayoutParams) r3).addRule(8, ((Integer) r4).intValue());
        return;
    }

    private static void d(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L9;
        ((RelativeLayout.LayoutParams) r3).addRule(19, ((Integer) r4).intValue());
        return;
    }

    private static void e(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L9;
        ((RelativeLayout.LayoutParams) r3).addRule(5, ((Integer) r4).intValue());
        return;
    }

    private static void f(ViewGroup.LayoutParams r3, Object r4) {
        if ((r4 instanceof String) == true) goto L5;
        return;
    L5:
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L7;
        return;
    L7:
        if (Boolean.parseBoolean(r4.toString()) == false) goto L12;
        ((RelativeLayout.LayoutParams) r3).addRule(12);
        return;
    }

    private static void g(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L9;
        ((RelativeLayout.LayoutParams) r3).addRule(21, ((Integer) r4).intValue());
        return;
    }

    private static void h(ViewGroup.LayoutParams r3, Object r4) {
        if ((r4 instanceof String) == true) goto L5;
        return;
    L5:
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L7;
        return;
    L7:
        if (Boolean.parseBoolean(r4.toString()) == false) goto L12;
        ((RelativeLayout.LayoutParams) r3).addRule(9);
        return;
    }

    private static void i(ViewGroup.LayoutParams r3, Object r4) {
        if ((r4 instanceof String) == true) goto L5;
        return;
    L5:
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L7;
        return;
    L7:
        if (Boolean.parseBoolean(r4.toString()) == false) goto L12;
        ((RelativeLayout.LayoutParams) r3).addRule(11);
        return;
    }

    private static void j(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L9;
        ((RelativeLayout.LayoutParams) r3).addRule(20, ((Integer) r4).intValue());
        return;
    }

    private static void k(ViewGroup.LayoutParams r3, Object r4) {
        if ((r4 instanceof String) == true) goto L5;
        return;
    L5:
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L7;
        return;
    L7:
        if (Boolean.parseBoolean(r4.toString()) == false) goto L12;
        ((RelativeLayout.LayoutParams) r3).addRule(10);
        return;
    }

    private static void l(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L9;
        ((RelativeLayout.LayoutParams) r3).addRule(7, ((Integer) r4).intValue());
        return;
    }

    private static void m(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L9;
        ((RelativeLayout.LayoutParams) r3).addRule(18, ((Integer) r4).intValue());
        return;
    }

    private static void n(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L9;
        ((RelativeLayout.LayoutParams) r3).addRule(6, ((Integer) r4).intValue());
        return;
    }

    private static void o(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof String) == true) goto L7;
        return;
    L7:
        if (Boolean.parseBoolean((String) r4) == false) goto L12;
        RelativeLayout.LayoutParams r5 = (RelativeLayout.LayoutParams) r3;
        r5.addRule(20);
        r5.addRule(21);
        return;
    }

    private static void p(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L9;
        ((RelativeLayout.LayoutParams) r3).addRule(3, ((Integer) r4).intValue());
        return;
    }

    private static void q(ViewGroup.LayoutParams r3, Object r4) {
        if ((r4 instanceof String) == true) goto L5;
        return;
    L5:
        if ((r3 instanceof RelativeLayout.LayoutParams) == false) goto L11;
        if (Boolean.parseBoolean(r4.toString()) == false) goto L15;
        ((RelativeLayout.LayoutParams) r3).addRule(14);
        return;
    L15:
        return;
    L11:
        if ((r3 instanceof LinearLayout.LayoutParams) == false) goto L16;
        ((LinearLayout.LayoutParams) r3).gravity = 1;
        return;
    }

    private static void r(ViewGroup.LayoutParams r3, Object r4) {
        if ((r4 instanceof String) == true) goto L5;
        return;
    L5:
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L7;
        return;
    L7:
        if (Boolean.parseBoolean(r4.toString()) == false) goto L12;
        ((RelativeLayout.LayoutParams) r3).addRule(13);
        return;
    }

    private static void s(ViewGroup.LayoutParams r3, Object r4) {
        if ((r4 instanceof String) == false) goto L11;
        if ((r3 instanceof RelativeLayout.LayoutParams) == false) goto L11;
        if (Boolean.parseBoolean(r4.toString()) == false) goto L14;
        ((RelativeLayout.LayoutParams) r3).addRule(15);
        return;
    L14:
        return;
    L11:
        if ((r3 instanceof LinearLayout.LayoutParams) == false) goto L15;
        ((LinearLayout.LayoutParams) r3).gravity = 16;
        return;
    }

    private static void t(ViewGroup.LayoutParams r3, Object r4) {
        if ((r4 instanceof String) == true) goto L5;
        return;
    L5:
        if ((r3 instanceof GridLayout.LayoutParams) == false) goto L14;
        GridLayout.Spec r5 = GridLayout.spec(Integer.parseInt(r4.toString()));     // Catch: NumberFormatException -> L8
        ((GridLayout.LayoutParams) r3).columnSpec = r5;     // Catch: NumberFormatException -> L8
        return;
    L8:
        e = move-exception;
        q0.b("ComponentLayoutParams", e.getMessage());
        return;
    }

    private static void u(ViewGroup.LayoutParams r3, Object r4) {
        if ((r4 instanceof String) == true) goto L5;
        return;
    L5:
        if ((r3 instanceof FrameLayout.LayoutParams) == false) goto L9;
        int r5 = a(r4.toString());
        ((FrameLayout.LayoutParams) r3).gravity = r5;
        return;
    }

    private static void v(ViewGroup.LayoutParams r3, Object r4) {
        if ((r4 instanceof String) == true) goto L5;
        return;
    L5:
        if ((r3 instanceof FrameLayout.LayoutParams) == false) goto L9;
        int r5 = com.mbridge.msdk.config.dynamic.c.a().c(r4.toString());
        ((FrameLayout.LayoutParams) r3).gravity = r5;
        return;
    L9:
        if ((r3 instanceof LinearLayout.LayoutParams) == false) goto L13;
        int r6 = com.mbridge.msdk.config.dynamic.c.a().c(r4.toString());
        ((LinearLayout.LayoutParams) r3).gravity = r6;
        return;
    }

    private static void w(ViewGroup.LayoutParams r3, Object r4) {
    L14:
        e = move-exception;
        q0.b("ComponentLayoutParams", e.getMessage());
        return;
    L4:
        if ((r4 instanceof String) == false) goto L20;
        String r5 = r4.toString();     // Catch: Exception -> L14
        if (r5.startsWith("f") == false) goto L8;
    L17:
        r3.height = -1;     // Catch: Exception -> L14
        return;
    L8:
        if (r5.startsWith(CmcdData.OBJECT_TYPE_MANIFEST) == true) goto L17;
        if (r5.startsWith("wrap") == false) goto L16;
        r3.height = -2;     // Catch: Exception -> L14
        return;
    L16:
        return;
    L20:
        if ((r4 instanceof Integer) == false) goto L23;
        r3.height = ((Integer) r4).intValue();     // Catch: Exception -> L14
        return;
    L23:
        q0.b("ComponentLayoutParams", "height 无效");     // Catch: Exception -> L14
    }

    private static void x(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L8;
        int r5 = ((Integer) r4).intValue();
        ((ViewGroup.MarginLayoutParams) r3).setMargins(r5, r5, r5, r5);
        return;
    L8:
        q0.b("ComponentLayoutParams", "handleMargin 无效");
    }

    private static void y(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L8;
        ((ViewGroup.MarginLayoutParams) r3).bottomMargin = ((Integer) r4).intValue();
        return;
    L8:
        q0.b("ComponentLayoutParams", "handleMarginBottom 无效");
    }

    private static void z(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L8;
        ViewGroup.MarginLayoutParams r5 = (ViewGroup.MarginLayoutParams) r3;
        r5.setMarginEnd(((Integer) r4).intValue());
        return;
    L8:
        q0.b("ComponentLayoutParams", "handleMarginEnd 无效");
    }

    private static void a(ViewGroup.LayoutParams r3, Object r4) {
        if ((r3 instanceof RelativeLayout.LayoutParams) == true) goto L5;
        return;
    L5:
        if ((r4 instanceof Integer) == false) goto L9;
        ((RelativeLayout.LayoutParams) r3).addRule(2, ((Integer) r4).intValue());
        return;
    }

    private static int a(String r12) {
        if (r12 != null) goto L5;
    L86:
        return 0;
    L5:
        if (r12.isEmpty() == true) goto L86;
        String[] r13 = r12.split("\\|");
        int r3 = r13.length;
        int r4 = 0;
        int r5 = 0;
    L8:
        if (r4 >= r3) goto L85;
        String r6 = r13[r4].trim().toLowerCase();
        r6.getClass();
        int r7 = 8;
        byte r11 = -1;
        switch(r6.hashCode()) {
            case -1633016142: goto L65;
            case -1383228885: goto L61;
            case -1364013995: goto L57;
            case -831189901: goto L53;
            case -483365792: goto L49;
            case -348726240: goto L45;
            case -55726203: goto L41;
            case 100571: goto L37;
            case 115029: goto L33;
            case 3143043: goto L29;
            case 3317767: goto L25;
            case 108511772: goto L21;
            case 109757538: goto L17;
            case 1063616078: goto L13;
            default: goto L68;
        };
    L68:
        switch(r11) {
            case 0: goto L82;
            case 1: goto L81;
            case 2: goto L80;
            case 3: goto L83;
            case 4: goto L79;
            case 5: goto L78;
            case 6: goto L77;
            case 7: goto L76;
            case 8: goto L75;
            case 9: goto L74;
            case 10: goto L73;
            case 11: goto L72;
            case 12: goto L71;
            case 13: goto L70;
            default: goto L84;
        };
    L70:
        r7 = 1;
        goto L83
    L71:
        r7 = 8388611;
        goto L83
    L72:
        r7 = 5;
        goto L83
    L73:
        r7 = 3;
        goto L83
    L74:
        r7 = Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        goto L83
    L75:
        r7 = 48;
        goto L83
    L76:
        r7 = GravityCompat.END;
        goto L83
    L77:
        r7 = 128;
        goto L83
    L78:
        r7 = 16;
        goto L83
    L79:
        r7 = 7;
        goto L83
    L80:
        r7 = 17;
        goto L83
    L81:
        r7 = 80;
        goto L83
    L82:
        r7 = Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE;
    L83:
        r5 = r5 | r7;
    L84:
        r4 = r4 + 1;
        goto L8
    L13:
        if (r6.equals("center_horizontal") == false) goto L68;
        r11 = 13;
        goto L68
    L17:
        if (r6.equals("start") == false) goto L68;
        r11 = 12;
        goto L68
    L21:
        if (r6.equals("right") == false) goto L68;
        r11 = 11;
        goto L68
    L25:
        if (r6.equals("left") == false) goto L68;
        r11 = 10;
        goto L68
    L29:
        if (r6.equals("fill") == false) goto L68;
        r11 = 9;
        goto L68
    L33:
        if (r6.equals(ViewHierarchyConstants.DIMENSION_TOP_KEY) == false) goto L68;
        r11 = 8;
        goto L68
    L37:
        if (r6.equals("end") == false) goto L68;
        r11 = 7;
        goto L68
    L41:
        if (r6.equals("clip_vertical") == false) goto L68;
        r11 = 6;
        goto L68
    L45:
        if (r6.equals("center_vertical") == false) goto L68;
        r11 = 5;
        goto L68
    L49:
        if (r6.equals("fill_horizontal") == false) goto L68;
        r11 = 4;
        goto L68
    L53:
        if (r6.equals("clip_horizontal") == false) goto L68;
        r11 = 3;
        goto L68
    L57:
        if (r6.equals("center") == false) goto L68;
        r11 = 2;
        goto L68
    L61:
        if (r6.equals("bottom") == false) goto L68;
        r11 = 1;
        goto L68
    L65:
        if (r6.equals("fill_vertical") == false) goto L68;
        r11 = 0;
        goto L68
    L85:
        return r5;
    }
}
