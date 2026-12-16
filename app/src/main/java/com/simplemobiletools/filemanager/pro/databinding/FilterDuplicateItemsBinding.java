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
public final class FilterDuplicateItemsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f79010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f79011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f79012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f79013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f79014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f79015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CheckView f79016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f79017h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CustomRelativeLayout f79018i;

    private FilterDuplicateItemsBinding(CustomRelativeLayout r3, TextView r4, ImageView r5, TextView r6, TextView r7, TextView r8, CheckView r9, TextView r10, CustomRelativeLayout r11) {
        this.f79010a = r3;
        this.f79011b = r4;
        this.f79012c = r5;
        this.f79013d = r6;
        this.f79014e = r7;
        this.f79015f = r8;
        this.f79016g = r9;
        this.f79017h = r10;
        this.f79018i = r11;
    }

    public static FilterDuplicateItemsBinding a(View r12) {
        int r3 = R.id.duplicate_item_count;
        TextView r4 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r4 == null) goto L21;
        r3 = R.id.duplicate_item_image;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r12, r3);
        if (r5 == null) goto L21;
        r3 = R.id.duplicate_item_name;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r6 == null) goto L21;
        r3 = R.id.duplicate_item_size;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r7 == null) goto L21;
        r3 = R.id.filetype;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r8 == null) goto L21;
        r3 = R.id.select_item;
        CheckView r9 = (CheckView) ViewBindings.findChildViewById(r12, r3);
        if (r9 == null) goto L21;
        r3 = R.id.viewall;
        TextView r10 = (TextView) ViewBindings.findChildViewById(r12, r3);
        if (r10 == null) goto L21;
        r3 = R.id.viewallCard;
        CustomRelativeLayout r11 = (CustomRelativeLayout) ViewBindings.findChildViewById(r12, r3);
        if (r11 == null) goto L21;
        return new FilterDuplicateItemsBinding((CustomRelativeLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r3)));
    }

    public static FilterDuplicateItemsBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.filter_duplicate_items, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f79010a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
