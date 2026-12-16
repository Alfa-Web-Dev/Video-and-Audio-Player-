package com.rareprob.core_pulgin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rareprob.core_pulgin.R;

/* JADX INFO: loaded from: classes5.dex */
public final class LayoutFullScreenNativeAdBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FrameLayout f58934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f58935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f58936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FrameLayout f58937d;

    private LayoutFullScreenNativeAdBinding(FrameLayout r3, FrameLayout r4, FrameLayout r5, FrameLayout r6) {
        this.f58934a = r3;
        this.f58935b = r4;
        this.f58936c = r5;
        this.f58937d = r6;
    }

    public static LayoutFullScreenNativeAdBinding a(View r4) {
        int r3 = R.id.btnClose;
        FrameLayout r5 = (FrameLayout) ViewBindings.findChildViewById(r4, r3);
        if (r5 == null) goto L10;
        FrameLayout r6 = (FrameLayout) r4;
        int r7 = R.id.native_ad_frame;
        FrameLayout r8 = (FrameLayout) ViewBindings.findChildViewById(r4, r7);
        if (r8 != null) goto L7;
        r3 = r7;
        goto L10
    L7:
        return new LayoutFullScreenNativeAdBinding(r6, r5, r6, r8);
    L10:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r3)));
    }

    public static LayoutFullScreenNativeAdBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static LayoutFullScreenNativeAdBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.layout_full_screen_native_ad, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public FrameLayout b() {
        return this.f58934a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
