package com.example.common_player.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.common_player.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ThumbitemviewBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FrameLayout f29454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f29455b;

    private ThumbitemviewBinding(FrameLayout r3, ImageView r4) {
        this.f29454a = r3;
        this.f29455b = r4;
    }

    public static ThumbitemviewBinding a(View r3) {
        int r4 = R.id.thumbNail;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L7;
        return new ThumbitemviewBinding((FrameLayout) r3, r5);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public static ThumbitemviewBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.thumbitemview, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public FrameLayout b() {
        return this.f29454a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
