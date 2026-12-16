package com.simplemobiletools.commons.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.simplemobiletools.commons.R;

/* JADX INFO: loaded from: classes6.dex */
public final class FolderItemViewBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FrameLayout f78650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f78651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f78652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f78653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f78654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ProgressBar f78655f;

    private FolderItemViewBinding(FrameLayout r3, ImageView r4, FrameLayout r5, TextView r6, TextView r7, ProgressBar r8) {
        this.f78650a = r3;
        this.f78651b = r4;
        this.f78652c = r5;
        this.f78653d = r6;
        this.f78654e = r7;
        this.f78655f = r8;
    }

    public static FolderItemViewBinding a(View r9) {
        int r3 = R.id.folder_icon;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r9, r3);
        if (r4 == null) goto L13;
        FrameLayout r5 = (FrameLayout) r9;
        r3 = R.id.folder_name;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r9, r3);
        if (r6 == null) goto L13;
        r3 = R.id.folder_size;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r9, r3);
        if (r7 == null) goto L13;
        r3 = R.id.usedMemoryProgress;
        ProgressBar r8 = (ProgressBar) ViewBindings.findChildViewById(r9, r3);
        if (r8 == null) goto L13;
        return new FolderItemViewBinding(r5, r4, r5, r6, r7, r8);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r3)));
    }

    public static FolderItemViewBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.folder_item_view, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public FrameLayout b() {
        return this.f78650a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
