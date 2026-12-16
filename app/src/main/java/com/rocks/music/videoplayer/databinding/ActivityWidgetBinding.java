package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.rocks.music.videoplayer.R;
import com.rocks.themelibrary.CustomRelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivityWidgetBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f69763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f69764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f69765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f69766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f69767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f69768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CustomRelativeLayout f69769g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearLayout f69770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ViewPager2 f69771i;

    private ActivityWidgetBinding(LinearLayout r3, ImageView r4, TextView r5, TextView r6, TextView r7, TextView r8, CustomRelativeLayout r9, LinearLayout r10, ViewPager2 r11) {
        this.f69763a = r3;
        this.f69764b = r4;
        this.f69765c = r5;
        this.f69766d = r6;
        this.f69767e = r7;
        this.f69768f = r8;
        this.f69769g = r9;
        this.f69770h = r10;
        this.f69771i = r11;
    }

    public static ActivityWidgetBinding a(View r12) {
        int r3 = R.id.back_press;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r12, r3);
        if (r4 == null) goto L21;
        r3 = R.id.chip_all;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r5 == null) goto L21;
        r3 = R.id.chip_home;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r6 == null) goto L21;
        r3 = R.id.chip_music;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r7 == null) goto L21;
        r3 = R.id.title;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r8 == null) goto L21;
        r3 = R.id.toolbar;
        CustomRelativeLayout r9 = (CustomRelativeLayout) ViewBindings.findChildViewById(r12, r3);
        if (r9 == null) goto L21;
        r3 = R.id.widget_chips_container;
        LinearLayout r10 = (LinearLayout) ViewBindings.findChildViewById(r12, r3);
        if (r10 == null) goto L21;
        r3 = R.id.widget_view_pager;
        ViewPager2 r11 = (ViewPager2) ViewBindings.findChildViewById(r12, r3);
        if (r11 == null) goto L21;
        return new ActivityWidgetBinding((LinearLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r3)));
    }

    public static ActivityWidgetBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static ActivityWidgetBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.activity_widget, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f69763a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
