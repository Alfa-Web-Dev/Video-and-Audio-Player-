package com.simplemobiletools.filemanager.pro.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.CustomRelativeLayout;
import com.rocks.themelibrary.ui.CheckView;
import com.simplemobiletools.filemanager.pro.R;

/* JADX INFO: loaded from: classes6.dex */
public final class LayoutBottomsheetFilterDuplicateBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f79060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CheckView f79061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f79062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f79063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f79064e;

    private LayoutBottomsheetFilterDuplicateBinding(CustomRelativeLayout r3, CheckView r4, TextView r5, TextView r6, ImageView r7) {
        this.f79060a = r3;
        this.f79061b = r4;
        this.f79062c = r5;
        this.f79063d = r6;
        this.f79064e = r7;
    }

    public static LayoutBottomsheetFilterDuplicateBinding a(View r8) {
        int r3 = R.id.duplicate_checkbox;
        CheckView r4 = (CheckView) ViewBindings.findChildViewById(r8, r3);
        if (r4 == null) goto L13;
        r3 = R.id.duplicate_name;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r5 == null) goto L13;
        r3 = R.id.duplicate_path;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r6 == null) goto L13;
        r3 = R.id.image_duplicate;
        ImageView r7 = (ImageView) ViewBindings.findChildViewById(r8, r3);
        if (r7 == null) goto L13;
        return new LayoutBottomsheetFilterDuplicateBinding((CustomRelativeLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r3)));
    }

    public static LayoutBottomsheetFilterDuplicateBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.layout_bottomsheet_filter_duplicate, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f79060a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
