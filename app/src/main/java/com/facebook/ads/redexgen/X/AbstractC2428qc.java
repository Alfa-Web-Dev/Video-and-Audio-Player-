package com.facebook.ads.redexgen.X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.Layout;
import android.transition.AutoTransition;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.ViewCompat;
import androidx.media3.muxer.WebmConstants;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2428qc {
    public static byte[] A00;
    public static String[] A01;
    public static final int A02 = 0;
    public static final int A03 = 0;
    public static final ConcurrentHashMap<Integer, Integer> A04 = null;
    public static final AtomicInteger A05 = null;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static int A03(TextView r4) {
        if (r4 != null) goto L5;
    L6:
        return 0;
    L5:
        if (r4.getLayout() == null) goto L6;
        Layout r3 = r4.getLayout();
        int r5 = r3.getLineCount();
        if (r5 <= 0) goto L11;
        double r6 = r3.getEllipsisCount(r5 - 1);
        return (int) Math.ceil(r6 / (((double) r4.getText().length()) - r6));
    L11:
        return 0;
    }

    public static String A0D(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 87);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0E() {
        A00 = new byte[]{-26, -15, -11, -19, -26, 20, 36, 33, 41, 37, 23, 36, 17, 38, 43, 34, 23, 55, 53, 64, 64, 57, 70, 40, 77, 68, 57, 40, 40, 57, 36, 57, 62, 53, 42, 27, 36, 33, 27, 35, 23, 43, 39, 45, 42, 27, 29, -23, -20, -17, -9, -24, -11, -24, -25, -30, -26, -17, -20, -26, -18, -30, -25, -24, -17, -28, -4, -30, -16, -10, -18, -13, -7, -22, -9, -8, -7, -18, -7, -18, -26, -15, -64, -54, -74, -70, -72, -70, -74, -67, -64, -61, -53, -68, -55, -74, -70, -61, -64, -70, -62, -54, -74, -58, -59, -74, -70, -53, -72, -45, -35, -55, -51, -36, -49, -53, -34, -45, -32, -49, -55, -53, -35, -55, -51, -34, -53, -55, -32, -100, 46, 33, 51, 29, 46, 32, 33, 32, 27, 50, 37, 32, 33, 43, 35, 32, 19, 32, 37, 32, -34, 30, 22, 21, 26, 38, 30, 33, 15, 28, 33, -37, 33, 19, 32, 23, 20, -37, 27, 19, 18, 23, 35, 27, 60, 53, 48, 56, 60, 44, 16, 43, 45, 43, 29, 42, 27, 36, 33, 27, 35};
    }

    static {
        A01 = new String[]{"T9yeGAB86XK0vsZmNpfh4sIozppRZOgX", "Zi2TG3AXo50avc5D0Zq9wx", "JqBKj5K49VPZ3Gy9qBscEl", "4Ni4MdhmG8L", "r65r3", "RNCTQQIFlAbprT7c08Eivsd0jPtRWtbK", "BqjiC5lxzxq0feSMCCnGMnwMzT1DFPOJ", "3asmvLId1fZdr9gBLrqbDNcfpMudytXC"};
        A0E();
        A03 = AbstractC1843gx.A02(-1, 0);
        A02 = AbstractC1843gx.A02(ViewCompat.MEASURED_STATE_MASK, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);
        A05 = new AtomicInteger(1);
        A04 = new ConcurrentHashMap();
    }

    public static int A00() {
    L2:
        int r3 = A05.get();
        int newValue = r3 + 1;
        if (newValue <= 16777215) goto L6;
        newValue = 1;
    L6:
        if (A05.compareAndSet(r3, newValue) == false) goto L2;
        return r3;
    }

    public static int A01(int r3) {
        return (int) TypedValue.applyDimension(2, r3, AbstractC2388px.A04);
    }

    public static int A02(int r3) {
        if (A0f(r3) == false) goto L7;
        return AbstractC1843gx.A05(r3, -1, 0.4f);
    L7:
        return AbstractC1843gx.A05(r3, ViewCompat.MEASURED_STATE_MASK, 0.2f);
    }

    public static int A04(TextView r3, int r4) {
        int lineHeightTitle = A03(r3);
        int lines = 0;
        int extraLinesRequired = r3.getLineHeight();
    L3:
        if (r4 <= extraLinesRequired) goto L6;
        if (lines >= lineHeightTitle) goto L6;
        lines = lines + 1;
        r4 = r4 - extraLinesRequired;
    L6:
        return lines;
    }

    public static Drawable A05(int r3, int r4) {
        return A08(r3, A02(r3), r4);
    }

    public static Drawable A06(int r3, int r4) {
        GradientDrawable r5 = new GradientDrawable();
        r5.setColor(r3);
        r5.setCornerRadius(r4);
        return r5;
    }

    public static Drawable A07(int r3, int r4) {
        float[] r5 = new float[8];
        Arrays.fill(r5, r4);
        ShapeDrawable r6 = new ShapeDrawable(new RoundRectShape(r5, null, null));
        r6.getPaint().setColor(r3);
        return r6;
    }

    public static Drawable A08(int r3, int r4, int r5) {
        return A09(r3, r4, r3, r5);
    }

    public static Drawable A09(int r3, int r4, int r5, int r6) {
        return new RippleDrawable(ColorStateList.valueOf(r4), A06(r3, r6), A07(r5, r6));
    }

    public static Drawable A0A(int r3, float[] r4) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(r3);
        gradientDrawable.setCornerRadii(r4);
        return gradientDrawable;
    }

    public static View A0B(Context r3, int[] r4) {
        View r5 = new View(r3);
        r5.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, r4));
        return r5;
    }

    public static TextView A0C(ViewGroup r3) {
        int r4 = 0;
    L3:
        int i3 = r3.getChildCount();
        if (r4 >= i3) goto L13;
        View v2 = r3.getChildAt(r4);
        if ((v2 instanceof TextView) == true) goto L8;
        if ((v2 instanceof ViewGroup) == false) goto L12;
        A0C((ViewGroup) v2);
    L12:
        r4 = r4 + 1;
        goto L3
    L8:
        return (TextView) v2;
    L13:
        return null;
    }

    public static void A0F(float r3, LinearLayout r4) {
        r4.setOutlineProvider(new C2426qa(r3));
        r4.setClipToOutline(true);
    }

    public static void A0G(int r13, View r14) {
        ScaleAnimation r3 = new ScaleAnimation(1.0f, 0.8f, 1.0f, 0.8f, 1, 0.5f, 1, 0.5f);
        r3.setDuration(r13 / 3);
        r3.setInterpolator(new AccelerateInterpolator());
        ScaleAnimation r4 = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
        r4.setDuration((r13 / 3) * 2);
        r4.setInterpolator(new BounceInterpolator());
        r3.setAnimationListener(new C0921Fx(r14, r4));
        r14.startAnimation(r3);
    }

    public static void A0H(int r3, View r4) {
        Integer viewId = A04.get(Integer.valueOf(r3));
        if (viewId == null) goto L6;
        r4.setId(viewId.intValue());
        return;
    L6:
        A0L(r4);
    }

    public static void A0I(View r3) {
        A0P(r3, 8);
    }

    public static void A0J(View r3) {
        ViewParent r4 = r3.getParent();
        if (r4 != null) goto L5;
        return;
    L5:
        if ((r4 instanceof ViewGroup) == false) goto L9;
        A0X((ViewGroup) r4);
        return;
    }

    public static void A0K(View r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        ViewGroup parent = (ViewGroup) r3.getParent();
        if (parent == null) goto L8;
        parent.removeView(r3);
        return;
    }

    public static void A0L(View r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.setId(View.generateViewId());
    }

    public static void A0M(View r3) {
        A0P(r3, 0);
    }

    public static void A0N(View r4, float r5, float r6, int r7) {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(r4, A0D(0, 5, 46), new float[]{r5, r6});
        r3.setDuration(r7);
        r3.start();
    }

    public static void A0O(View r3, int r4) {
        r3.setBackground(new ColorDrawable(r4));
    }

    public static void A0P(View r3, int r4) {
        if (r3 == null) goto L5;
        r3.setVisibility(r4);
        return;
    }

    public static void A0Q(View r3, int r4, int r5) {
        A0W(r3, A06(r4, r5));
    }

    public static void A0R(View r3, int r4, int r5) {
        A0W(r3, A08(r4, A02(r4), r5));
    }

    public static void A0S(View r3, int r4, int r5, int r6) {
        GradientDrawable r7 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{A03, A02});
        r7.setCornerRadius(r4);
        r7.setStroke(r5, r6);
        A0W(r3, r7);
    }

    public static void A0T(View r3, int r4, int r5, int r6) {
        A0W(r3, A09(r4, A02(r4), r5, r6));
    }

    public static void A0U(View r3, int r4, float[] r5) {
        A0W(r3, A0A(r4, r5));
    }

    public static void A0V(View r3, Context r4) {
        GradientDrawable r5 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{A03, A02});
        r5.setCornerRadius(0.0f);
        A0W(r3, r5);
    }

    public static void A0W(View r3, Drawable r4) {
        r3.setBackground(r4);
    }

    public static void A0X(ViewGroup r3) {
        A0Y(r3, 200);
    }

    public static void A0Y(ViewGroup r3, int r4) {
        A0Z(r3, new AutoTransition(), r4);
    }

    public static void A0Z(ViewGroup r3, Transition r4, int r5) {
        r4.setDuration(r5);
        r4.setInterpolator(new AccelerateDecelerateInterpolator());
        TransitionManager.beginDelayedTransition(r3, r4);
    }

    public static void A0a(Button r3) {
        Typeface typeface = Typeface.create(A0D(IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 13, 90), 0);
        r3.setTypeface(typeface);
    }

    public static void A0b(TextView r4, boolean r5, int r6) {
        if (r5 == false) goto L7;
        Typeface typeface = Typeface.create(A0D(157, 17, 87), 0);
    L5:
        r4.setTypeface(typeface);
        r4.setTextSize(2, r6);
        return;
    L7:
        Typeface typeface2 = Typeface.SANS_SERIF;
        typeface = Typeface.create(typeface2, 0);
        goto L5
    }

    public static void A0c(Toast r3, String r4, int r5, int r6, int r7) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.setGravity(r5, r6, r7);
        TextView r8 = A0C((ViewGroup) r3.getView());
        if (r8 == null) goto L8;
        r8.setText(r4);
        r8.setGravity(17);
        return;
    }

    public static void A0d(Map<String, String> r6, AbstractC1043Ks r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        String r4 = r7.A1c();
        switch(r4.hashCode()) {
            case -1364000502: goto L14;
            case 604727084: goto L12;
            default: goto L6;
        };
    L6:
        byte r5 = -1;
    L7:
        String[] r3 = A01;
        String r8 = r3[0];
        String r9 = r3[5];
        if (r8.charAt(21) != r9.charAt(21)) goto L10;
        String[] r10 = A01;
        r10[0] = "n4EWq8cbMgSrFIIPy3PtZs3ykG3gLNVv";
        r10[5] = "w61oSRwyzhyXZmY3tLRPvspfZwiCeo8H";
        String browserType = A0D(17, 10, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
        switch(r5) {
            case 0: goto L34;
            case 1: goto L33;
            default: goto L23;
        };
    L23:
        String r11 = r7.A1T();
        r6.put(A0D(WebmConstants.MkvEbmlElement.TRACK_ENTRY, 8, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE), r11);
        String r12 = String.valueOf(r7.A2O());
        r6.put(A0D(109, 21, 19), r12);
        String r13 = String.valueOf(r7.A2F());
        r6.put(A0D(82, 27, 0), r13);
        String r14 = String.valueOf(r7.A1N());
        r6.put(A0D(47, 23, 44), r14);
        String r15 = r7.A1V();
        if (r15 == null) goto L26;
        r6.put(A0D(5, 12, 91), r15);
    L26:
        String r16 = r7.A1W();
        if (r16 == null) goto L35;
        String[] r17 = A01;
        String cctType = r17[6];
        String r18 = r17[7];
        if (cctType.charAt(11) == r18.charAt(11)) goto L32;
        A01[4] = "QpMMj";
        r6.put(A0D(27, 8, 110), r16);
        return;
    L32:
        String[] r19 = A01;
        r19[0] = "RlCCOSKS3krO76Z8d8aans18JsIjD59L";
        r19[5] = "r3TWBb0uAOb49M7fooTivsHeogrthYcU";
        r6.put(A0D(27, 5, 48), r16);
        return;
    L35:
        return;
    L33:
        String cctType2 = AdPlacementType.REWARDED_VIDEO.name();
        r6.put(browserType, cctType2);
        goto L23
    L34:
        String cctType3 = AdPlacementType.INTERSTITIAL.name();
        r6.put(browserType, cctType3);
        goto L23
    L10:
        throw new RuntimeException();
    L14:
        String[] r20 = A01;
        String r21 = r20[0];
        String r22 = r20[5];
        if (r21.charAt(21) != r22.charAt(21)) goto L17;
        String[] r23 = A01;
        r23[6] = "JxEEAbJjmawEYAfdK1CmIj4J61XxEMX4";
        r23[7] = "0SJncT1BAyTLSP36ejuruM7XkYTmpqCV";
        if (r4.equals(A0D(130, 14, 101)) == false) goto L6;
        r5 = 1;
        goto L7
    L17:
        throw new RuntimeException();
    L12:
        if (r4.equals(A0D(70, 12, 46)) == false) goto L6;
        r5 = 0;
        goto L7
    }

    public static void A0e(View... r3) {
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        A0K(r3[r5]);
        r5 = r5 + 1;
        goto L3
    }

    public static boolean A0f(int r4) {
        if (AbstractC1843gx.A00(r4) >= 0.5d) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A0g(EnumC1700ec r4, Map<String, String> extraData) {
        boolean nonIabDestination = !A0D(182, 9, 97).equals(extraData.get(A0D(35, 12, 97)));
        if (r4 == EnumC1700ec.A07) goto L9;
        boolean nonCtaClick = true;
    L5:
        if (nonIabDestination == false) goto L8;
        if (nonCtaClick == false) goto L8;
        return true;
    L8:
        return false;
    L9:
        nonCtaClick = false;
        goto L5
    }

    public static boolean A0h(EnumC1700ec r4, Map<String, String> extraData) {
        String r3 = extraData.get(A0D(35, 12, 97));
        boolean r5 = A0D(182, 9, 97).equals(r3);
        if (r4 == EnumC1700ec.A07) goto L9;
        boolean ctaClick = true;
    L5:
        if (r5 == false) goto L8;
        if (ctaClick == false) goto L8;
        return true;
    L8:
        return false;
    L9:
        ctaClick = false;
        goto L5
    }

    public static boolean A0i(C0952Hc r3, EnumC1700ec r4) {
        if (r4 == EnumC1700ec.A07) goto L5;
    L8:
        return false;
    L5:
        if (C2205mv.A2z(r3) == false) goto L8;
        return true;
    }

    public static boolean A0j(C0952Hc r7, EnumC1700ec r8, Map<String, String> extraData) {
        String r3 = extraData.get(A0D(109, 21, 19));
        if (r3 == null) goto L15;
        String creativeAsCtaExtras = Boolean.TRUE.toString();
        if (r3.equals(creativeAsCtaExtras) == false) goto L15;
        boolean r4 = true;
    L7:
        if (r4 == false) goto L16;
        boolean hasCreativeAsCtaFlag = A0i(r7, r8);
        String[] r5 = A01;
        String r6 = r5[6];
        String r9 = r5[7];
        if (r6.charAt(11) == r9.charAt(11)) goto L26;
        String[] r10 = A01;
        r10[1] = "u8VsnBmPWVphPllKxtlQdK";
        r10[2] = "HE77zV2Ng27gpeh0j3drVs";
        if (hasCreativeAsCtaFlag == false) goto L13;
    L14:
        return true;
    L13:
        if (A0g(r8, extraData) == false) goto L16;
    L26:
        throw new RuntimeException();
    L16:
        String creativeAsCtaExtras2 = A0D(82, 27, 0);
        String r11 = extraData.get(creativeAsCtaExtras2);
        if (r11 == null) goto L27;
        String creativeAsCtaExtras3 = Boolean.TRUE.toString();
        if (r11.equals(creativeAsCtaExtras3) == false) goto L27;
        boolean r12 = true;
    L21:
        if (r4 == false) goto L31;
        if (r12 == false) goto L31;
        boolean hasCreativeAsCtaFlag2 = A0h(r8, extraData);
        String[] r13 = A01;
        String r14 = r13[1];
        String creativeAsCtaExtras4 = r13[2];
        if (r14.length() != creativeAsCtaExtras4.length()) goto L26;
        A01[4] = "KnygK";
        if (hasCreativeAsCtaFlag2 == false) goto L31;
        return true;
    L31:
        return false;
    L27:
        r12 = false;
    L15:
        r4 = false;
        goto L7
    }
}
