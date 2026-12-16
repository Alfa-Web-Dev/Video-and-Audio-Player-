package com.simplemobiletools.filemanager.pro.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.CustomRelativeLayout;
import com.simplemobiletools.commons.views.MyEditText;
import com.simplemobiletools.commons.views.MyTextView;
import com.simplemobiletools.filemanager.pro.R;

/* JADX INFO: loaded from: classes6.dex */
public final class DialogCompressAsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f78967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CustomRelativeLayout f78968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MyTextView f78969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MyEditText f78970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MyTextView f78971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MyTextView f78972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MyTextView f78973g;

    private DialogCompressAsBinding(CustomRelativeLayout r3, CustomRelativeLayout r4, MyTextView r5, MyEditText r6, MyTextView r7, MyTextView r8, MyTextView r9) {
        this.f78967a = r3;
        this.f78968b = r4;
        this.f78969c = r5;
        this.f78970d = r6;
        this.f78971e = r7;
        this.f78972f = r8;
        this.f78973g = r9;
    }

    public static DialogCompressAsBinding a(View r8) {
        CustomRelativeLayout r3 = (CustomRelativeLayout) r8;
        int r4 = R.id.file_extension;
        MyTextView r5 = (MyTextView) ViewBindings.findChildViewById(r8, r4);
        if (r5 == null) goto L15;
        r4 = R.id.file_name;
        MyEditText r6 = (MyEditText) ViewBindings.findChildViewById(r8, r4);
        if (r6 == null) goto L15;
        r4 = R.id.file_name_label;
        MyTextView r7 = (MyTextView) ViewBindings.findChildViewById(r8, r4);
        if (r7 == null) goto L15;
        r4 = R.id.file_path;
        MyTextView r9 = (MyTextView) ViewBindings.findChildViewById(r8, r4);
        if (r9 == null) goto L15;
        r4 = R.id.file_path_label;
        MyTextView r10 = (MyTextView) ViewBindings.findChildViewById(r8, r4);
        if (r10 == null) goto L15;
        return new DialogCompressAsBinding(r3, r3, r5, r6, r7, r9, r10);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r4)));
    }

    public static DialogCompressAsBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static DialogCompressAsBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.dialog_compress_as, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f78967a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
