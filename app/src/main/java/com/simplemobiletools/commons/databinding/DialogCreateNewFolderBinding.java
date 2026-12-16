package com.simplemobiletools.commons.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.simplemobiletools.commons.R;
import com.simplemobiletools.commons.views.MyEditText;
import com.simplemobiletools.commons.views.MyTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class DialogCreateNewFolderBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f78602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f78603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MyEditText f78604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MyTextView f78605d;

    private DialogCreateNewFolderBinding(LinearLayout r3, LinearLayout r4, MyEditText r5, MyTextView r6) {
        this.f78602a = r3;
        this.f78603b = r4;
        this.f78604c = r5;
        this.f78605d = r6;
    }

    public static DialogCreateNewFolderBinding a(View r4) {
        LinearLayout r3 = (LinearLayout) r4;
        int r5 = R.id.folder_name;
        MyEditText r6 = (MyEditText) ViewBindings.findChildViewById(r4, r5);
        if (r6 == null) goto L9;
        r5 = R.id.folder_path;
        MyTextView r7 = (MyTextView) ViewBindings.findChildViewById(r4, r5);
        if (r7 == null) goto L9;
        return new DialogCreateNewFolderBinding(r3, r3, r6, r7);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r5)));
    }

    public static DialogCreateNewFolderBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static DialogCreateNewFolderBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.dialog_create_new_folder, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f78602a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
