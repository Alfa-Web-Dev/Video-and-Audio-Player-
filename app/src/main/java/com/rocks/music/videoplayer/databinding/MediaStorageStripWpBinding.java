package com.rocks.music.videoplayer.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;
import com.rocks.themelibrary.CustomRelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaStorageStripWpBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f70349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f70350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f70351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f70352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f70353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ProgressBar f70354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConstraintLayout f70355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f70356h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CustomRelativeLayout f70357i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f70358j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f70359k;

    private MediaStorageStripWpBinding(CustomRelativeLayout r3, ImageView r4, ImageView r5, LinearLayout r6, TextView r7, ProgressBar r8, ConstraintLayout r9, TextView r10, CustomRelativeLayout r11, TextView r12, TextView r13) {
        this.f70349a = r3;
        this.f70350b = r4;
        this.f70351c = r5;
        this.f70352d = r6;
        this.f70353e = r7;
        this.f70354f = r8;
        this.f70355g = r9;
        this.f70356h = r10;
        this.f70357i = r11;
        this.f70358j = r12;
        this.f70359k = r13;
    }

    public static MediaStorageStripWpBinding a(View r14) {
        int r3 = R.id.img_arrow;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r14, r3);
        if (r4 == null) goto L23;
        r3 = R.id.img_media_storage;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r14, r3);
        if (r5 == null) goto L23;
        r3 = R.id.manageLayout;
        LinearLayout r6 = (LinearLayout) ViewBindings.findChildViewById(r14, r3);
        if (r6 == null) goto L23;
        r3 = R.id.manageStorage;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r7 == null) goto L23;
        r3 = R.id.progress_media_storage;
        ProgressBar r8 = (ProgressBar) ViewBindings.findChildViewById(r14, r3);
        if (r8 == null) goto L23;
        r3 = R.id.storageCard;
        ConstraintLayout r9 = (ConstraintLayout) ViewBindings.findChildViewById(r14, r3);
        if (r9 == null) goto L23;
        r3 = R.id.storageTitle;
        TextView r10 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r10 == null) goto L23;
        CustomRelativeLayout r11 = (CustomRelativeLayout) r14;
        r3 = R.id.tv_memory_size;
        TextView r12 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r12 == null) goto L23;
        r3 = R.id.tv_storage_percent;
        TextView r13 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r13 == null) goto L23;
        return new MediaStorageStripWpBinding(r11, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r3)));
    }

    public CustomRelativeLayout b() {
        return this.f70349a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
