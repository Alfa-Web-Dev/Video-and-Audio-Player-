package com.malmstein.fenster.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesView;
import com.google.android.libraries.ads.mobile.sdk.nativead.MediaView;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdView;
import com.malmstein.fenster.R;

/* JADX INFO: loaded from: classes5.dex */
public final class NativeAdCastBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NativeAdView f50506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f50507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NativeAdView f50508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f50509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f50510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f50511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f50512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AdChoicesView f50513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MediaView f50514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f50515j;

    private NativeAdCastBinding(NativeAdView r3, ImageView r4, NativeAdView r5, LinearLayout r6, TextView r7, TextView r8, TextView r9, AdChoicesView r10, MediaView r11, TextView r12) {
        this.f50506a = r3;
        this.f50507b = r4;
        this.f50508c = r5;
        this.f50509d = r6;
        this.f50510e = r7;
        this.f50511f = r8;
        this.f50512g = r9;
        this.f50513h = r10;
        this.f50514i = r11;
        this.f50515j = r12;
    }

    public static NativeAdCastBinding a(View r13) {
        int r3 = R.id.ad_app_icon;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r13, r3);
        if (r4 == null) goto L21;
        NativeAdView r5 = (NativeAdView) r13;
        r3 = R.id.line1;
        LinearLayout r6 = (LinearLayout) ViewBindings.findChildViewById(r13, r3);
        if (r6 == null) goto L21;
        r3 = R.id.native_ad_attribution;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r13, r3);
        if (r7 == null) goto L21;
        r3 = R.id.native_ad_body;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r13, r3);
        if (r8 == null) goto L21;
        r3 = R.id.native_ad_call_to_action;
        TextView r9 = (TextView) ViewBindings.findChildViewById(r13, r3);
        if (r9 == null) goto L21;
        r3 = R.id.native_ad_choices;
        AdChoicesView r10 = (AdChoicesView) ViewBindings.findChildViewById(r13, r3);
        if (r10 == null) goto L21;
        r3 = R.id.native_ad_media;
        MediaView r11 = (MediaView) ViewBindings.findChildViewById(r13, r3);
        if (r11 == null) goto L21;
        r3 = R.id.native_ad_title;
        TextView r12 = (TextView) ViewBindings.findChildViewById(r13, r3);
        if (r12 == null) goto L21;
        return new NativeAdCastBinding(r5, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r3)));
    }

    public NativeAdView b() {
        return this.f50506a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
