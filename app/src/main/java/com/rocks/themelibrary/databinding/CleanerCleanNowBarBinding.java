package com.rocks.themelibrary.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class CleanerCleanNowBarBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f75540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f75541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f75542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f75543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f75544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f75545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f75546g;

    private CleanerCleanNowBarBinding(LinearLayout r3, ImageView r4, LinearLayout r5, TextView r6, TextView r7, LinearLayout r8, TextView r9) {
        this.f75540a = r3;
        this.f75541b = r4;
        this.f75542c = r5;
        this.f75543d = r6;
        this.f75544e = r7;
        this.f75545f = r8;
        this.f75546g = r9;
    }

    public static CleanerCleanNowBarBinding a(View r10) {
        int r3 = R.id.btn_clean_deselect;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r10, r3);
        if (r4 == null) goto L15;
        r3 = R.id.btn_clean_now;
        LinearLayout r5 = (LinearLayout) ViewBindings.findChildViewById(r10, r3);
        if (r5 == null) goto L15;
        r3 = R.id.clean_bar_count;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r10, r3);
        if (r6 == null) goto L15;
        r3 = R.id.clean_bar_free;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r10, r3);
        if (r7 == null) goto L15;
        LinearLayout r8 = (LinearLayout) r10;
        r3 = R.id.txt_clean_now;
        TextView r9 = (TextView) ViewBindings.findChildViewById(r10, r3);
        if (r9 == null) goto L15;
        return new CleanerCleanNowBarBinding(r8, r4, r5, r6, r7, r8, r9);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r3)));
    }

    public LinearLayout b() {
        return this.f75540a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
