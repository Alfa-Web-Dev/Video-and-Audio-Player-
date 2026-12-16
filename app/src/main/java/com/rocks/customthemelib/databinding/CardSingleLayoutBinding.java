package com.rocks.customthemelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.customthemelib.R;

/* JADX INFO: loaded from: classes5.dex */
public final class CardSingleLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FrameLayout f60707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f60708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f60709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f60710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f60711e;

    private CardSingleLayoutBinding(FrameLayout r3, ImageView r4, ImageView r5, ImageView r6, FrameLayout r7) {
        this.f60707a = r3;
        this.f60708b = r4;
        this.f60709c = r5;
        this.f60710d = r6;
        this.f60711e = r7;
    }

    public static CardSingleLayoutBinding a(View r8) {
        int r3 = R.id.crown;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r8, r3);
        if (r4 == null) goto L11;
        r3 = R.id.imageView1;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r8, r3);
        if (r5 == null) goto L11;
        r3 = R.id.selected_dot;
        ImageView r6 = (ImageView) ViewBindings.findChildViewById(r8, r3);
        if (r6 == null) goto L11;
        FrameLayout r7 = (FrameLayout) r8;
        return new CardSingleLayoutBinding(r7, r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r3)));
    }

    public static CardSingleLayoutBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.card_single_layout, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public FrameLayout b() {
        return this.f60707a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
