package com.rocks.music.videoplayer.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;
import com.rocks.themelibrary.CustomRelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class LayoutRetryBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f70332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f70333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f70334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CustomRelativeLayout f70335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f70336e;

    private LayoutRetryBinding(CustomRelativeLayout r3, TextView r4, TextView r5, CustomRelativeLayout r6, ImageView r7) {
        this.f70332a = r3;
        this.f70333b = r4;
        this.f70334c = r5;
        this.f70335d = r6;
        this.f70336e = r7;
    }

    public static LayoutRetryBinding a(View r8) {
        int r3 = R.id.btn_retry;
        TextView r4 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r4 == null) goto L11;
        r3 = R.id.message;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r5 == null) goto L11;
        CustomRelativeLayout r6 = (CustomRelativeLayout) r8;
        r3 = R.id.no_internet_image;
        ImageView r7 = (ImageView) ViewBindings.findChildViewById(r8, r3);
        if (r7 == null) goto L11;
        return new LayoutRetryBinding(r6, r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r3)));
    }

    public CustomRelativeLayout b() {
        return this.f70332a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
