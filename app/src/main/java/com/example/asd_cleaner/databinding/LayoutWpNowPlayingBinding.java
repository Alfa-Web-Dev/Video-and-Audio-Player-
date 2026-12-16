package com.example.asd_cleaner.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.asd_cleaner.R;
import com.rocks.themelibrary.ui.RoundCornerImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class LayoutWpNowPlayingBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f27486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RoundCornerImageView f27487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f27488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageButton f27489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatImageButton f27490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AppCompatImageButton f27491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f27492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearLayout f27493h;

    private LayoutWpNowPlayingBinding(LinearLayout r3, RoundCornerImageView r4, TextView r5, AppCompatImageButton r6, AppCompatImageButton r7, AppCompatImageButton r8, TextView r9, LinearLayout r10) {
        this.f27486a = r3;
        this.f27487b = r4;
        this.f27488c = r5;
        this.f27489d = r6;
        this.f27490e = r7;
        this.f27491f = r8;
        this.f27492g = r9;
        this.f27493h = r10;
    }

    public static LayoutWpNowPlayingBinding a(View r11) {
        int r3 = R.id.wpNowPlayingArt;
        RoundCornerImageView r4 = (RoundCornerImageView) ViewBindings.findChildViewById(r11, r3);
        if (r4 == null) goto L19;
        r3 = R.id.wpNowPlayingArtist;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r11, r3);
        if (r5 == null) goto L19;
        r3 = R.id.wpNowPlayingClose;
        AppCompatImageButton r6 = (AppCompatImageButton) ViewBindings.findChildViewById(r11, r3);
        if (r6 == null) goto L19;
        r3 = R.id.wpNowPlayingPlayPause;
        AppCompatImageButton r7 = (AppCompatImageButton) ViewBindings.findChildViewById(r11, r3);
        if (r7 == null) goto L19;
        r3 = R.id.wpNowPlayingQueue;
        AppCompatImageButton r8 = (AppCompatImageButton) ViewBindings.findChildViewById(r11, r3);
        if (r8 == null) goto L19;
        r3 = R.id.wpNowPlayingTitle;
        TextView r9 = (TextView) ViewBindings.findChildViewById(r11, r3);
        if (r9 == null) goto L19;
        r3 = R.id.wpNowPlayingTrackHolder;
        LinearLayout r10 = (LinearLayout) ViewBindings.findChildViewById(r11, r3);
        if (r10 == null) goto L19;
        return new LayoutWpNowPlayingBinding((LinearLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r3)));
    }

    public LinearLayout b() {
        return this.f27486a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
