package com.example.asd_cleaner.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.asd_cleaner.R;
import com.example.asd_cleaner.cleaner.data.RoundCornerImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemFolderPickBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f27470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f27471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f27472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RoundCornerImageView f27473d;

    private ItemFolderPickBinding(ConstraintLayout r3, TextView r4, TextView r5, RoundCornerImageView r6) {
        this.f27470a = r3;
        this.f27471b = r4;
        this.f27472c = r5;
        this.f27473d = r6;
    }

    public static ItemFolderPickBinding a(View r4) {
        int r3 = R.id.folderCount;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r4, r3);
        if (r5 == null) goto L11;
        r3 = R.id.folderName;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r4, r3);
        if (r6 == null) goto L11;
        r3 = R.id.folderThumb;
        RoundCornerImageView r7 = (RoundCornerImageView) ViewBindings.findChildViewById(r4, r3);
        if (r7 == null) goto L11;
        return new ItemFolderPickBinding((ConstraintLayout) r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r3)));
    }

    public static ItemFolderPickBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.item_folder_pick, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ConstraintLayout b() {
        return this.f27470a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
