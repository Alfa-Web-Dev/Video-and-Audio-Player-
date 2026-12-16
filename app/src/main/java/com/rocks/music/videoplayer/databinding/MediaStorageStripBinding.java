package com.rocks.music.videoplayer.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;
import com.rocks.themelibrary.CustomRelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaStorageStripBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f70343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f70344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f70345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ProgressBar f70346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CustomRelativeLayout f70347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f70348f;

    private MediaStorageStripBinding(CustomRelativeLayout r3, ImageView r4, ImageView r5, ProgressBar r6, CustomRelativeLayout r7, TextView r8) {
        this.f70343a = r3;
        this.f70344b = r4;
        this.f70345c = r5;
        this.f70346d = r6;
        this.f70347e = r7;
        this.f70348f = r8;
    }

    public static MediaStorageStripBinding a(View r9) {
        int r3 = R.id.img_arrow;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r9, r3);
        if (r4 == null) goto L13;
        r3 = R.id.img_media_storage;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r9, r3);
        if (r5 == null) goto L13;
        r3 = R.id.progress_media_storage;
        ProgressBar r6 = (ProgressBar) ViewBindings.findChildViewById(r9, r3);
        if (r6 == null) goto L13;
        CustomRelativeLayout r7 = (CustomRelativeLayout) r9;
        r3 = R.id.tv_memory_size;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r9, r3);
        if (r8 == null) goto L13;
        return new MediaStorageStripBinding(r7, r4, r5, r6, r7, r8);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r3)));
    }

    public CustomRelativeLayout b() {
        return this.f70343a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
