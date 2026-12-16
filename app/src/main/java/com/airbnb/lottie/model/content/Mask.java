package com.airbnb.lottie.model.content;

import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;

/* JADX INFO: loaded from: classes2.dex */
public class Mask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaskMode f22909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AnimatableShapeValue f22910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AnimatableIntegerValue f22911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f22912d;

    public static final enum MaskMode extends Enum<MaskMode> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final MaskMode f22913a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final MaskMode f22914b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final MaskMode f22915c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final MaskMode f22916d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ MaskMode[] f22917e = null;

        static {
            f22913a = new MaskMode("MASK_MODE_ADD", 0);
            f22914b = new MaskMode("MASK_MODE_SUBTRACT", 1);
            f22915c = new MaskMode("MASK_MODE_INTERSECT", 2);
            f22916d = new MaskMode("MASK_MODE_NONE", 3);
            f22917e = d();
        }

        private MaskMode(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ MaskMode[] d() {
            return new MaskMode[]{f22913a, f22914b, f22915c, f22916d};
        }

        public static MaskMode valueOf(String r3) {
            return (MaskMode) Enum.valueOf(MaskMode.class, r3);
        }

        public static MaskMode[] values() {
            return (MaskMode[]) f22917e.clone();
        }
    }

    public Mask(MaskMode r3, AnimatableShapeValue r4, AnimatableIntegerValue r5, boolean r6) {
        this.f22909a = r3;
        this.f22910b = r4;
        this.f22911c = r5;
        this.f22912d = r6;
    }

    public MaskMode a() {
        return this.f22909a;
    }

    public AnimatableShapeValue b() {
        return this.f22910b;
    }

    public AnimatableIntegerValue c() {
        return this.f22911c;
    }

    public boolean d() {
        return this.f22912d;
    }
}
