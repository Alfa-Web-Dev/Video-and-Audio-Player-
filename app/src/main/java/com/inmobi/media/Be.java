package com.inmobi.media;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.inmobi.media.ads.nativeAd.MediaView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f46327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f46328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MediaView f46329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f46330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Fe f46331e;

    public Be(ViewGroup r3, ImageView r4, MediaView r5, List r6, Fe r7) {
        Intrinsics.h(r3, "parentView");
        Intrinsics.h(r6, "friendlyViews");
        Intrinsics.h(r7, "nativeVisibilitySpec");
        this.f46327a = r3;
        this.f46328b = r4;
        this.f46329c = r5;
        this.f46330d = r6;
        this.f46331e = r7;
    }
}
