package kotlin.reflect.jvm.internal.impl.load.kotlin;

import androidx.core.app.FrameMetricsAggregator;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes7.dex */
public final class TypeMappingMode {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Companion f88503k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final TypeMappingMode f88504l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final TypeMappingMode f88505m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final TypeMappingMode f88506n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final TypeMappingMode f88507o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final TypeMappingMode f88508p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final TypeMappingMode f88509q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final TypeMappingMode f88510r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final TypeMappingMode f88511s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final TypeMappingMode f88512t = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f88513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f88514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f88515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f88516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f88517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TypeMappingMode f88518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f88519g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TypeMappingMode f88520h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TypeMappingMode f88521i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f88522j;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f88523a = null;

        static {
            int[] r3 = new int[Variance.values().length];
            r3[Variance.f90371f.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r3[Variance.f90370e.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            f88523a = r3;
        }
    }

    static {
        f88503k = new Companion(null);
        boolean r3 = false;
        boolean r4 = false;
        boolean r5 = false;
        boolean r6 = false;
        boolean r7 = false;
        TypeMappingMode r8 = null;
        boolean r9 = false;
        TypeMappingMode r10 = null;
        TypeMappingMode r11 = null;
        boolean r12 = false;
        TypeMappingMode r13 = new TypeMappingMode(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
        f88504l = r13;
        boolean r14 = false;
        boolean r15 = false;
        boolean r16 = false;
        boolean r17 = false;
        TypeMappingMode r18 = null;
        boolean r19 = false;
        TypeMappingMode r110 = null;
        TypeMappingMode r111 = null;
        boolean r112 = true;
        TypeMappingMode r20 = new TypeMappingMode(r14, r15, r12, r16, r17, r18, r19, r110, r111, r112, FrameMetricsAggregator.EVERY_DURATION, null);
        f88505m = r20;
        boolean r113 = false;
        boolean r114 = true;
        boolean r115 = false;
        boolean r21 = false;
        boolean r22 = false;
        TypeMappingMode r23 = null;
        boolean r24 = false;
        TypeMappingMode r25 = null;
        TypeMappingMode r26 = null;
        boolean r27 = false;
        f88506n = new TypeMappingMode(r113, r114, r115, r21, r22, r23, r24, r25, r26, r27, 1021, null);
        boolean r28 = false;
        TypeMappingMode r116 = null;
        TypeMappingMode r117 = null;
        f88507o = new TypeMappingMode(r3, r4, r5, r6, r7, r13, r28, r116, r117, r12, 988, null);
        boolean r118 = false;
        boolean r119 = false;
        boolean r120 = false;
        boolean r121 = false;
        boolean r122 = false;
        TypeMappingMode r123 = null;
        TypeMappingMode r124 = null;
        boolean r125 = true;
        f88508p = new TypeMappingMode(r118, r119, r12, r120, r121, r20, r122, r123, r124, r125, 476, null);
        DefaultConstructorMarker r126 = null;
        boolean r29 = true;
        boolean r30 = false;
        TypeMappingMode r127 = null;
        TypeMappingMode r128 = null;
        f88509q = new TypeMappingMode(r3, r29, r5, r6, r7, r13, r30, r127, r128, r12, 988, r126);
        boolean r31 = false;
        boolean r32 = true;
        f88510r = new TypeMappingMode(r3, r31, r5, r32, r7, r13, r30, r127, r128, r12, 983, r126);
        f88511s = new TypeMappingMode(r3, r31, r5, r32, r7, r13, r30, r127, r128, r12, 919, r126);
        boolean r33 = true;
        boolean r34 = false;
        f88512t = new TypeMappingMode(r3, r31, r33, r34, r7, r13, r30, r127, r128, r12, 984, r126);
    }

    public TypeMappingMode(boolean r3, boolean r4, boolean r5, boolean r6, boolean r7, TypeMappingMode r8, boolean r9, TypeMappingMode r10, TypeMappingMode r11, boolean r12) {
        this.f88513a = r3;
        this.f88514b = r4;
        this.f88515c = r5;
        this.f88516d = r6;
        this.f88517e = r7;
        this.f88518f = r8;
        this.f88519g = r9;
        this.f88520h = r10;
        this.f88521i = r11;
        this.f88522j = r12;
    }

    public final boolean a() {
        return this.f88519g;
    }

    public final boolean b() {
        return this.f88522j;
    }

    public final boolean c() {
        return this.f88514b;
    }

    public final boolean d() {
        return this.f88513a;
    }

    public final boolean e() {
        return this.f88515c;
    }

    public final TypeMappingMode f(Variance r3, boolean r4) {
        Intrinsics.h(r3, "effectiveVariance");
        if (r4 == true) goto L5;
    L7:
        int r5 = WhenMappings.f88523a[r3.ordinal()];
        if (r5 != 1) goto L10;
        TypeMappingMode r6 = this.f88520h;
        if (r6 != null) goto L22;
    L21:
        return this;
    L22:
        return r6;
    L10:
        if (r5 == 2) goto L15;
        TypeMappingMode r7 = this.f88518f;
        if (r7 == null) goto L21;
        return r7;
    L15:
        TypeMappingMode r8 = this.f88521i;
        if (r8 == null) goto L21;
        return r8;
    L5:
        if (this.f88515c == false) goto L7;
        goto L7
    }

    public final TypeMappingMode g() {
        boolean r3 = true;
        boolean r10 = false;
        return new TypeMappingMode(this.f88513a, r3, this.f88515c, this.f88516d, this.f88517e, this.f88518f, this.f88519g, this.f88520h, this.f88521i, r10, 512, null);
    }

    public /* synthetic */ TypeMappingMode(boolean r3, boolean r4, boolean r5, boolean r6, boolean r7, TypeMappingMode r8, boolean r9, TypeMappingMode r10, TypeMappingMode r11, boolean r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 1) == 0) goto L6;
        r3 = true;
    L6:
        if ((r13 & 2) == 0) goto L9;
        r4 = true;
    L9:
        if ((r13 & 4) == 0) goto L12;
        r5 = false;
    L12:
        if ((r13 & 8) == 0) goto L15;
        r6 = false;
    L15:
        if ((r13 & 16) == 0) goto L18;
        r7 = false;
    L18:
        if ((r13 & 32) == 0) goto L21;
        r8 = null;
    L21:
        if ((r13 & 64) == 0) goto L24;
        r9 = true;
    L24:
        if ((r13 & 128) == 0) goto L27;
        r10 = r8;
    L27:
        if ((r13 & 256) == 0) goto L30;
        r11 = r8;
    L30:
        if ((r13 & 512) == 0) goto L33;
        boolean r15 = false;
    L32:
        TypeMappingMode r16 = r11;
        TypeMappingMode r17 = r10;
        boolean r18 = r9;
        TypeMappingMode r19 = r8;
        boolean r20 = r7;
        boolean r21 = r6;
        boolean r22 = r5;
        this(r3, r4, r22, r21, r20, r19, r18, r17, r16, r15);
        return;
    L33:
        r15 = r12;
        goto L32
    }
}
