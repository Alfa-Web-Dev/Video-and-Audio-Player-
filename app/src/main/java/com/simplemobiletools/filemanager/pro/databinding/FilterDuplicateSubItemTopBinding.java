package com.simplemobiletools.filemanager.pro.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.ui.CheckView;
import com.simplemobiletools.filemanager.pro.R;

/* JADX INFO: loaded from: classes6.dex */
public final class FilterDuplicateSubItemTopBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f79025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f79026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f79027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f79028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CheckView f79029e;

    private FilterDuplicateSubItemTopBinding(LinearLayout r3, ImageView r4, TextView r5, TextView r6, CheckView r7) {
        this.f79025a = r3;
        this.f79026b = r4;
        this.f79027c = r5;
        this.f79028d = r6;
        this.f79029e = r7;
    }

    public static FilterDuplicateSubItemTopBinding a(View r8) {
        int r3 = R.id.duplicate_sub_item_top_image;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r8, r3);
        if (r4 == null) goto L13;
        r3 = R.id.duplicate_sub_item_top_name;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r5 == null) goto L13;
        r3 = R.id.duplicate_sub_item_top_size;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r6 == null) goto L13;
        r3 = R.id.select_sub_item_top;
        CheckView r7 = (CheckView) ViewBindings.findChildViewById(r8, r3);
        if (r7 == null) goto L13;
        return new FilterDuplicateSubItemTopBinding((LinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r3)));
    }

    public static FilterDuplicateSubItemTopBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.filter_duplicate_sub_item_top, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f79025a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
