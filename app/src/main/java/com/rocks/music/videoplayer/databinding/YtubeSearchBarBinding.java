package com.rocks.music.videoplayer.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public final class YtubeSearchBarBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f71102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f71103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f71104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f71105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f71106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f71107f;

    private YtubeSearchBarBinding(ConstraintLayout r3, ImageView r4, ImageView r5, ConstraintLayout r6, TextView r7, TextView r8) {
        this.f71102a = r3;
        this.f71103b = r4;
        this.f71104c = r5;
        this.f71105d = r6;
        this.f71106e = r7;
        this.f71107f = r8;
    }

    public static YtubeSearchBarBinding a(View r9) {
        int r3 = R.id.img_go;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r9, r3);
        if (r4 == null) goto L13;
        r3 = R.id.img_ytube;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r9, r3);
        if (r5 == null) goto L13;
        ConstraintLayout r6 = (ConstraintLayout) r9;
        r3 = R.id.tv_ytube_seach_query;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r9, r3);
        if (r7 == null) goto L13;
        r3 = R.id.yt_search_title_hint;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r9, r3);
        if (r8 == null) goto L13;
        return new YtubeSearchBarBinding(r6, r4, r5, r6, r7, r8);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r3)));
    }

    public ConstraintLayout b() {
        return this.f71102a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
