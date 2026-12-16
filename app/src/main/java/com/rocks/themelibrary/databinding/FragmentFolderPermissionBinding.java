package com.rocks.themelibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class FragmentFolderPermissionBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f75605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f75606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f75607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f75608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f75609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConstraintLayout f75610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f75611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f75612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f75613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageView f75614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ImageView f75615k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f75616l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ImageView f75617m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TextView f75618n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TextView f75619o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final TextView f75620p;

    private FragmentFolderPermissionBinding(ConstraintLayout r3, ConstraintLayout r4, TextView r5, ImageView r6, TextView r7, ConstraintLayout r8, TextView r9, TextView r10, TextView r11, ImageView r12, ImageView r13, View r14, ImageView r15, TextView r16, TextView r17, TextView r18) {
        this.f75605a = r3;
        this.f75606b = r4;
        this.f75607c = r5;
        this.f75608d = r6;
        this.f75609e = r7;
        this.f75610f = r8;
        this.f75611g = r9;
        this.f75612h = r10;
        this.f75613i = r11;
        this.f75614j = r12;
        this.f75615k = r13;
        this.f75616l = r14;
        this.f75617m = r15;
        this.f75618n = r16;
        this.f75619o = r17;
        this.f75620p = r18;
    }

    public static FragmentFolderPermissionBinding a(View r17) {
        ConstraintLayout r3 = (ConstraintLayout) r17;
        int r4 = R.id.allow;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r17, r4);
        if (r5 == null) goto L33;
        r4 = R.id.bigImg;
        ImageView r6 = (ImageView) ViewBindings.findChildViewById(r17, r4);
        if (r6 == null) goto L33;
        r4 = R.id.bigTitle;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r17, r4);
        if (r7 == null) goto L33;
        r4 = R.id.card1;
        ConstraintLayout r8 = (ConstraintLayout) ViewBindings.findChildViewById(r17, r4);
        if (r8 == null) goto L33;
        r4 = R.id.card1Image2;
        TextView r9 = (TextView) ViewBindings.findChildViewById(r17, r4);
        if (r9 == null) goto L33;
        r4 = R.id.card1Title;
        TextView r10 = (TextView) ViewBindings.findChildViewById(r17, r4);
        if (r10 == null) goto L33;
        r4 = R.id.card1Title2;
        TextView r11 = (TextView) ViewBindings.findChildViewById(r17, r4);
        if (r11 == null) goto L33;
        r4 = R.id.cardImg;
        ImageView r12 = (ImageView) ViewBindings.findChildViewById(r17, r4);
        if (r12 == null) goto L33;
        r4 = R.id.cardImg2;
        ImageView r13 = (ImageView) ViewBindings.findChildViewById(r17, r4);
        if (r13 == null) goto L33;
        r4 = R.id.divider;
        View r14 = ViewBindings.findChildViewById(r17, r4);
        if (r14 == null) goto L33;
        r4 = R.id.info;
        ImageView r15 = (ImageView) ViewBindings.findChildViewById(r17, r4);
        if (r15 == null) goto L33;
        r4 = R.id.subtitle;
        TextView r16 = (TextView) ViewBindings.findChildViewById(r17, r4);
        if (r16 == null) goto L33;
        r4 = R.id.title;
        TextView r18 = (TextView) ViewBindings.findChildViewById(r17, r4);
        if (r18 == null) goto L33;
        r4 = R.id.whyAccess;
        TextView r19 = (TextView) ViewBindings.findChildViewById(r17, r4);
        if (r19 == null) goto L33;
        return new FragmentFolderPermissionBinding(r3, r3, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r18, r19);
    L33:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r4)));
    }

    public static FragmentFolderPermissionBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static FragmentFolderPermissionBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.fragment_folder_permission, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ConstraintLayout b() {
        return this.f75605a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
