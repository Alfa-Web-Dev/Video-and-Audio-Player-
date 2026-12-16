package com.example.asd_cleaner.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.asd_cleaner.R;
import com.example.asd_cleaner.cleaner.data.RoundCornerImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemMediaGridBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f27476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CheckBox f27477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RoundCornerImageView f27478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f27479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f27480e;

    private ItemMediaGridBinding(ConstraintLayout r3, CheckBox r4, RoundCornerImageView r5, ImageView r6, TextView r7) {
        this.f27476a = r3;
        this.f27477b = r4;
        this.f27478c = r5;
        this.f27479d = r6;
        this.f27480e = r7;
    }

    public static ItemMediaGridBinding a(View r8) {
        int r3 = R.id.checkbox;
        CheckBox r4 = (CheckBox) ViewBindings.findChildViewById(r8, r3);
        if (r4 == null) goto L13;
        r3 = R.id.itemImg;
        RoundCornerImageView r5 = (RoundCornerImageView) ViewBindings.findChildViewById(r8, r3);
        if (r5 == null) goto L13;
        r3 = R.id.playIcon;
        ImageView r6 = (ImageView) ViewBindings.findChildViewById(r8, r3);
        if (r6 == null) goto L13;
        r3 = R.id.tvDuration;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r7 == null) goto L13;
        return new ItemMediaGridBinding((ConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r3)));
    }

    public static ItemMediaGridBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.item_media_grid, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ConstraintLayout b() {
        return this.f27476a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
