package com.simplemobiletools.commons.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.CustomRelativeLayout;
import com.simplemobiletools.commons.R;
import com.simplemobiletools.commons.views.MyTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class FilepickerListItemBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f78644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MyTextView f78645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CustomRelativeLayout f78646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f78647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MyTextView f78648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CustomRelativeLayout f78649f;

    private FilepickerListItemBinding(CustomRelativeLayout r3, MyTextView r4, CustomRelativeLayout r5, ImageView r6, MyTextView r7, CustomRelativeLayout r8) {
        this.f78644a = r3;
        this.f78645b = r4;
        this.f78646c = r5;
        this.f78647d = r6;
        this.f78648e = r7;
        this.f78649f = r8;
    }

    public static FilepickerListItemBinding a(View r9) {
        int r3 = R.id.list_item_details;
        MyTextView r4 = (MyTextView) ViewBindings.findChildViewById(r9, r3);
        if (r4 == null) goto L13;
        CustomRelativeLayout r5 = (CustomRelativeLayout) r9;
        r3 = R.id.list_item_icon;
        ImageView r6 = (ImageView) ViewBindings.findChildViewById(r9, r3);
        if (r6 == null) goto L13;
        r3 = R.id.list_item_name;
        MyTextView r7 = (MyTextView) ViewBindings.findChildViewById(r9, r3);
        if (r7 == null) goto L13;
        r3 = R.id.list_item_text_holder;
        CustomRelativeLayout r8 = (CustomRelativeLayout) ViewBindings.findChildViewById(r9, r3);
        if (r8 == null) goto L13;
        return new FilepickerListItemBinding(r5, r4, r5, r6, r7, r8);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r3)));
    }

    public static FilepickerListItemBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.filepicker_list_item, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f78644a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
