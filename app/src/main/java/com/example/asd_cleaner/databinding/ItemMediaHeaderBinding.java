package com.example.asd_cleaner.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.asd_cleaner.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemMediaHeaderBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f27481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CheckBox f27482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f27483c;

    private ItemMediaHeaderBinding(LinearLayout r3, CheckBox r4, TextView r5) {
        this.f27481a = r3;
        this.f27482b = r4;
        this.f27483c = r5;
    }

    public static ItemMediaHeaderBinding a(View r3) {
        int r4 = R.id.headerCheckbox;
        CheckBox r5 = (CheckBox) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L9;
        r4 = R.id.headerTitle;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r3, r4);
        if (r6 == null) goto L9;
        return new ItemMediaHeaderBinding((LinearLayout) r3, r5, r6);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public static ItemMediaHeaderBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.item_media_header, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f27481a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
