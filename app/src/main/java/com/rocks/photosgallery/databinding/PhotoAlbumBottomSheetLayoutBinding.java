package com.rocks.photosgallery.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.photosgallery.R;
import com.rocks.themelibrary.ui.RoundCornerImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class PhotoAlbumBottomSheetLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f72498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatImageView f72499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f72500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f72501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f72502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f72503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinearLayout f72504g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearLayout f72505h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearLayout f72506i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RoundCornerImageView f72507j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f72508k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextView f72509l;

    private PhotoAlbumBottomSheetLayoutBinding(LinearLayout r3, AppCompatImageView r4, LinearLayout r5, LinearLayout r6, LinearLayout r7, LinearLayout r8, LinearLayout r9, LinearLayout r10, LinearLayout r11, RoundCornerImageView r12, TextView r13, TextView r14) {
        this.f72498a = r3;
        this.f72499b = r4;
        this.f72500c = r5;
        this.f72501d = r6;
        this.f72502e = r7;
        this.f72503f = r8;
        this.f72504g = r9;
        this.f72505h = r10;
        this.f72506i = r11;
        this.f72507j = r12;
        this.f72508k = r13;
        this.f72509l = r14;
    }

    public static PhotoAlbumBottomSheetLayoutBinding a(View r15) {
        int r3 = R.id.action_close;
        AppCompatImageView r4 = (AppCompatImageView) ViewBindings.findChildViewById(r15, r3);
        if (r4 == null) goto L27;
        r3 = R.id.action_delete;
        LinearLayout r5 = (LinearLayout) ViewBindings.findChildViewById(r15, r3);
        if (r5 == null) goto L27;
        r3 = R.id.action_detail;
        LinearLayout r6 = (LinearLayout) ViewBindings.findChildViewById(r15, r3);
        if (r6 == null) goto L27;
        r3 = R.id.action_duplicate;
        LinearLayout r7 = (LinearLayout) ViewBindings.findChildViewById(r15, r3);
        if (r7 == null) goto L27;
        r3 = R.id.action_lock;
        LinearLayout r8 = (LinearLayout) ViewBindings.findChildViewById(r15, r3);
        if (r8 == null) goto L27;
        r3 = R.id.action_play_all;
        LinearLayout r9 = (LinearLayout) ViewBindings.findChildViewById(r15, r3);
        if (r9 == null) goto L27;
        r3 = R.id.action_rename;
        LinearLayout r10 = (LinearLayout) ViewBindings.findChildViewById(r15, r3);
        if (r10 == null) goto L27;
        r3 = R.id.action_share_folder;
        LinearLayout r11 = (LinearLayout) ViewBindings.findChildViewById(r15, r3);
        if (r11 == null) goto L27;
        r3 = R.id.folder_icon_container;
        RoundCornerImageView r12 = (RoundCornerImageView) ViewBindings.findChildViewById(r15, r3);
        if (r12 == null) goto L27;
        r3 = R.id.folder_info;
        TextView r13 = (TextView) ViewBindings.findChildViewById(r15, r3);
        if (r13 == null) goto L27;
        r3 = R.id.folder_name;
        TextView r14 = (TextView) ViewBindings.findChildViewById(r15, r3);
        if (r14 == null) goto L27;
        return new PhotoAlbumBottomSheetLayoutBinding((LinearLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r3)));
    }

    public static PhotoAlbumBottomSheetLayoutBinding c(LayoutInflater r3) {
        return d(r3, null, false);
    }

    public static PhotoAlbumBottomSheetLayoutBinding d(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.photo_album_bottom_sheet_layout, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f72498a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
