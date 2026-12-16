package com.example.common_player.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.common_player.R;

/* JADX INFO: loaded from: classes3.dex */
public final class TutorialPage2Binding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f29457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f29458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f29459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f29460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f29461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f29462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f29463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageView f29464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageView f29465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageView f29466j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f29467k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinearLayout f29468l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinearLayout f29469m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TextView f29470n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final LinearLayout f29471o;

    private TutorialPage2Binding(ConstraintLayout r3, ImageView r4, ImageView r5, ImageView r6, ImageView r7, ImageView r8, ImageView r9, ImageView r10, ImageView r11, ImageView r12, TextView r13, LinearLayout r14, LinearLayout r15, TextView r16, LinearLayout r17) {
        this.f29457a = r3;
        this.f29458b = r4;
        this.f29459c = r5;
        this.f29460d = r6;
        this.f29461e = r7;
        this.f29462f = r8;
        this.f29463g = r9;
        this.f29464h = r10;
        this.f29465i = r11;
        this.f29466j = r12;
        this.f29467k = r13;
        this.f29468l = r14;
        this.f29469m = r15;
        this.f29470n = r16;
        this.f29471o = r17;
    }

    public static TutorialPage2Binding a(View r19) {
        int r3 = R.id.img_fast_forward;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r19, r3);
        if (r5 == null) goto L33;
        r3 = R.id.img_forward_loop;
        ImageView r6 = (ImageView) ViewBindings.findChildViewById(r19, r3);
        if (r6 == null) goto L33;
        r3 = R.id.img_middle_thumb;
        ImageView r7 = (ImageView) ViewBindings.findChildViewById(r19, r3);
        if (r7 == null) goto L33;
        r3 = R.id.img_pause_loop;
        ImageView r8 = (ImageView) ViewBindings.findChildViewById(r19, r3);
        if (r8 == null) goto L33;
        r3 = R.id.img_play_pause;
        ImageView r9 = (ImageView) ViewBindings.findChildViewById(r19, r3);
        if (r9 == null) goto L33;
        r3 = R.id.img_rewind;
        ImageView r10 = (ImageView) ViewBindings.findChildViewById(r19, r3);
        if (r10 == null) goto L33;
        r3 = R.id.img_rewind_loop;
        ImageView r11 = (ImageView) ViewBindings.findChildViewById(r19, r3);
        if (r11 == null) goto L33;
        r3 = R.id.img_right_indicator;
        ImageView r12 = (ImageView) ViewBindings.findChildViewById(r19, r3);
        if (r12 == null) goto L33;
        r3 = R.id.img_right_thumb;
        ImageView r13 = (ImageView) ViewBindings.findChildViewById(r19, r3);
        if (r13 == null) goto L33;
        r3 = R.id.tv_10_sec;
        TextView r14 = (TextView) ViewBindings.findChildViewById(r19, r3);
        if (r14 == null) goto L33;
        r3 = R.id.tv_fast_forward;
        LinearLayout r15 = (LinearLayout) ViewBindings.findChildViewById(r19, r3);
        if (r15 == null) goto L33;
        r3 = R.id.tv_play_pause;
        LinearLayout r16 = (LinearLayout) ViewBindings.findChildViewById(r19, r3);
        if (r16 == null) goto L33;
        r3 = R.id.tv_plus_10_sec;
        TextView r17 = (TextView) ViewBindings.findChildViewById(r19, r3);
        if (r17 == null) goto L33;
        r3 = R.id.tv_rewind;
        LinearLayout r18 = (LinearLayout) ViewBindings.findChildViewById(r19, r3);
        if (r18 == null) goto L33;
        return new TutorialPage2Binding((ConstraintLayout) r19, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    L33:
        throw new NullPointerException("Missing required view with ID: ".concat(r19.getResources().getResourceName(r3)));
    }

    public static TutorialPage2Binding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static TutorialPage2Binding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.tutorial_page_2, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ConstraintLayout b() {
        return this.f29457a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
