package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;
import com.rocks.themelibrary.CustomRelativeLayout;
import com.rocks.themelibrary.databinding.AdframeLayoutBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class NewThemeActivityBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f70635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AdframeLayoutBinding f70636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f70637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f70638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ToolbarThemeActivityBinding f70639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ViewStub f70640f;

    private NewThemeActivityBinding(CustomRelativeLayout r3, AdframeLayoutBinding r4, FrameLayout r5, View r6, ToolbarThemeActivityBinding r7, ViewStub r8) {
        this.f70635a = r3;
        this.f70636b = r4;
        this.f70637c = r5;
        this.f70638d = r6;
        this.f70639e = r7;
        this.f70640f = r8;
    }

    public static NewThemeActivityBinding a(View r9) {
        int r3 = R.id.ad;
        View r4 = ViewBindings.findChildViewById(r9, r3);
        if (r4 == null) goto L15;
        AdframeLayoutBinding r5 = AdframeLayoutBinding.a(r4);
        r3 = R.id.container;
        FrameLayout r6 = (FrameLayout) ViewBindings.findChildViewById(r9, r3);
        if (r6 == null) goto L15;
        r3 = R.id.shadow;
        View r7 = ViewBindings.findChildViewById(r9, r3);
        if (r7 == null) goto L15;
        r3 = R.id.toolbar;
        View r8 = ViewBindings.findChildViewById(r9, r3);
        if (r8 == null) goto L15;
        ToolbarThemeActivityBinding r10 = ToolbarThemeActivityBinding.a(r8);
        r3 = R.id.view_stub_loader_new_theme_activity;
        ViewStub r11 = (ViewStub) ViewBindings.findChildViewById(r9, r3);
        if (r11 == null) goto L15;
        return new NewThemeActivityBinding((CustomRelativeLayout) r9, r5, r6, r7, r10, r11);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r3)));
    }

    public static NewThemeActivityBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static NewThemeActivityBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.new_theme_activity, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f70635a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
