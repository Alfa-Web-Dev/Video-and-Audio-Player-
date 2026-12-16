package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;
import com.rocks.themelibrary.CustomRelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class NewThemeUiFragmentBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NestedScrollView f70641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CustomRelativeLayout f70642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f70643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CustomRelativeLayout f70644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f70645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CustomRelativeLayout f70646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f70647g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CustomRelativeLayout f70648h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f70649i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Button f70650j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f70651k;

    private NewThemeUiFragmentBinding(NestedScrollView r3, CustomRelativeLayout r4, TextView r5, CustomRelativeLayout r6, TextView r7, CustomRelativeLayout r8, TextView r9, CustomRelativeLayout r10, TextView r11, Button r12, TextView r13) {
        this.f70641a = r3;
        this.f70642b = r4;
        this.f70643c = r5;
        this.f70644d = r6;
        this.f70645e = r7;
        this.f70646f = r8;
        this.f70647g = r9;
        this.f70648h = r10;
        this.f70649i = r11;
        this.f70650j = r12;
        this.f70651k = r13;
    }

    public static NewThemeUiFragmentBinding a(View r14) {
        int r3 = R.id.custom_theme;
        CustomRelativeLayout r4 = (CustomRelativeLayout) ViewBindings.findChildViewById(r14, r3);
        if (r4 == null) goto L25;
        r3 = R.id.customize_tv;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r5 == null) goto L25;
        r3 = R.id.flat_theme;
        CustomRelativeLayout r6 = (CustomRelativeLayout) ViewBindings.findChildViewById(r14, r3);
        if (r6 == null) goto L25;
        r3 = R.id.flat_tv;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r7 == null) goto L25;
        r3 = R.id.gradient_theme;
        CustomRelativeLayout r8 = (CustomRelativeLayout) ViewBindings.findChildViewById(r14, r3);
        if (r8 == null) goto L25;
        r3 = R.id.gradient_tv;
        TextView r9 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r9 == null) goto L25;
        r3 = R.id.player_theme;
        CustomRelativeLayout r10 = (CustomRelativeLayout) ViewBindings.findChildViewById(r14, r3);
        if (r10 == null) goto L25;
        r3 = R.id.player_tv;
        TextView r11 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r11 == null) goto L25;
        r3 = R.id.setDefaultTheme;
        Button r12 = (Button) ViewBindings.findChildViewById(r14, r3);
        if (r12 == null) goto L25;
        r3 = R.id.vibhor;
        TextView r13 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r13 == null) goto L25;
        return new NewThemeUiFragmentBinding((NestedScrollView) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r3)));
    }

    public static NewThemeUiFragmentBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.new_theme_ui_fragment, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public NestedScrollView b() {
        return this.f70641a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
