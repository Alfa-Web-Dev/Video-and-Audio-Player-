package com.example.asd_cleaner.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.asd_cleaner.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemFolderNewBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f27468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f27469b;

    private ItemFolderNewBinding(ConstraintLayout r3, LinearLayout r4) {
        this.f27468a = r3;
        this.f27469b = r4;
    }

    public static ItemFolderNewBinding a(View r3) {
        int r4 = R.id.newFolderTile;
        LinearLayout r5 = (LinearLayout) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L7;
        return new ItemFolderNewBinding((ConstraintLayout) r3, r5);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public static ItemFolderNewBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.item_folder_new, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ConstraintLayout b() {
        return this.f27468a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
