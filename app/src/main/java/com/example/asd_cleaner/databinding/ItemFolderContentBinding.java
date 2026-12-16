package com.example.asd_cleaner.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.asd_cleaner.R;
import com.example.asd_cleaner.cleaner.data.RoundCornerImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemFolderContentBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f27464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f27465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RoundCornerImageView f27466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f27467d;

    private ItemFolderContentBinding(ConstraintLayout r3, TextView r4, RoundCornerImageView r5, ImageView r6) {
        this.f27464a = r3;
        this.f27465b = r4;
        this.f27466c = r5;
        this.f27467d = r6;
    }

    public static ItemFolderContentBinding a(View r4) {
        int r3 = R.id.itemName;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r4, r3);
        if (r5 == null) goto L11;
        r3 = R.id.itemThumb;
        RoundCornerImageView r6 = (RoundCornerImageView) ViewBindings.findChildViewById(r4, r3);
        if (r6 == null) goto L11;
        r3 = R.id.playIcon;
        ImageView r7 = (ImageView) ViewBindings.findChildViewById(r4, r3);
        if (r7 == null) goto L11;
        return new ItemFolderContentBinding((ConstraintLayout) r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r3)));
    }

    public static ItemFolderContentBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.item_folder_content, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ConstraintLayout b() {
        return this.f27464a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
