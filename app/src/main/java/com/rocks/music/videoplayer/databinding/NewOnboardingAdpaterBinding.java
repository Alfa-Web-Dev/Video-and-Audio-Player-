package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public final class NewOnboardingAdpaterBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f70497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f70498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f70499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f70500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f70501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f70502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f70503g;

    private NewOnboardingAdpaterBinding(ConstraintLayout r3, View r4, ImageView r5, ConstraintLayout r6, View r7, TextView r8, TextView r9) {
        this.f70497a = r3;
        this.f70498b = r4;
        this.f70499c = r5;
        this.f70500d = r6;
        this.f70501e = r7;
        this.f70502f = r8;
        this.f70503g = r9;
    }

    public static NewOnboardingAdpaterBinding a(View r9) {
        int r3 = R.id.divider;
        View r4 = ViewBindings.findChildViewById(r9, r3);
        if (r4 == null) goto L17;
        r3 = R.id.ivHdr;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r9, r3);
        if (r5 == null) goto L17;
        r3 = R.id.rootCard;
        ConstraintLayout r6 = (ConstraintLayout) ViewBindings.findChildViewById(r9, r3);
        if (r6 == null) goto L17;
        r3 = R.id.titleUnderline;
        View r7 = ViewBindings.findChildViewById(r9, r3);
        if (r7 == null) goto L17;
        r3 = R.id.tvDesc;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r9, r3);
        if (r8 == null) goto L17;
        r3 = R.id.tvTitle;
        TextView r10 = (TextView) ViewBindings.findChildViewById(r9, r3);
        if (r10 == null) goto L17;
        return new NewOnboardingAdpaterBinding((ConstraintLayout) r9, r4, r5, r6, r7, r8, r10);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r3)));
    }

    public static NewOnboardingAdpaterBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.new_onboarding_adpater, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ConstraintLayout b() {
        return this.f70497a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
