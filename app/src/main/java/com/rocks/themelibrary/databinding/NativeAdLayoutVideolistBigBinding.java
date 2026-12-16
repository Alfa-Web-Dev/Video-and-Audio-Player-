package com.rocks.themelibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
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
public final class NativeAdLayoutVideolistBigBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NativeAdView f75790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RoundCornerImageView f75791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f75792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final NativeAdView f75793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f75794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Button f75795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AdChoicesView f75796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MediaView f75797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f75798i;

    private NativeAdLayoutVideolistBigBinding(NativeAdView r3, RoundCornerImageView r4, LinearLayout r5, NativeAdView r6, TextView r7, Button r8, AdChoicesView r9, MediaView r10, TextView r11) {
        this.f75790a = r3;
        this.f75791b = r4;
        this.f75792c = r5;
        this.f75793d = r6;
        this.f75794e = r7;
        this.f75795f = r8;
        this.f75796g = r9;
        this.f75797h = r10;
        this.f75798i = r11;
    }

    public static NativeAdLayoutVideolistBigBinding a(View r12) {
        int r3 = R.id.ad_app_icon;
        RoundCornerImageView r4 = (RoundCornerImageView) ViewBindings.findChildViewById(r12, r3);
        if (r4 == null) goto L19;
        r3 = R.id.ad_unit;
        LinearLayout r5 = (LinearLayout) ViewBindings.findChildViewById(r12, r3);
        if (r5 == null) goto L19;
        NativeAdView r6 = (NativeAdView) r12;
        r3 = R.id.native_ad_attribution;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r7 == null) goto L19;
        r3 = R.id.native_ad_call_to_action;
        Button r8 = (Button) ViewBindings.findChildViewById(r12, r3);
        if (r8 == null) goto L19;
        r3 = R.id.native_ad_choices;
        AdChoicesView r9 = (AdChoicesView) ViewBindings.findChildViewById(r12, r3);
        if (r9 == null) goto L19;
        r3 = R.id.native_ad_media;
        MediaView r10 = (MediaView) ViewBindings.findChildViewById(r12, r3);
        if (r10 == null) goto L19;
        r3 = R.id.native_ad_title;
        TextView r11 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r11 == null) goto L19;
        return new NativeAdLayoutVideolistBigBinding(r6, r4, r5, r6, r7, r8, r9, r10, r11);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r3)));
    }

    public static NativeAdLayoutVideolistBigBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.native_ad_layout_videolist_big, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public NativeAdView b() {
        return this.f75790a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
