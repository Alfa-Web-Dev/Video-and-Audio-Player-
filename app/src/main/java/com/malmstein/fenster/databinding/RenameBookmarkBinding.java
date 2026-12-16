package com.malmstein.fenster.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.malmstein.fenster.R;

/* JADX INFO: loaded from: classes5.dex */
public final class RenameBookmarkBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f50535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EditText f50536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f50537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f50538d;

    private RenameBookmarkBinding(LinearLayout r3, EditText r4, TextView r5, TextView r6) {
        this.f50535a = r3;
        this.f50536b = r4;
        this.f50537c = r5;
        this.f50538d = r6;
    }

    public static RenameBookmarkBinding a(View r4) {
        int r3 = R.id.edit_text_rename_bookmark;
        EditText r5 = (EditText) ViewBindings.findChildViewById(r4, r3);
        if (r5 == null) goto L11;
        r3 = R.id.negative_rename_bookmark;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r4, r3);
        if (r6 == null) goto L11;
        r3 = R.id.positive_rename_bookmark;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r4, r3);
        if (r7 == null) goto L11;
        return new RenameBookmarkBinding((LinearLayout) r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r3)));
    }

    public static RenameBookmarkBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static RenameBookmarkBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.rename_bookmark, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f50535a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
