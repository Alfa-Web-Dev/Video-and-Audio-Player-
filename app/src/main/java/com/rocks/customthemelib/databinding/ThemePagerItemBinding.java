package com.rocks.customthemelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.customthemelib.R;
import com.rocks.themelibrary.CustomRelativeLayout;

/* JADX INFO: loaded from: classes5.dex */
public final class ThemePagerItemBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f60729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f60730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f60731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CustomRelativeLayout f60732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CardView f60733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f60734f;

    private ThemePagerItemBinding(CustomRelativeLayout r3, ImageView r4, ImageView r5, CustomRelativeLayout r6, CardView r7, LinearLayout r8) {
        this.f60729a = r3;
        this.f60730b = r4;
        this.f60731c = r5;
        this.f60732d = r6;
        this.f60733e = r7;
        this.f60734f = r8;
    }

    public static ThemePagerItemBinding a(View r9) {
        int r3 = R.id.crown;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r9, r3);
        if (r4 == null) goto L13;
        r3 = R.id.galleryAppDemoImg;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r9, r3);
        if (r5 == null) goto L13;
        CustomRelativeLayout r6 = (CustomRelativeLayout) r9;
        r3 = R.id.imageholder;
        CardView r7 = (CardView) ViewBindings.findChildViewById(r9, r3);
        if (r7 == null) goto L13;
        r3 = R.id.linear;
        LinearLayout r8 = (LinearLayout) ViewBindings.findChildViewById(r9, r3);
        if (r8 == null) goto L13;
        return new ThemePagerItemBinding(r6, r4, r5, r6, r7, r8);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r3)));
    }

    public static ThemePagerItemBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.theme_pager_item, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f60729a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
