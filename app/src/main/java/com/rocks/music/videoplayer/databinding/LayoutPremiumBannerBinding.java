package com.rocks.music.videoplayer.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public final class LayoutPremiumBannerBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f70326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f70327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f70328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f70329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f70330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f70331f;

    private LayoutPremiumBannerBinding(ConstraintLayout r3, TextView r4, ImageView r5, ImageView r6, TextView r7, TextView r8) {
        this.f70326a = r3;
        this.f70327b = r4;
        this.f70328c = r5;
        this.f70329d = r6;
        this.f70330e = r7;
        this.f70331f = r8;
    }

    public static LayoutPremiumBannerBinding a(View r9) {
        int r3 = R.id.btn_go_premium;
        TextView r4 = (TextView) ViewBindings.findChildViewById(r9, r3);
        if (r4 == null) goto L15;
        r3 = R.id.iv_premium_badge;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r9, r3);
        if (r5 == null) goto L15;
        r3 = R.id.iv_premium_sparkle;
        ImageView r6 = (ImageView) ViewBindings.findChildViewById(r9, r3);
        if (r6 == null) goto L15;
        r3 = R.id.tv_premium_desc;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r9, r3);
        if (r7 == null) goto L15;
        r3 = R.id.tv_premium_title;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r9, r3);
        if (r8 == null) goto L15;
        return new LayoutPremiumBannerBinding((ConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r3)));
    }

    public ConstraintLayout b() {
        return this.f70326a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
