package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.Option;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DownsampleStrategy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DownsampleStrategy f25145a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DownsampleStrategy f25146b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DownsampleStrategy f25147c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final DownsampleStrategy f25148d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DownsampleStrategy f25149e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final DownsampleStrategy f25150f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DownsampleStrategy f25151g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Option f25152h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final boolean f25153i = false;

    private static class AtLeast extends DownsampleStrategy {
        AtLeast() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int r3, int r4, int r5, int r6) {
            return SampleSizeRounding.f25155b;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int r3, int r4, int r5, int r6) {
            int r7 = Math.min(r4 / r6, r3 / r5);
            if (r7 != 0) goto L6;
            return 1.0f;
        L6:
            return 1.0f / Integer.highestOneBit(r7);
        }
    }

    private static class AtMost extends DownsampleStrategy {
        AtMost() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int r3, int r4, int r5, int r6) {
            return SampleSizeRounding.f25154a;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int r3, int r4, int r5, int r6) {
            int r7 = (int) Math.ceil(Math.max(r4 / r6, r3 / r5));
            int r8 = 1;
            int r9 = Math.max(1, Integer.highestOneBit(r7));
            if (r9 < r7) goto L7;
            r8 = 0;
        L7:
            return 1.0f / (r9 << r8);
        }
    }

    private static class CenterInside extends DownsampleStrategy {
        CenterInside() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int r3, int r4, int r5, int r6) {
            if (b(r3, r4, r5, r6) != 1.0f) goto L7;
            return SampleSizeRounding.f25155b;
        L7:
            return DownsampleStrategy.f25147c.a(r3, r4, r5, r6);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int r3, int r4, int r5, int r6) {
            return Math.min(1.0f, DownsampleStrategy.f25147c.b(r3, r4, r5, r6));
        }
    }

    private static class CenterOutside extends DownsampleStrategy {
        CenterOutside() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int r3, int r4, int r5, int r6) {
            return SampleSizeRounding.f25155b;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int r3, int r4, int r5, int r6) {
            return Math.max(r5 / r3, r6 / r4);
        }
    }

    private static class FitCenter extends DownsampleStrategy {
        FitCenter() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int r3, int r4, int r5, int r6) {
            if (DownsampleStrategy.f25153i == false) goto L7;
            return SampleSizeRounding.f25155b;
        L7:
            return SampleSizeRounding.f25154a;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int r3, int r4, int r5, int r6) {
            if (DownsampleStrategy.f25153i == true) goto L5;
            int r7 = Math.max(r4 / r6, r3 / r5);
            if (r7 != 0) goto L10;
            return 1.0f;
        L10:
            return 1.0f / Integer.highestOneBit(r7);
        L5:
            return Math.min(r5 / r3, r6 / r4);
        }
    }

    private static class None extends DownsampleStrategy {
        None() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int r3, int r4, int r5, int r6) {
            return SampleSizeRounding.f25155b;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int r3, int r4, int r5, int r6) {
            return 1.0f;
        }
    }

    public static final enum SampleSizeRounding extends Enum<SampleSizeRounding> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SampleSizeRounding f25154a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final SampleSizeRounding f25155b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ SampleSizeRounding[] f25156c = null;

        static {
            f25154a = new SampleSizeRounding("MEMORY", 0);
            f25155b = new SampleSizeRounding("QUALITY", 1);
            f25156c = d();
        }

        private SampleSizeRounding(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ SampleSizeRounding[] d() {
            return new SampleSizeRounding[]{f25154a, f25155b};
        }

        public static SampleSizeRounding valueOf(String r3) {
            return (SampleSizeRounding) Enum.valueOf(SampleSizeRounding.class, r3);
        }

        public static SampleSizeRounding[] values() {
            return (SampleSizeRounding[]) f25156c.clone();
        }
    }

    static {
        f25145a = new AtLeast();
        f25146b = new AtMost();
        f25147c = new FitCenter();
        f25148d = new CenterInside();
        CenterOutside r3 = new CenterOutside();
        f25149e = r3;
        f25150f = new None();
        f25151g = r3;
        f25152h = Option.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", r3);
        f25153i = true;
    }

    public DownsampleStrategy() {
    }

    public abstract SampleSizeRounding a(int r3, int r4, int r5, int r6);

    public abstract float b(int r3, int r4, int r5, int r6);
}
