package com.mbridge.msdk.config.dynamic;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.Key;
import androidx.core.view.GravityCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.dycreator.utils.e;
import com.mbridge.msdk.foundation.tools.q0;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.SoftReference;
import java.lang.reflect.Field;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile c f52729d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SoftReference<HashMap<String, com.mbridge.msdk.config.dynamic.utils.c>> f52730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f52731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<String, com.mbridge.msdk.config.dynamic.utils.c> f52732c;

    private c() {
        this.f52731b = com.mbridge.msdk.foundation.controller.c.n().d();
        d();
    }

    public static c a() {
        if (f52729d != null) goto L16;
        monitor-enter(c.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f52729d != null) goto L11;
        f52729d = new c();     // Catch: Throwable -> L9
    L11:
        monitor-exit(c.class);     // Catch: Throwable -> L9
    L16:
        return f52729d;
    }

    public HashMap b() {
        SoftReference<HashMap<String, com.mbridge.msdk.config.dynamic.utils.c>> r3 = this.f52730a;
        if (r3 != null) goto L5;
    L6:
        HashMap r4 = new HashMap(45);
        r4.put("layout_width", com.mbridge.msdk.config.dynamic.utils.c.H0);
        r4.put("layout_height", com.mbridge.msdk.config.dynamic.utils.c.I0);
        r4.put("orientation", com.mbridge.msdk.config.dynamic.utils.c.f52827z0);
        r4.put("layout_centerHorizontal", com.mbridge.msdk.config.dynamic.utils.c.J0);
        r4.put("layout_centerVertical", com.mbridge.msdk.config.dynamic.utils.c.K0);
        r4.put("layout_marginLeft", com.mbridge.msdk.config.dynamic.utils.c.f52791o);
        r4.put("layout_marginRight", com.mbridge.msdk.config.dynamic.utils.c.f52795p);
        r4.put("layout_margin", com.mbridge.msdk.config.dynamic.utils.c.f52779l);
        r4.put("layout_gravity", com.mbridge.msdk.config.dynamic.utils.c.L0);
        r4.put("layout_alignParentRight", com.mbridge.msdk.config.dynamic.utils.c.M0);
        r4.put("layout_weight", com.mbridge.msdk.config.dynamic.utils.c.N0);
        r4.put("contentDescription", com.mbridge.msdk.config.dynamic.utils.c.f52747d);
        r4.put("gravity", com.mbridge.msdk.config.dynamic.utils.c.J);
        r4.put("id", com.mbridge.msdk.config.dynamic.utils.c.f52735a);
        r4.put("layout_below", com.mbridge.msdk.config.dynamic.utils.c.O0);
        r4.put("layout_above", com.mbridge.msdk.config.dynamic.utils.c.P0);
        r4.put("layout_toLeftOf", com.mbridge.msdk.config.dynamic.utils.c.Q0);
        r4.put("layout_toRightOf", com.mbridge.msdk.config.dynamic.utils.c.R0);
        r4.put("layout_toEndOf", com.mbridge.msdk.config.dynamic.utils.c.S0);
        r4.put("background", com.mbridge.msdk.config.dynamic.utils.c.f52739b);
        r4.put("layout_marginTop", com.mbridge.msdk.config.dynamic.utils.c.f52783m);
        r4.put("layout_marginBottom", com.mbridge.msdk.config.dynamic.utils.c.f52787n);
        r4.put("layout_marginStart", com.mbridge.msdk.config.dynamic.utils.c.f52799q);
        r4.put("layout_marginEnd", com.mbridge.msdk.config.dynamic.utils.c.f52802r);
        r4.put("layout_alignParentBottom", com.mbridge.msdk.config.dynamic.utils.c.T0);
        r4.put("layout_alignParentTop", com.mbridge.msdk.config.dynamic.utils.c.U0);
        r4.put("layout_alignParentLeft", com.mbridge.msdk.config.dynamic.utils.c.V0);
        r4.put("layout_alignWithParentIfMissing", com.mbridge.msdk.config.dynamic.utils.c.W0);
        r4.put("layout_alignTop", com.mbridge.msdk.config.dynamic.utils.c.X0);
        r4.put("layout_alignBottom", com.mbridge.msdk.config.dynamic.utils.c.Y0);
        r4.put("layout_alignLeft", com.mbridge.msdk.config.dynamic.utils.c.Z0);
        r4.put("layout_alignRight", com.mbridge.msdk.config.dynamic.utils.c.f52737a1);
        r4.put("layout_centerInParent", com.mbridge.msdk.config.dynamic.utils.c.f52741b1);
        r4.put("layout_alignParentEnd", com.mbridge.msdk.config.dynamic.utils.c.f52745c1);
        this.f52730a = new SoftReference(r4);
    L8:
        return this.f52730a.get();
    L5:
        if (r3.get() != null) goto L8;
        goto L6
    }

    public HashMap<String, com.mbridge.msdk.config.dynamic.utils.c> c() {
        return this.f52732c;
    }

    public int d(String r5) {
        if (this.f52731b == null) goto L16;
        String r3 = com.mbridge.msdk.foundation.controller.c.n().i();
        if (TextUtils.isEmpty(r3) == false) goto L7;
        r3 = this.f52731b.getPackageName();
    L7:
        StringBuilder r4 = new StringBuilder();
        r4.append(r3);
        r4.append(".R$");
        String[] r6 = r5.split("\\.");
        r4.append(r6[1]);
        Class<?> r7 = Class.forName(r4.toString());     // Catch: Exception -> L10
        Object r8 = r7.newInstance();     // Catch: Exception -> L10
        Field r9 = r7.getDeclaredField(r6[2]);     // Catch: Exception -> L10
        r9.setAccessible(true);     // Catch: Exception -> L10
        return ((Integer) r9.get(r8)).intValue();
    L10:
        e = move-exception;
        e.printStackTrace();
        return 0;
    L16:
        return 0;
    }

    public int e(String r3) {
    L10:
        e = move-exception;
        q0.b("ComponentResource", e.getMessage());
        return 0;
    L4:
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return 0;
    L7:
        if (r3.startsWith("#") == false) goto L12;
        return Color.parseColor(r3);
    L12:
        return 0;
    }

    public int c(String r7) {
    L14:
        e = move-exception;
        q0.b("ComponentResource", e.getMessage());
        return 0;
    L4:
        if (TextUtils.isEmpty(r7) == false) goto L6;
        return 0;
    L6:
        String[] r8 = r7.split("\\|");     // Catch: Exception -> L14
        int r3 = r8.length;     // Catch: Exception -> L14
        int r4 = 0;
        int r5 = 0;
    L7:
        if (r4 >= r3) goto L51;
        String r6 = r8[r4].toLowerCase();     // Catch: Exception -> L14
        switch(r6.hashCode()) {
            case -1633016142: goto L47;
            case -1383228885: goto L44;
            case -1364013995: goto L41;
            case -483365792: goto L38;
            case -348726240: goto L35;
            case 100571: goto L32;
            case 115029: goto L29;
            case 3143043: goto L26;
            case 3317767: goto L23;
            case 108511772: goto L20;
            case 109757538: goto L17;
            case 1063616078: goto L12;
            default: goto L50;
        };     // Catch: Exception -> L14
    L50:
        r4 = r4 + 1;
        goto L7
    L12:
        if (r6.equals("center_horizontal") == false) goto L50;
        int r9 = 1;
    L49:
        r5 = r5 | r9;
        goto L50
    L17:
        if (r6.equals("start") == false) goto L50;
        r9 = 8388611;
        goto L49
    L20:
        if (r6.equals("right") == false) goto L50;
        r9 = 5;
        goto L49
    L23:
        if (r6.equals("left") == false) goto L50;
        r9 = 3;
        goto L49
    L26:
        if (r6.equals("fill") == false) goto L50;
        r9 = Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        goto L49
    L29:
        if (r6.equals(ViewHierarchyConstants.DIMENSION_TOP_KEY) == false) goto L50;
        r9 = 48;
        goto L49
    L32:
        if (r6.equals("end") == false) goto L50;
        r9 = GravityCompat.END;
        goto L49
    L35:
        if (r6.equals("center_vertical") == false) goto L50;
        r9 = 16;
        goto L49
    L38:
        if (r6.equals("fill_horizontal") == false) goto L50;
        r9 = 7;
        goto L49
    L41:
        if (r6.equals("center") == false) goto L50;
        r9 = 17;
        goto L49
    L44:
        if (r6.equals("bottom") == false) goto L50;
        r9 = 80;
        goto L49
    L47:
        if (r6.equals("fill_vertical") == false) goto L50;
        r9 = Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE;
        goto L49
    L51:
        return r5;
    }

    public int a(String r6) {
        return Integer.parseInt(r6);
    L4:
        int r3 = r6.indexOf("d");
        int r4 = r6.indexOf(CmcdData.STREAMING_FORMAT_SS);
        if (r3 != (-1)) goto L8;
        r3 = r4;
    L8:
        int r5 = Integer.parseInt(r6.substring(0, r3));
        if (r6.contains("d") == true) goto L11;
        r6.contains(CmcdData.STREAMING_FORMAT_SS);
        return r5;
    L11:
        return e.a(this.f52731b, r5);
    }

    public int a(String r4, String r5) {
        if (this.f52731b == null) goto L16;
        Context r3 = com.mbridge.msdk.foundation.controller.c.n().d();     // Catch: Exception -> L7
        String r6 = com.mbridge.msdk.foundation.controller.c.n().i();     // Catch: Exception -> L7
        if (TextUtils.isEmpty(r6) == false) goto L9;
        r6 = this.f52731b.getPackageName();     // Catch: Exception -> L7
    L9:
        return r3.getResources().getIdentifier(r5, r4, r6);
    L7:
        e = move-exception;
        e.printStackTrace();
        return 0;
    L16:
        return 0;
    }

    private void d() {
        HashMap<String, com.mbridge.msdk.config.dynamic.utils.c> r3 = new HashMap();
        this.f52732c = r3;
        r3.put("id", com.mbridge.msdk.config.dynamic.utils.c.f52735a);
        this.f52732c.put("background", com.mbridge.msdk.config.dynamic.utils.c.f52739b);
        this.f52732c.put("visibility", com.mbridge.msdk.config.dynamic.utils.c.f52743c);
        this.f52732c.put("contentDescription", com.mbridge.msdk.config.dynamic.utils.c.f52747d);
        this.f52732c.put("padding", com.mbridge.msdk.config.dynamic.utils.c.f52751e);
        this.f52732c.put("paddingTop", com.mbridge.msdk.config.dynamic.utils.c.f52755f);
        this.f52732c.put("paddingBottom", com.mbridge.msdk.config.dynamic.utils.c.f52759g);
        this.f52732c.put("paddingLeft", com.mbridge.msdk.config.dynamic.utils.c.f52763h);
        this.f52732c.put("paddingRight", com.mbridge.msdk.config.dynamic.utils.c.f52767i);
        this.f52732c.put("paddingStart", com.mbridge.msdk.config.dynamic.utils.c.f52771j);
        this.f52732c.put("paddingEnd", com.mbridge.msdk.config.dynamic.utils.c.f52775k);
        this.f52732c.put("layout_margin", com.mbridge.msdk.config.dynamic.utils.c.f52779l);
        this.f52732c.put("layout_marginTop", com.mbridge.msdk.config.dynamic.utils.c.f52783m);
        this.f52732c.put("layout_marginBottom", com.mbridge.msdk.config.dynamic.utils.c.f52787n);
        this.f52732c.put("layout_marginLeft", com.mbridge.msdk.config.dynamic.utils.c.f52791o);
        this.f52732c.put("layout_marginRight", com.mbridge.msdk.config.dynamic.utils.c.f52795p);
        this.f52732c.put("layout_marginStart", com.mbridge.msdk.config.dynamic.utils.c.f52799q);
        this.f52732c.put("layout_marginEnd", com.mbridge.msdk.config.dynamic.utils.c.f52802r);
        this.f52732c.put("alpha", com.mbridge.msdk.config.dynamic.utils.c.f52805s);
        this.f52732c.put(Key.ROTATION, com.mbridge.msdk.config.dynamic.utils.c.f52808t);
        this.f52732c.put("scaleX", com.mbridge.msdk.config.dynamic.utils.c.f52811u);
        this.f52732c.put("scaleY", com.mbridge.msdk.config.dynamic.utils.c.f52814v);
        this.f52732c.put("translationX", com.mbridge.msdk.config.dynamic.utils.c.f52817w);
        this.f52732c.put("translationY", com.mbridge.msdk.config.dynamic.utils.c.f52820x);
        this.f52732c.put(ViewHierarchyConstants.TAG_KEY, com.mbridge.msdk.config.dynamic.utils.c.f52826z);
        this.f52732c.put("text", com.mbridge.msdk.config.dynamic.utils.c.B);
        this.f52732c.put("textColor", com.mbridge.msdk.config.dynamic.utils.c.C);
        this.f52732c.put("textSize", com.mbridge.msdk.config.dynamic.utils.c.D);
        this.f52732c.put("textStyle", com.mbridge.msdk.config.dynamic.utils.c.E);
        this.f52732c.put("maxLines", com.mbridge.msdk.config.dynamic.utils.c.F);
        this.f52732c.put("minLines", com.mbridge.msdk.config.dynamic.utils.c.G);
        this.f52732c.put("lines", com.mbridge.msdk.config.dynamic.utils.c.H);
        this.f52732c.put("ellipsize", com.mbridge.msdk.config.dynamic.utils.c.I);
        this.f52732c.put("gravity", com.mbridge.msdk.config.dynamic.utils.c.J);
        this.f52732c.put("drawablePadding", com.mbridge.msdk.config.dynamic.utils.c.K);
        this.f52732c.put("drawableStart", com.mbridge.msdk.config.dynamic.utils.c.L);
        this.f52732c.put("drawableEnd", com.mbridge.msdk.config.dynamic.utils.c.M);
        this.f52732c.put("drawableTop", com.mbridge.msdk.config.dynamic.utils.c.N);
        this.f52732c.put("drawableBottom", com.mbridge.msdk.config.dynamic.utils.c.O);
        this.f52732c.put("singleLine", com.mbridge.msdk.config.dynamic.utils.c.Q);
        this.f52732c.put("marqueeRepeatLimit", com.mbridge.msdk.config.dynamic.utils.c.R);
        this.f52732c.put("includeFontPadding", com.mbridge.msdk.config.dynamic.utils.c.S);
        this.f52732c.put("lineSpacingExtra", com.mbridge.msdk.config.dynamic.utils.c.T);
        this.f52732c.put("lineSpacingMultiplier", com.mbridge.msdk.config.dynamic.utils.c.U);
        this.f52732c.put(ViewHierarchyConstants.HINT_KEY, com.mbridge.msdk.config.dynamic.utils.c.X);
        this.f52732c.put("inputType", com.mbridge.msdk.config.dynamic.utils.c.Y);
        this.f52732c.put("maxLength", com.mbridge.msdk.config.dynamic.utils.c.Z);
        this.f52732c.put("textIsSelectable", com.mbridge.msdk.config.dynamic.utils.c.f52736a0);
        this.f52732c.put("cursorVisible", com.mbridge.msdk.config.dynamic.utils.c.f52740b0);
        this.f52732c.put("backgroundTint", com.mbridge.msdk.config.dynamic.utils.c.f52744c0);
        this.f52732c.put("allCaps", com.mbridge.msdk.config.dynamic.utils.c.f52748d0);
        this.f52732c.put("src", com.mbridge.msdk.config.dynamic.utils.c.f52752e0);
        this.f52732c.put("scaleType", com.mbridge.msdk.config.dynamic.utils.c.f52756f0);
        this.f52732c.put("adjustViewBounds", com.mbridge.msdk.config.dynamic.utils.c.f52760g0);
        this.f52732c.put("maxWidth", com.mbridge.msdk.config.dynamic.utils.c.f52764h0);
        this.f52732c.put("maxHeight", com.mbridge.msdk.config.dynamic.utils.c.f52768i0);
        this.f52732c.put("tint", com.mbridge.msdk.config.dynamic.utils.c.f52772j0);
        this.f52732c.put("divider", com.mbridge.msdk.config.dynamic.utils.c.f52776k0);
        this.f52732c.put("dividerHeight", com.mbridge.msdk.config.dynamic.utils.c.f52780l0);
        this.f52732c.put("scrollbars", com.mbridge.msdk.config.dynamic.utils.c.f52784m0);
        this.f52732c.put("listSelector", com.mbridge.msdk.config.dynamic.utils.c.f52788n0);
        this.f52732c.put("stackFromBottom", com.mbridge.msdk.config.dynamic.utils.c.f52792o0);
        this.f52732c.put("transcriptMode", com.mbridge.msdk.config.dynamic.utils.c.f52796p0);
        this.f52732c.put("numColumns", com.mbridge.msdk.config.dynamic.utils.c.f52806s0);
        this.f52732c.put("verticalSpacing", com.mbridge.msdk.config.dynamic.utils.c.f52809t0);
        this.f52732c.put("horizontalSpacing", com.mbridge.msdk.config.dynamic.utils.c.f52812u0);
        this.f52732c.put("stretchMode", com.mbridge.msdk.config.dynamic.utils.c.f52815v0);
        this.f52732c.put("columnWidth", com.mbridge.msdk.config.dynamic.utils.c.f52818w0);
        this.f52732c.put("fillViewport", com.mbridge.msdk.config.dynamic.utils.c.f52821x0);
        this.f52732c.put("scrollbarStyle", com.mbridge.msdk.config.dynamic.utils.c.f52824y0);
        this.f52732c.put("orientation", com.mbridge.msdk.config.dynamic.utils.c.f52827z0);
        this.f52732c.put("weightSum", com.mbridge.msdk.config.dynamic.utils.c.A0);
        this.f52732c.put("baselineAligned", com.mbridge.msdk.config.dynamic.utils.c.B0);
        this.f52732c.put("measureWithLargestChild", com.mbridge.msdk.config.dynamic.utils.c.C0);
        this.f52732c.put("ignoreGravity", com.mbridge.msdk.config.dynamic.utils.c.D0);
        this.f52732c.put("foreground", com.mbridge.msdk.config.dynamic.utils.c.E0);
        this.f52732c.put("foregroundGravity", com.mbridge.msdk.config.dynamic.utils.c.F0);
        this.f52732c.put("measureAllChildren", com.mbridge.msdk.config.dynamic.utils.c.G0);
        this.f52732c.put("style", com.mbridge.msdk.config.dynamic.utils.c.f52823y);
        this.f52732c.put("progress", com.mbridge.msdk.config.dynamic.utils.c.f52786m2);
        this.f52732c.put("max", com.mbridge.msdk.config.dynamic.utils.c.f52790n2);
        this.f52732c.put("progressDrawable", com.mbridge.msdk.config.dynamic.utils.c.f52794o2);
    }

    public View a(String r4, ViewGroup r5, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r6) {
        if (this.f52731b != null) goto L9;
    L8:
        return null;
    L9:
        return new b(this.f52731b, r6).a(r4, r5);
    L6:
        e = move-exception;
        q0.b("ComponentResource", e.getMessage());
        goto L8
    }

    public int b(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return 0;
    L6:
        if (r3.startsWith("@color/") == false) goto L9;
        String r4 = r3.substring(7);
        return this.f52731b.getResources().getColor(a("color", r4));
    L9:
        return 0;
    }
}
