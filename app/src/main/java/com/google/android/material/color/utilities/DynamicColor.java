package com.google.android.material.color.utilities;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class DynamicColor {
    public final Function<DynamicScheme, DynamicColor> background;
    public final ContrastCurve contrastCurve;
    private final HashMap<DynamicScheme, Hct> hctCache;
    public final boolean isBackground;
    public final String name;
    public final Function<DynamicScheme, Double> opacity;
    public final Function<DynamicScheme, TonalPalette> palette;
    public final Function<DynamicScheme, DynamicColor> secondBackground;
    public final Function<DynamicScheme, Double> tone;
    public final Function<DynamicScheme, ToneDeltaPair> toneDeltaPair;

    public DynamicColor(@NonNull String r3, @NonNull Function<DynamicScheme, TonalPalette> r4, @NonNull Function<DynamicScheme, Double> r5, boolean r6, @Nullable Function<DynamicScheme, DynamicColor> r7, @Nullable Function<DynamicScheme, DynamicColor> r8, @Nullable ContrastCurve r9, @Nullable Function<DynamicScheme, ToneDeltaPair> r10) {
        this.hctCache = new HashMap();
        this.name = r3;
        this.palette = r4;
        this.tone = r5;
        this.isBackground = r6;
        this.background = r7;
        this.secondBackground = r8;
        this.contrastCurve = r9;
        this.toneDeltaPair = r10;
        this.opacity = null;
    }

    public static /* synthetic */ Double a(Hct r3, DynamicScheme r4) {
        return Double.valueOf(r3.getTone());
    }

    public static /* synthetic */ TonalPalette b(TonalPalette r3, DynamicScheme r4) {
        return r3;
    }

    public static double enableLightForeground(double r3) {
        if (tonePrefersLightForeground(r3) == true) goto L5;
        return r3;
    L5:
        if (toneAllowsLightForeground(r3) == true) goto L9;
        return 49.0d;
    L9:
        return r3;
    }

    public static double foregroundTone(double r10, double r12) {
        double r3 = Contrast.lighterUnsafe(r10, r12);
        double r4 = Contrast.darkerUnsafe(r10, r12);
        double r5 = Contrast.ratioOfTones(r3, r10);
        double r6 = Contrast.ratioOfTones(r4, r10);
        if (tonePrefersLightForeground(r10) == false) goto L19;
        if (Math.abs(r5 - r6) < 0.1d) goto L7;
    L11:
        boolean r11 = false;
    L13:
        if (r5 < r12) goto L15;
    L23:
        return r3;
    L15:
        if (r5 >= r6) goto L23;
        if (r11 == true) goto L23;
    L24:
        return r4;
    L7:
        if (r5 >= r12) goto L11;
        if (r6 >= r12) goto L11;
        r11 = true;
        goto L13
    L19:
        if (r6 >= r12) goto L24;
        if (r6 < r5) goto L23;
        goto L23
    }

    @NonNull
    public static DynamicColor fromArgb(@NonNull String r3, int r4) {
        final Hct r5 = Hct.fromInt(r4);
        final TonalPalette r6 = TonalPalette.fromInt(r4);
        return fromPalette(r3, new a(r6), new b(r5));
    }

    @NonNull
    public static DynamicColor fromPalette(@NonNull String r9, @NonNull Function<DynamicScheme, TonalPalette> r10, @NonNull Function<DynamicScheme, Double> r11) {
        return new DynamicColor(r9, r10, r11, false, null, null, null, null);
    }

    public static boolean toneAllowsLightForeground(double r3) {
        if (Math.round(r3) > 49) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean tonePrefersLightForeground(double r3) {
        if (Math.round(r3) >= 60) goto L6;
        return true;
    L6:
        return false;
    }

    public int getArgb(@NonNull DynamicScheme r6) {
        int r3 = getHct(r6).toInt();
        Function<DynamicScheme, Double> r4 = this.opacity;
        if (r4 != null) goto L5;
        return r3;
    L5:
        int r7 = MathUtils.clampInt(0, 255, (int) Math.round(r4.apply(r6).doubleValue() * 255.0d));
        int r8 = r7 << 24;
        return r8 | (r3 & ViewCompat.MEASURED_SIZE_MASK);
    }

    @NonNull
    public Hct getHct(@NonNull DynamicScheme r4) {
        Hct r3 = this.hctCache.get(r4);
        if (r3 == null) goto L5;
        return r3;
    L5:
        double r5 = getTone(r4);
        Hct r6 = this.palette.apply(r4).getHct(r5);
        if (this.hctCache.size() <= 4) goto L8;
        this.hctCache.clear();
    L8:
        this.hctCache.put(r4, r6);
        return r6;
    }

    public double getTone(@NonNull DynamicScheme r33) {
        boolean r3 = false;
        if (r33.contrastLevel >= 0.0d) goto L5;
        boolean r4 = true;
    L6:
        Function<DynamicScheme, ToneDeltaPair> r7 = this.toneDeltaPair;
        if (r7 == null) goto L72;
        ToneDeltaPair r8 = r7.apply(r33);
        DynamicColor r16 = r8.getRoleA();
        DynamicColor r17 = r8.getRoleB();
        double r18 = r8.getDelta();
        TonePolarity r5 = r8.getPolarity();
        boolean r6 = r8.getStayTogether();
        double r9 = this.background.apply(r33).getTone(r33);
        if (r5 != TonePolarity.NEARER) goto L11;
    L18:
        r3 = true;
    L19:
        if (r3 == false) goto L21;
        DynamicColor r10 = r16;
    L22:
        if (r3 == false) goto L24;
        DynamicColor r11 = r17;
    L25:
        boolean r12 = this.name.equals(r10.name);
        if (r33.isDark == false) goto L28;
        double r13 = 1.0d;
    L29:
        double r14 = r10.contrastCurve.getContrast(r33.contrastLevel);
        double r15 = r11.contrastCurve.getContrast(r33.contrastLevel);
        double r19 = r10.tone.apply(r33).doubleValue();
        if (Contrast.ratioOfTones(r9, r19) >= r14) goto L33;
        r19 = foregroundTone(r9, r14);
    L33:
        boolean r26 = r4;
        double r20 = r11.tone.apply(r33).doubleValue();
        if (Contrast.ratioOfTones(r9, r20) >= r15) goto L37;
        r20 = foregroundTone(r9, r15);
    L37:
        if (r26 == false) goto L40;
        r19 = foregroundTone(r9, r14);
        r20 = foregroundTone(r9, r15);
    L40:
        if (((r20 - r19) * r13) >= r18) goto L46;
        double r21 = r18 * r13;
        double r22 = MathUtils.clampDouble(0.0d, 100.0d, r19 + r21);
        if (((r22 - r19) * r13) >= r18) goto L44;
        r19 = MathUtils.clampDouble(0.0d, 100.0d, r22 - r21);
    L44:
        r20 = r22;
    L46:
        if (50.0d > r19) goto L56;
        if (r19 >= 60.0d) goto L56;
        if (r13 <= 0.0d) goto L53;
        double r110 = Math.max(r20, (r18 * r13) + 60.0d);
    L52:
        r19 = 60.0d;
    L69:
        if (r12 == false) goto L71;
        return r19;
    L71:
        return r110;
    L53:
        double r23 = Math.min(r20, (r18 * r13) + 49.0d);
    L54:
        r110 = r23;
        r19 = 49.0d;
    L56:
        if (50.0d <= r20) goto L58;
    L68:
        r110 = r20;
        goto L69
    L58:
        if (r20 >= 60.0d) goto L68;
        if (r6 == false) goto L65;
        if (r13 <= 0.0d) goto L63;
        r110 = Math.max(r20, (r18 * r13) + 60.0d);
        goto L52
    L63:
        r23 = Math.min(r20, (r18 * r13) + 49.0d);
        goto L54
    L65:
        if (r13 <= 0.0d) goto L67;
        r110 = 60.0d;
        goto L69
    L67:
        r110 = 49.0d;
        goto L69
    L28:
        r13 = -1.0d;
        goto L29
    L24:
        r11 = r16;
        goto L25
    L21:
        r10 = r17;
        goto L22
    L11:
        if (r5 != TonePolarity.LIGHTER) goto L15;
        if (r33.isDark == false) goto L18;
    L15:
        if (r5 != TonePolarity.DARKER) goto L19;
        if (r33.isDark == false) goto L19;
    L72:
        boolean r27 = r4;
        double r24 = this.tone.apply(r33).doubleValue();
        Function<DynamicScheme, DynamicColor> r25 = this.background;
        if (r25 != null) goto L75;
        return r24;
    L75:
        double r28 = r25.apply(r33).getTone(r33);
        double r111 = this.contrastCurve.getContrast(r33.contrastLevel);
        if (Contrast.ratioOfTones(r28, r24) >= r111) goto L79;
        r24 = foregroundTone(r28, r111);
    L79:
        if (r27 == false) goto L82;
        r24 = foregroundTone(r28, r111);
    L82:
        if (this.isBackground == true) goto L84;
    L91:
        double r112 = r24;
    L93:
        if (this.secondBackground == null) goto L121;
        double r29 = this.background.apply(r33).getTone(r33);
        double r30 = this.secondBackground.apply(r33).getTone(r33);
        double r31 = Math.max(r29, r30);
        double r113 = Math.min(r29, r30);
        if (Contrast.ratioOfTones(r31, r112) >= r111) goto L97;
    L99:
        double r32 = Contrast.lighter(r31, r111);
        double r34 = Contrast.darker(r113, r111);
        ArrayList r114 = new ArrayList();
        if (r32 == (-1.0d)) goto L103;
        r114.add(Double.valueOf(r32));
    L103:
        if (r34 == (-1.0d)) goto L106;
        r114.add(Double.valueOf(r34));
    L106:
        if (tonePrefersLightForeground(r29) == false) goto L108;
    L117:
        if (r32 != (-1.0d)) goto L120;
        return 100.0d;
    L120:
        return r32;
    L108:
        if (tonePrefersLightForeground(r30) == true) goto L117;
        if (r114.size() == 1) goto L113;
        if (r34 != (-1.0d)) goto L116;
        return 0.0d;
    L116:
        return r34;
    L113:
        return ((Double) r114.get(0)).doubleValue();
    L97:
        if (Contrast.ratioOfTones(r113, r112) < r111) goto L99;
    L121:
        return r112;
    L84:
        if (50.0d > r24) goto L91;
        if (r24 >= 60.0d) goto L91;
        r112 = 49.0d;
        if (Contrast.ratioOfTones(49.0d, r28) >= r111) goto L93;
        r112 = 60.0d;
        goto L93
    L5:
        r4 = false;
        goto L6
    }

    @NonNull
    public static DynamicColor fromPalette(@NonNull String r9, @NonNull Function<DynamicScheme, TonalPalette> r10, @NonNull Function<DynamicScheme, Double> r11, boolean r12) {
        return new DynamicColor(r9, r10, r11, r12, null, null, null, null);
    }

    public DynamicColor(@NonNull String r3, @NonNull Function<DynamicScheme, TonalPalette> r4, @NonNull Function<DynamicScheme, Double> r5, boolean r6, @Nullable Function<DynamicScheme, DynamicColor> r7, @Nullable Function<DynamicScheme, DynamicColor> r8, @Nullable ContrastCurve r9, @Nullable Function<DynamicScheme, ToneDeltaPair> r10, @Nullable Function<DynamicScheme, Double> r11) {
        this.hctCache = new HashMap();
        this.name = r3;
        this.palette = r4;
        this.tone = r5;
        this.isBackground = r6;
        this.background = r7;
        this.secondBackground = r8;
        this.contrastCurve = r9;
        this.toneDeltaPair = r10;
        this.opacity = r11;
    }
}
