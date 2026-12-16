package com.rocks.photosgallery.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesView;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdView;
import com.rocks.photosgallery.R;

/* JADX INFO: loaded from: classes6.dex */
public final class NativeAdLayoutStatusNewBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NativeAdView f72487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f72488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NativeAdView f72489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f72490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f72491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Button f72492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AdChoicesView f72493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f72494h;

    private NativeAdLayoutStatusNewBinding(NativeAdView r3, ImageView r4, NativeAdView r5, TextView r6, TextView r7, Button r8, AdChoicesView r9, TextView r10) {
        this.f72487a = r3;
        this.f72488b = r4;
        this.f72489c = r5;
        this.f72490d = r6;
        this.f72491e = r7;
        this.f72492f = r8;
        this.f72493g = r9;
        this.f72494h = r10;
    }

    public static NativeAdLayoutStatusNewBinding a(View r11) {
        int r3 = R.id.ad_app_icon;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r11, r3);
        if (r4 == null) goto L17;
        NativeAdView r5 = (NativeAdView) r11;
        r3 = R.id.native_ad_attribution;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r11, r3);
        if (r6 == null) goto L17;
        r3 = R.id.native_ad_body;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r11, r3);
        if (r7 == null) goto L17;
        r3 = R.id.native_ad_call_to_action;
        Button r8 = (Button) ViewBindings.findChildViewById(r11, r3);
        if (r8 == null) goto L17;
        r3 = R.id.native_ad_choices;
        AdChoicesView r9 = (AdChoicesView) ViewBindings.findChildViewById(r11, r3);
        if (r9 == null) goto L17;
        r3 = R.id.native_ad_title;
        TextView r10 = (TextView) ViewBindings.findChildViewById(r11, r3);
        if (r10 == null) goto L17;
        return new NativeAdLayoutStatusNewBinding(r5, r4, r5, r6, r7, r8, r9, r10);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r3)));
    }

    public NativeAdView b() {
        return this.f72487a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
