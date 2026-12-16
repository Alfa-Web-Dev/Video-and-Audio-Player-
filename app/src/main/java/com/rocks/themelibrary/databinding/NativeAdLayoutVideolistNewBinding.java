package com.rocks.themelibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesView;
import com.google.android.libraries.ads.mobile.sdk.nativead.MediaView;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdView;
import com.rocks.themelibrary.R;
import com.rocks.themelibrary.ui.RoundCornerImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class NativeAdLayoutVideolistNewBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FrameLayout f75800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RoundCornerImageView f75801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f75802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final NativeAdView f75803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f75804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Button f75805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AdChoicesView f75806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FrameLayout f75807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MediaView f75808i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f75809j;

    private NativeAdLayoutVideolistNewBinding(FrameLayout r3, RoundCornerImageView r4, LinearLayout r5, NativeAdView r6, TextView r7, Button r8, AdChoicesView r9, FrameLayout r10, MediaView r11, TextView r12) {
        this.f75800a = r3;
        this.f75801b = r4;
        this.f75802c = r5;
        this.f75803d = r6;
        this.f75804e = r7;
        this.f75805f = r8;
        this.f75806g = r9;
        this.f75807h = r10;
        this.f75808i = r11;
        this.f75809j = r12;
    }

    public static NativeAdLayoutVideolistNewBinding a(View r13) {
        int r3 = R.id.ad_app_icon;
        RoundCornerImageView r4 = (RoundCornerImageView) ViewBindings.findChildViewById(r13, r3);
        if (r4 == null) goto L23;
        r3 = R.id.ad_unit;
        LinearLayout r5 = (LinearLayout) ViewBindings.findChildViewById(r13, r3);
        if (r5 == null) goto L23;
        r3 = R.id.ad_view;
        NativeAdView r6 = (NativeAdView) ViewBindings.findChildViewById(r13, r3);
        if (r6 == null) goto L23;
        r3 = R.id.native_ad_attribution;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r13, r3);
        if (r7 == null) goto L23;
        r3 = R.id.native_ad_call_to_action;
        Button r8 = (Button) ViewBindings.findChildViewById(r13, r3);
        if (r8 == null) goto L23;
        r3 = R.id.native_ad_choices;
        AdChoicesView r9 = (AdChoicesView) ViewBindings.findChildViewById(r13, r3);
        if (r9 == null) goto L23;
        r3 = R.id.native_ad_container;
        FrameLayout r10 = (FrameLayout) ViewBindings.findChildViewById(r13, r3);
        if (r10 == null) goto L23;
        r3 = R.id.native_ad_media;
        MediaView r11 = (MediaView) ViewBindings.findChildViewById(r13, r3);
        if (r11 == null) goto L23;
        r3 = R.id.native_ad_title;
        TextView r12 = (TextView) ViewBindings.findChildViewById(r13, r3);
        if (r12 == null) goto L23;
        return new NativeAdLayoutVideolistNewBinding((FrameLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r3)));
    }

    public static NativeAdLayoutVideolistNewBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.native_ad_layout_videolist_new, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public FrameLayout b() {
        return this.f75800a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
