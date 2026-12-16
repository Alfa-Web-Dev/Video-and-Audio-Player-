package com.airbnb.lottie.model.content;

import androidx.core.graphics.BlendModeCompat;

/* JADX INFO: loaded from: classes2.dex */
public final enum LBlendMode extends Enum<LBlendMode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LBlendMode f22890a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LBlendMode f22891b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LBlendMode f22892c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LBlendMode f22893d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LBlendMode f22894e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final LBlendMode f22895f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LBlendMode f22896g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final LBlendMode f22897h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final LBlendMode f22898i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final LBlendMode f22899j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final LBlendMode f22900k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final LBlendMode f22901l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final LBlendMode f22902m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final LBlendMode f22903n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final LBlendMode f22904o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final LBlendMode f22905p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final LBlendMode f22906q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final LBlendMode f22907r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final /* synthetic */ LBlendMode[] f22908s = null;

    static {
        f22890a = new LBlendMode("NORMAL", 0);
        f22891b = new LBlendMode("MULTIPLY", 1);
        f22892c = new LBlendMode("SCREEN", 2);
        f22893d = new LBlendMode("OVERLAY", 3);
        f22894e = new LBlendMode("DARKEN", 4);
        f22895f = new LBlendMode("LIGHTEN", 5);
        f22896g = new LBlendMode("COLOR_DODGE", 6);
        f22897h = new LBlendMode("COLOR_BURN", 7);
        f22898i = new LBlendMode("HARD_LIGHT", 8);
        f22899j = new LBlendMode("SOFT_LIGHT", 9);
        f22900k = new LBlendMode("DIFFERENCE", 10);
        f22901l = new LBlendMode("EXCLUSION", 11);
        f22902m = new LBlendMode("HUE", 12);
        f22903n = new LBlendMode("SATURATION", 13);
        f22904o = new LBlendMode("COLOR", 14);
        f22905p = new LBlendMode("LUMINOSITY", 15);
        f22906q = new LBlendMode("ADD", 16);
        f22907r = new LBlendMode("HARD_MIX", 17);
        f22908s = d();
    }

    private LBlendMode(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ LBlendMode[] d() {
        return new LBlendMode[]{f22890a, f22891b, f22892c, f22893d, f22894e, f22895f, f22896g, f22897h, f22898i, f22899j, f22900k, f22901l, f22902m, f22903n, f22904o, f22905p, f22906q, f22907r};
    }

    public static LBlendMode valueOf(String r3) {
        return (LBlendMode) Enum.valueOf(LBlendMode.class, r3);
    }

    public static LBlendMode[] values() {
        return (LBlendMode[]) f22908s.clone();
    }

    public BlendModeCompat h() {
        int r3 = ordinal();
        if (r3 == 1) goto L27;
        if (r3 == 2) goto L25;
        if (r3 == 3) goto L23;
        if (r3 == 4) goto L21;
        if (r3 == 5) goto L19;
        if (r3 == 16) goto L17;
        return null;
    L17:
        return BlendModeCompat.PLUS;
    L19:
        return BlendModeCompat.LIGHTEN;
    L21:
        return BlendModeCompat.DARKEN;
    L23:
        return BlendModeCompat.OVERLAY;
    L25:
        return BlendModeCompat.SCREEN;
    L27:
        return BlendModeCompat.MODULATE;
    }
}
