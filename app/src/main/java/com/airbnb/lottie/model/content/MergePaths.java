package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieFeatureFlag;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.MergePathsContent;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class MergePaths implements ContentModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MergePathsMode f22919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f22920c;

    public static final enum MergePathsMode extends Enum<MergePathsMode> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final MergePathsMode f22921a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final MergePathsMode f22922b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final MergePathsMode f22923c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final MergePathsMode f22924d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final MergePathsMode f22925e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ MergePathsMode[] f22926f = null;

        static {
            f22921a = new MergePathsMode("MERGE", 0);
            f22922b = new MergePathsMode("ADD", 1);
            f22923c = new MergePathsMode("SUBTRACT", 2);
            f22924d = new MergePathsMode("INTERSECT", 3);
            f22925e = new MergePathsMode("EXCLUDE_INTERSECTIONS", 4);
            f22926f = d();
        }

        private MergePathsMode(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ MergePathsMode[] d() {
            return new MergePathsMode[]{f22921a, f22922b, f22923c, f22924d, f22925e};
        }

        public static MergePathsMode f(int r3) {
            if (r3 == 1) goto L23;
            if (r3 == 2) goto L21;
            if (r3 == 3) goto L19;
            if (r3 == 4) goto L17;
            if (r3 == 5) goto L15;
            return f22921a;
        L15:
            return f22925e;
        L17:
            return f22924d;
        L19:
            return f22923c;
        L21:
            return f22922b;
        L23:
            return f22921a;
        }

        public static MergePathsMode valueOf(String r3) {
            return (MergePathsMode) Enum.valueOf(MergePathsMode.class, r3);
        }

        public static MergePathsMode[] values() {
            return (MergePathsMode[]) f22926f.clone();
        }
    }

    public MergePaths(String r3, MergePathsMode r4, boolean r5) {
        this.f22918a = r3;
        this.f22919b = r4;
        this.f22920c = r5;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    public Content a(LottieDrawable r3, LottieComposition r4, BaseLayer r5) {
        if (r3.g0(LottieFeatureFlag.f22471b) == true) goto L7;
        Logger.c("Animation contains merge paths but they are disabled.");
        return null;
    L7:
        return new MergePathsContent(this);
    }

    public MergePathsMode b() {
        return this.f22919b;
    }

    public String c() {
        return this.f22918a;
    }

    public boolean d() {
        return this.f22920c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f22919b + '}';
    }
}
