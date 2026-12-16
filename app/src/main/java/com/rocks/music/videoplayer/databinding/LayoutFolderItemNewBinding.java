package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;
import com.rocks.themelibrary.CustomRelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class LayoutFolderItemNewBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f70319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f70320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f70321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f70322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f70323e;

    private LayoutFolderItemNewBinding(CustomRelativeLayout r3, TextView r4, ImageView r5, TextView r6, TextView r7) {
        this.f70319a = r3;
        this.f70320b = r4;
        this.f70321c = r5;
        this.f70322d = r6;
        this.f70323e = r7;
    }

    public static LayoutFolderItemNewBinding a(View r8) {
        int r3 = R.id.folder_title;
        TextView r4 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r4 == null) goto L13;
        r3 = R.id.img_folder_icon;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r8, r3);
        if (r5 == null) goto L13;
        r3 = R.id.tv_new_tag;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r6 == null) goto L13;
        r3 = R.id.video_count;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r7 == null) goto L13;
        return new LayoutFolderItemNewBinding((CustomRelativeLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r3)));
    }

    public static LayoutFolderItemNewBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.layout_folder_item_new, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f70319a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
