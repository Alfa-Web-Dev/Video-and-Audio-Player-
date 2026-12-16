package com.rocks.themelibrary.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class BannerContainerSmallSpaceBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f75528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f75529b;

    private BannerContainerSmallSpaceBinding(ConstraintLayout r3, FrameLayout r4) {
        this.f75528a = r3;
        this.f75529b = r4;
    }

    public static BannerContainerSmallSpaceBinding a(View r3) {
        int r4 = R.id.adViewContainer;
        FrameLayout r5 = (FrameLayout) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L7;
        return new BannerContainerSmallSpaceBinding((ConstraintLayout) r3, r5);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public ConstraintLayout b() {
        return this.f75528a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
