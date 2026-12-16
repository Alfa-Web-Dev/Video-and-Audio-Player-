package com.example.asd_cleaner.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.example.asd_cleaner.R;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogCreateFolderBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f27399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f27400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f27401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EditText f27402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f27403e;

    private DialogCreateFolderBinding(LinearLayout r3, TextView r4, TextView r5, EditText r6, TextView r7) {
        this.f27399a = r3;
        this.f27400b = r4;
        this.f27401c = r5;
        this.f27402d = r6;
        this.f27403e = r7;
    }

    public static DialogCreateFolderBinding a(View r8) {
        int r3 = R.id.cancelButton;
        TextView r4 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r4 == null) goto L13;
        r3 = R.id.createButton;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r5 == null) goto L13;
        r3 = R.id.folderNameInput;
        EditText r6 = (EditText) ViewBindings.findChildViewById(r8, r3);
        if (r6 == null) goto L13;
        r3 = R.id.folderPathHint;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r7 == null) goto L13;
        return new DialogCreateFolderBinding((LinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r3)));
    }

    public static DialogCreateFolderBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static DialogCreateFolderBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.dialog_create_folder, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f27399a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
