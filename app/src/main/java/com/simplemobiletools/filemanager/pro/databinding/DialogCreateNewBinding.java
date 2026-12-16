package com.simplemobiletools.filemanager.pro.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.themelibrary.CustomRelativeLayout;
import com.simplemobiletools.filemanager.pro.R;

/* JADX INFO: loaded from: classes6.dex */
public final class DialogCreateNewBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f78974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CustomRelativeLayout f78975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EditText f78976c;

    private DialogCreateNewBinding(CustomRelativeLayout r3, CustomRelativeLayout r4, EditText r5) {
        this.f78974a = r3;
        this.f78975b = r4;
        this.f78976c = r5;
    }

    public static DialogCreateNewBinding a(View r3) {
        CustomRelativeLayout r4 = (CustomRelativeLayout) r3;
        int r5 = R.id.item_name;
        EditText r6 = (EditText) ViewBindings.findChildViewById(r3, r5);
        if (r6 == null) goto L7;
        return new DialogCreateNewBinding(r4, r4, r6);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r5)));
    }

    public static DialogCreateNewBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static DialogCreateNewBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.dialog_create_new, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f78974a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
