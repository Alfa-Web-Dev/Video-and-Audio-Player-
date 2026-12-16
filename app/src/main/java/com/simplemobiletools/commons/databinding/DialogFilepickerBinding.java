package com.simplemobiletools.commons.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.CustomRelativeLayout;
import com.simplemobiletools.commons.R;
import com.simplemobiletools.commons.views.Breadcrumbs;
import com.simplemobiletools.commons.views.MyRecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final class DialogFilepickerBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f78615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Breadcrumbs f78616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CustomRelativeLayout f78617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f78618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f78619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f78620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CustomRelativeLayout f78621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MyRecyclerView f78622h;

    private DialogFilepickerBinding(CustomRelativeLayout r3, Breadcrumbs r4, CustomRelativeLayout r5, ImageView r6, ImageView r7, LinearLayout r8, CustomRelativeLayout r9, MyRecyclerView r10) {
        this.f78615a = r3;
        this.f78616b = r4;
        this.f78617c = r5;
        this.f78618d = r6;
        this.f78619e = r7;
        this.f78620f = r8;
        this.f78621g = r9;
        this.f78622h = r10;
    }

    public static DialogFilepickerBinding a(View r11) {
        int r3 = R.id.filepicker_breadcrumbs;
        Breadcrumbs r4 = (Breadcrumbs) ViewBindings.findChildViewById(r11, r3);
        if (r4 == null) goto L17;
        CustomRelativeLayout r5 = (CustomRelativeLayout) r11;
        r3 = R.id.filepicker_fab;
        ImageView r6 = (ImageView) ViewBindings.findChildViewById(r11, r3);
        if (r6 == null) goto L17;
        r3 = R.id.filepicker_fab_show_hidden;
        ImageView r7 = (ImageView) ViewBindings.findChildViewById(r11, r3);
        if (r7 == null) goto L17;
        r3 = R.id.filepicker_fabs_holder;
        LinearLayout r8 = (LinearLayout) ViewBindings.findChildViewById(r11, r3);
        if (r8 == null) goto L17;
        r3 = R.id.filepicker_files_holder;
        CustomRelativeLayout r9 = (CustomRelativeLayout) ViewBindings.findChildViewById(r11, r3);
        if (r9 == null) goto L17;
        r3 = R.id.filepicker_list;
        MyRecyclerView r10 = (MyRecyclerView) ViewBindings.findChildViewById(r11, r3);
        if (r10 == null) goto L17;
        return new DialogFilepickerBinding(r5, r4, r5, r6, r7, r8, r9, r10);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r3)));
    }

    public static DialogFilepickerBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static DialogFilepickerBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.dialog_filepicker, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f78615a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
