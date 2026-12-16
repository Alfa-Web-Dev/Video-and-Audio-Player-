package com.rocks.themelibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.CustomRelativeLayout;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class HowToUseViewpagerItemBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f75638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CustomRelativeLayout f75639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f75640c;

    private HowToUseViewpagerItemBinding(CustomRelativeLayout r3, CustomRelativeLayout r4, ImageView r5) {
        this.f75638a = r3;
        this.f75639b = r4;
        this.f75640c = r5;
    }

    public static HowToUseViewpagerItemBinding a(View r3) {
        CustomRelativeLayout r4 = (CustomRelativeLayout) r3;
        int r5 = R.id.imageView;
        ImageView r6 = (ImageView) ViewBindings.findChildViewById(r3, r5);
        if (r6 == null) goto L7;
        return new HowToUseViewpagerItemBinding(r4, r4, r6);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r5)));
    }

    public static HowToUseViewpagerItemBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.how_to_use_viewpager_item, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f75638a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
