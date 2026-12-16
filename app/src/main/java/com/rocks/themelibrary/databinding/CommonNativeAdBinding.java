package com.rocks.themelibrary.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdView;
import com.rocks.themelibrary.ui.RoundCornerImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class CommonNativeAdBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NativeAdView f75558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RoundCornerImageView f75559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NativeAdView f75560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f75561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f75562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f75563f;

    public NativeAdView a() {
        return this.f75558a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return a();
    }
}
