package com.rocks.themelibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesView;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdView;
import com.rocks.themelibrary.CustomRelativeLayout;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class NativeIconAdBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f75824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f75825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NativeAdView f75826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f75827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AdChoicesView f75828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f75829f;

    private NativeIconAdBinding(CustomRelativeLayout r3, ImageView r4, NativeAdView r5, TextView r6, AdChoicesView r7, TextView r8) {
        this.f75824a = r3;
        this.f75825b = r4;
        this.f75826c = r5;
        this.f75827d = r6;
        this.f75828e = r7;
        this.f75829f = r8;
    }

    public static NativeIconAdBinding a(View r9) {
        int r3 = R.id.ad_app_icon;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r9, r3);
        if (r4 == null) goto L15;
        r3 = R.id.ad_view;
        NativeAdView r5 = (NativeAdView) ViewBindings.findChildViewById(r9, r3);
        if (r5 == null) goto L15;
        r3 = R.id.native_ad_attribution;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r9, r3);
        if (r6 == null) goto L15;
        r3 = R.id.native_ad_choices;
        AdChoicesView r7 = (AdChoicesView) ViewBindings.findChildViewById(r9, r3);
        if (r7 == null) goto L15;
        r3 = R.id.native_ad_title;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r9, r3);
        if (r8 == null) goto L15;
        return new NativeIconAdBinding((CustomRelativeLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r3)));
    }

    public static NativeIconAdBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.native_icon_ad, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f75824a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
