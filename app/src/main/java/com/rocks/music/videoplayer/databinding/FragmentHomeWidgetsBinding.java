package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public final class FragmentHomeWidgetsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NestedScrollView f70060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f70061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f70062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f70063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f70064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f70065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinearLayout f70066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageView f70067h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageView f70068i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageView f70069j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final FrameLayout f70070k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final FrameLayout f70071l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ImageView f70072m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TextView f70073n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TextView f70074o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final LinearLayout f70075p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final TextView f70076q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TextView f70077r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final NestedScrollView f70078s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final LinearLayout f70079t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final LinearLayout f70080u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f70081v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f70082w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LinearLayout f70083x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f70084y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f70085z;

    private FragmentHomeWidgetsBinding(NestedScrollView r3, TextView r4, TextView r5, TextView r6, TextView r7, TextView r8, LinearLayout r9, ImageView r10, ImageView r11, ImageView r12, FrameLayout r13, FrameLayout r14, ImageView r15, TextView r16, TextView r17, LinearLayout r18, TextView r19, TextView r110, NestedScrollView r111, LinearLayout r20, LinearLayout r21, TextView r22, TextView r23, LinearLayout r24, TextView r25, TextView r26) {
        this.f70060a = r3;
        this.f70061b = r4;
        this.f70062c = r5;
        this.f70063d = r6;
        this.f70064e = r7;
        this.f70065f = r8;
        this.f70066g = r9;
        this.f70067h = r10;
        this.f70068i = r11;
        this.f70069j = r12;
        this.f70070k = r13;
        this.f70071l = r14;
        this.f70072m = r15;
        this.f70073n = r16;
        this.f70074o = r17;
        this.f70075p = r18;
        this.f70076q = r19;
        this.f70077r = r110;
        this.f70078s = r111;
        this.f70079t = r20;
        this.f70080u = r21;
        this.f70081v = r22;
        this.f70082w = r23;
        this.f70083x = r24;
        this.f70084y = r25;
        this.f70085z = r26;
    }

    public static FragmentHomeWidgetsBinding a(View r30) {
        int r3 = R.id.add_shortcut_button;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r30, r3);
        if (r5 == null) goto L53;
        r3 = R.id.add_widget_one_button;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r30, r3);
        if (r6 == null) goto L53;
        r3 = R.id.add_widget_three_button;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r30, r3);
        if (r7 == null) goto L53;
        r3 = R.id.add_widget_two_button;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r30, r3);
        if (r8 == null) goto L53;
        r3 = R.id.home_widget_info_banner;
        TextView r9 = (TextView) ViewBindings.findChildViewById(r30, r3);
        if (r9 == null) goto L53;
        r3 = R.id.home_widgets_container;
        LinearLayout r10 = (LinearLayout) ViewBindings.findChildViewById(r30, r3);
        if (r10 == null) goto L53;
        r3 = R.id.image1;
        ImageView r11 = (ImageView) ViewBindings.findChildViewById(r30, r3);
        if (r11 == null) goto L53;
        r3 = R.id.image2;
        ImageView r12 = (ImageView) ViewBindings.findChildViewById(r30, r3);
        if (r12 == null) goto L53;
        r3 = R.id.image3;
        ImageView r13 = (ImageView) ViewBindings.findChildViewById(r30, r3);
        if (r13 == null) goto L53;
        r3 = R.id.music_widgets_container;
        FrameLayout r14 = (FrameLayout) ViewBindings.findChildViewById(r30, r3);
        if (r14 == null) goto L53;
        r3 = R.id.native_ad_container;
        FrameLayout r15 = (FrameLayout) ViewBindings.findChildViewById(r30, r3);
        if (r15 == null) goto L53;
        r3 = R.id.shortcut_image;
        ImageView r16 = (ImageView) ViewBindings.findChildViewById(r30, r3);
        if (r16 == null) goto L53;
        r3 = R.id.shortcut_widget_name;
        TextView r17 = (TextView) ViewBindings.findChildViewById(r30, r3);
        if (r17 == null) goto L53;
        r3 = R.id.shortcut_widget_size;
        TextView r18 = (TextView) ViewBindings.findChildViewById(r30, r3);
        if (r18 == null) goto L53;
        r3 = R.id.widget_one;
        LinearLayout r19 = (LinearLayout) ViewBindings.findChildViewById(r30, r3);
        if (r19 == null) goto L53;
        r3 = R.id.widget_one_name;
        TextView r20 = (TextView) ViewBindings.findChildViewById(r30, r3);
        if (r20 == null) goto L53;
        r3 = R.id.widget_one_size;
        TextView r21 = (TextView) ViewBindings.findChildViewById(r30, r3);
        if (r21 == null) goto L53;
        NestedScrollView r4 = (NestedScrollView) r30;
        r3 = R.id.widget_shortcut;
        LinearLayout r23 = (LinearLayout) ViewBindings.findChildViewById(r30, r3);
        if (r23 == null) goto L53;
        r3 = R.id.widget_three;
        LinearLayout r24 = (LinearLayout) ViewBindings.findChildViewById(r30, r3);
        if (r24 == null) goto L53;
        r3 = R.id.widget_three_name;
        TextView r25 = (TextView) ViewBindings.findChildViewById(r30, r3);
        if (r25 == null) goto L53;
        r3 = R.id.widget_three_size;
        TextView r26 = (TextView) ViewBindings.findChildViewById(r30, r3);
        if (r26 == null) goto L53;
        r3 = R.id.widget_two;
        LinearLayout r27 = (LinearLayout) ViewBindings.findChildViewById(r30, r3);
        if (r27 == null) goto L53;
        r3 = R.id.widget_two_name;
        TextView r28 = (TextView) ViewBindings.findChildViewById(r30, r3);
        if (r28 == null) goto L53;
        r3 = R.id.widget_two_size;
        TextView r29 = (TextView) ViewBindings.findChildViewById(r30, r3);
        if (r29 == null) goto L53;
        return new FragmentHomeWidgetsBinding(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r4, r23, r24, r25, r26, r27, r28, r29);
    L53:
        throw new NullPointerException("Missing required view with ID: ".concat(r30.getResources().getResourceName(r3)));
    }

    public static FragmentHomeWidgetsBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.fragment_home_widgets, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public NestedScrollView b() {
        return this.f70060a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
