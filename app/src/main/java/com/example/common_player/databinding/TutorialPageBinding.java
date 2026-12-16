package com.example.common_player.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.common_player.R;

/* JADX INFO: loaded from: classes3.dex */
public final class TutorialPageBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f29472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RelativeLayout f29473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RelativeLayout f29474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RelativeLayout f29475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f29476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f29477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f29478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageView f29479h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageView f29480i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageView f29481j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ImageView f29482k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ImageView f29483l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ImageView f29484m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ImageView f29485n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ImageView f29486o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final TextView f29487p;

    private TutorialPageBinding(ConstraintLayout r3, RelativeLayout r4, RelativeLayout r5, RelativeLayout r6, ImageView r7, ImageView r8, ImageView r9, ImageView r10, ImageView r11, ImageView r12, ImageView r13, ImageView r14, ImageView r15, ImageView r16, ImageView r17, TextView r18) {
        this.f29472a = r3;
        this.f29473b = r4;
        this.f29474c = r5;
        this.f29475d = r6;
        this.f29476e = r7;
        this.f29477f = r8;
        this.f29478g = r9;
        this.f29479h = r10;
        this.f29480i = r11;
        this.f29481j = r12;
        this.f29482k = r13;
        this.f29483l = r14;
        this.f29484m = r15;
        this.f29485n = r16;
        this.f29486o = r17;
        this.f29487p = r18;
    }

    public static TutorialPageBinding a(View r20) {
        int r3 = R.id.btn_brightness;
        RelativeLayout r5 = (RelativeLayout) ViewBindings.findChildViewById(r20, r3);
        if (r5 == null) goto L35;
        r3 = R.id.btn_seek;
        RelativeLayout r6 = (RelativeLayout) ViewBindings.findChildViewById(r20, r3);
        if (r6 == null) goto L35;
        r3 = R.id.btn_volume;
        RelativeLayout r7 = (RelativeLayout) ViewBindings.findChildViewById(r20, r3);
        if (r7 == null) goto L35;
        r3 = R.id.img_brightness;
        ImageView r8 = (ImageView) ViewBindings.findChildViewById(r20, r3);
        if (r8 == null) goto L35;
        r3 = R.id.img_brightness_indicator;
        ImageView r9 = (ImageView) ViewBindings.findChildViewById(r20, r3);
        if (r9 == null) goto L35;
        r3 = R.id.img_brightness_thumb;
        ImageView r10 = (ImageView) ViewBindings.findChildViewById(r20, r3);
        if (r10 == null) goto L35;
        r3 = R.id.img_left_indicator;
        ImageView r11 = (ImageView) ViewBindings.findChildViewById(r20, r3);
        if (r11 == null) goto L35;
        r3 = R.id.img_progress_indicator;
        ImageView r12 = (ImageView) ViewBindings.findChildViewById(r20, r3);
        if (r12 == null) goto L35;
        r3 = R.id.img_progress_loop;
        ImageView r13 = (ImageView) ViewBindings.findChildViewById(r20, r3);
        if (r13 == null) goto L35;
        r3 = R.id.img_progress_thumb;
        ImageView r14 = (ImageView) ViewBindings.findChildViewById(r20, r3);
        if (r14 == null) goto L35;
        r3 = R.id.img_right_indicator;
        ImageView r15 = (ImageView) ViewBindings.findChildViewById(r20, r3);
        if (r15 == null) goto L35;
        r3 = R.id.img_volume;
        ImageView r16 = (ImageView) ViewBindings.findChildViewById(r20, r3);
        if (r16 == null) goto L35;
        r3 = R.id.img_volume_indicator;
        ImageView r17 = (ImageView) ViewBindings.findChildViewById(r20, r3);
        if (r17 == null) goto L35;
        r3 = R.id.img_volume_loop;
        ImageView r18 = (ImageView) ViewBindings.findChildViewById(r20, r3);
        if (r18 == null) goto L35;
        r3 = R.id.tv_seek_progress;
        TextView r19 = (TextView) ViewBindings.findChildViewById(r20, r3);
        if (r19 == null) goto L35;
        return new TutorialPageBinding((ConstraintLayout) r20, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    L35:
        throw new NullPointerException("Missing required view with ID: ".concat(r20.getResources().getResourceName(r3)));
    }

    public static TutorialPageBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static TutorialPageBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.tutorial_page, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ConstraintLayout b() {
        return this.f29472a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
