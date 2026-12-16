package com.airbnb.lottie.model;

import androidx.annotation.RestrictTo;
import androidx.collection.LruCache;
import com.airbnb.lottie.LottieComposition;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class LottieCompositionCache {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final LottieCompositionCache f22824b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LruCache f22825a;

    static {
        f22824b = new LottieCompositionCache();
    }

    LottieCompositionCache() {
        this.f22825a = new LruCache(20);
    }

    public static LottieCompositionCache b() {
        return f22824b;
    }

    public LottieComposition a(String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return (LottieComposition) this.f22825a.get(r3);
    }

    public void c(String r3, LottieComposition r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.f22825a.put(r3, r4);
    }
}
