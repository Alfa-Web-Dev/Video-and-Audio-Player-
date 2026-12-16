package com.rocks.themelibrary.databinding;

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
import com.rocks.themelibrary.CustomRelativeLayout;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class AdfreeActivityBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f75495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f75496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NestedScrollView f75497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f75498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CustomRelativeLayout f75499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f75500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinearLayout f75501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearLayout f75502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f75503i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageView f75504j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ImageView f75505k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinearLayout f75506l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final View f75507m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final View f75508n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final View f75509o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final View f75510p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final View f75511q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TextView f75512r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f75513s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f75514t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f75515u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f75516v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f75517w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final FrameLayout f75518x;

    private AdfreeActivityBinding(CustomRelativeLayout r3, FrameLayout r4, NestedScrollView r5, ImageView r6, CustomRelativeLayout r7, TextView r8, LinearLayout r9, LinearLayout r10, TextView r11, ImageView r12, ImageView r13, LinearLayout r14, View r15, View r16, View r17, View r18, View r19, TextView r110, TextView r111, TextView r20, TextView r21, TextView r22, TextView r23, FrameLayout r24) {
        this.f75495a = r3;
        this.f75496b = r4;
        this.f75497c = r5;
        this.f75498d = r6;
        this.f75499e = r7;
        this.f75500f = r8;
        this.f75501g = r9;
        this.f75502h = r10;
        this.f75503i = r11;
        this.f75504j = r12;
        this.f75505k = r13;
        this.f75506l = r14;
        this.f75507m = r15;
        this.f75508n = r16;
        this.f75509o = r17;
        this.f75510p = r18;
        this.f75511q = r19;
        this.f75512r = r110;
        this.f75513s = r111;
        this.f75514t = r20;
        this.f75515u = r21;
        this.f75516v = r22;
        this.f75517w = r23;
        this.f75518x = r24;
    }

    public static AdfreeActivityBinding a(View r28) {
        int r3 = R.id.ad_frame_holder;
        FrameLayout r5 = (FrameLayout) ViewBindings.findChildViewById(r28, r3);
        if (r5 == null) goto L51;
        r3 = R.id.adfree_scroll_view;
        NestedScrollView r6 = (NestedScrollView) ViewBindings.findChildViewById(r28, r3);
        if (r6 == null) goto L51;
        r3 = R.id.back_arrow;
        ImageView r7 = (ImageView) ViewBindings.findChildViewById(r28, r3);
        if (r7 == null) goto L51;
        r3 = R.id.back_text;
        CustomRelativeLayout r8 = (CustomRelativeLayout) ViewBindings.findChildViewById(r28, r3);
        if (r8 == null) goto L51;
        r3 = R.id.creationtime;
        TextView r9 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r9 == null) goto L51;
        r3 = R.id.features_container;
        LinearLayout r10 = (LinearLayout) ViewBindings.findChildViewById(r28, r3);
        if (r10 == null) goto L51;
        r3 = R.id.firstlinear;
        LinearLayout r11 = (LinearLayout) ViewBindings.findChildViewById(r28, r3);
        if (r11 == null) goto L51;
        r3 = R.id.free_time_text;
        TextView r12 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r12 == null) goto L51;
        r3 = R.id.iv_adfree_gift;
        ImageView r13 = (ImageView) ViewBindings.findChildViewById(r28, r3);
        if (r13 == null) goto L51;
        r3 = R.id.premium;
        ImageView r14 = (ImageView) ViewBindings.findChildViewById(r28, r3);
        if (r14 == null) goto L51;
        r3 = R.id.progress_stepper_container;
        LinearLayout r15 = (LinearLayout) ViewBindings.findChildViewById(r28, r3);
        if (r15 == null) goto L51;
        r3 = R.id.step_line_1;
        View r16 = ViewBindings.findChildViewById(r28, r3);
        if (r16 == null) goto L51;
        r3 = R.id.step_line_2;
        View r17 = ViewBindings.findChildViewById(r28, r3);
        if (r17 == null) goto L51;
        r3 = R.id.step_node_1;
        View r18 = ViewBindings.findChildViewById(r28, r3);
        if (r18 == null) goto L51;
        r3 = R.id.step_node_2;
        View r19 = ViewBindings.findChildViewById(r28, r3);
        if (r19 == null) goto L51;
        r3 = R.id.step_node_3;
        View r20 = ViewBindings.findChildViewById(r28, r3);
        if (r20 == null) goto L51;
        r3 = R.id.tv_feature_hours_title;
        TextView r21 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r21 == null) goto L51;
        r3 = R.id.tv_feature_no_ads_title;
        TextView r22 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r22 == null) goto L51;
        r3 = R.id.tv_feature_smooth_title;
        TextView r23 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r23 == null) goto L51;
        r3 = R.id.tv_progress_count;
        TextView r24 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r24 == null) goto L51;
        r3 = R.id.tv_progress_label;
        TextView r25 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r25 == null) goto L51;
        r3 = R.id.watch_ad_button;
        TextView r26 = (TextView) ViewBindings.findChildViewById(r28, r3);
        if (r26 == null) goto L51;
        r3 = R.id.watch_ad_button_container;
        FrameLayout r27 = (FrameLayout) ViewBindings.findChildViewById(r28, r3);
        if (r27 == null) goto L51;
        return new AdfreeActivityBinding((CustomRelativeLayout) r28, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27);
    L51:
        throw new NullPointerException("Missing required view with ID: ".concat(r28.getResources().getResourceName(r3)));
    }

    public static AdfreeActivityBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static AdfreeActivityBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.adfree_activity, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f75495a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
