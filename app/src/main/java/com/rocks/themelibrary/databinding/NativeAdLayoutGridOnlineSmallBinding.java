package com.rocks.themelibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesView;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdView;
import com.rocks.themelibrary.CustomRelativeLayout;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class NativeAdLayoutGridOnlineSmallBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f75769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NativeAdView f75770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f75771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Button f75772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AdChoicesView f75773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f75774f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f75775g;

    private NativeAdLayoutGridOnlineSmallBinding(CustomRelativeLayout r3, NativeAdView r4, TextView r5, Button r6, AdChoicesView r7, ImageView r8, TextView r9) {
        this.f75769a = r3;
        this.f75770b = r4;
        this.f75771c = r5;
        this.f75772d = r6;
        this.f75773e = r7;
        this.f75774f = r8;
        this.f75775g = r9;
    }

    public static NativeAdLayoutGridOnlineSmallBinding a(View r10) {
        int r3 = R.id.ad_view;
        NativeAdView r4 = (NativeAdView) ViewBindings.findChildViewById(r10, r3);
        if (r4 == null) goto L17;
        r3 = R.id.native_ad_attribution;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r10, r3);
        if (r5 == null) goto L17;
        r3 = R.id.native_ad_call_to_action;
        Button r6 = (Button) ViewBindings.findChildViewById(r10, r3);
        if (r6 == null) goto L17;
        r3 = R.id.native_ad_choices;
        AdChoicesView r7 = (AdChoicesView) ViewBindings.findChildViewById(r10, r3);
        if (r7 == null) goto L17;
        r3 = R.id.native_ad_media;
        ImageView r8 = (ImageView) ViewBindings.findChildViewById(r10, r3);
        if (r8 == null) goto L17;
        r3 = R.id.native_ad_title;
        TextView r9 = (TextView) ViewBindings.findChildViewById(r10, r3);
        if (r9 == null) goto L17;
        return new NativeAdLayoutGridOnlineSmallBinding((CustomRelativeLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r3)));
    }

    public static NativeAdLayoutGridOnlineSmallBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.native_ad_layout_grid_online_small, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f75769a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
