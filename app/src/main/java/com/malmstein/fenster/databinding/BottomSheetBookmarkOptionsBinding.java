package com.malmstein.fenster.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.malmstein.fenster.R;
import com.rocks.themelibrary.CustomRelativeLayout;

/* JADX INFO: loaded from: classes5.dex */
public final class BottomSheetBookmarkOptionsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f50476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f50477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f50478c;

    private BottomSheetBookmarkOptionsBinding(CustomRelativeLayout r3, TextView r4, TextView r5) {
        this.f50476a = r3;
        this.f50477b = r4;
        this.f50478c = r5;
    }

    public static BottomSheetBookmarkOptionsBinding a(View r3) {
        int r4 = R.id.tv_delete_bookmark;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L9;
        r4 = R.id.tv_rename_bookmark;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r3, r4);
        if (r6 == null) goto L9;
        return new BottomSheetBookmarkOptionsBinding((CustomRelativeLayout) r3, r5, r6);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public static BottomSheetBookmarkOptionsBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static BottomSheetBookmarkOptionsBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.bottom_sheet_bookmark_options, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f50476a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
