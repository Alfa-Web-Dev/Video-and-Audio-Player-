package com.rocks.customthemelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.customthemelib.R;

/* JADX INFO: loaded from: classes5.dex */
public final class RewaredAdDialogForFilterBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f60722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ProgressBar f60723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f60724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f60725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f60726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f60727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinearLayout f60728g;

    private RewaredAdDialogForFilterBinding(ConstraintLayout r3, ProgressBar r4, ImageView r5, TextView r6, TextView r7, LinearLayout r8, LinearLayout r9) {
        this.f60722a = r3;
        this.f60723b = r4;
        this.f60724c = r5;
        this.f60725d = r6;
        this.f60726e = r7;
        this.f60727f = r8;
        this.f60728g = r9;
    }

    public static RewaredAdDialogForFilterBinding a(View r10) {
        int r3 = R.id.ad_loader;
        ProgressBar r4 = (ProgressBar) ViewBindings.findChildViewById(r10, r3);
        if (r4 == null) goto L17;
        r3 = R.id.cancel;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r10, r3);
        if (r5 == null) goto L17;
        r3 = R.id.play_button;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r10, r3);
        if (r6 == null) goto L17;
        r3 = R.id.title;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r10, r3);
        if (r7 == null) goto L17;
        r3 = R.id.unlock_premium;
        LinearLayout r8 = (LinearLayout) ViewBindings.findChildViewById(r10, r3);
        if (r8 == null) goto L17;
        r3 = R.id.watch_ad;
        LinearLayout r9 = (LinearLayout) ViewBindings.findChildViewById(r10, r3);
        if (r9 == null) goto L17;
        return new RewaredAdDialogForFilterBinding((ConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r3)));
    }

    public static RewaredAdDialogForFilterBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static RewaredAdDialogForFilterBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.rewared_ad_dialog_for_filter, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ConstraintLayout b() {
        return this.f60722a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
