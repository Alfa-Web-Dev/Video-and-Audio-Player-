package com.rocks.music.videoplayer.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewsCardBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RelativeLayout f71016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f71017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f71018c;

    private ViewsCardBinding(RelativeLayout r3, ImageView r4, TextView r5) {
        this.f71016a = r3;
        this.f71017b = r4;
        this.f71018c = r5;
    }

    public static ViewsCardBinding a(View r3) {
        int r4 = R.id.img_bread_crumb;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L9;
        r4 = R.id.tv_bread_title;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r3, r4);
        if (r6 == null) goto L9;
        return new ViewsCardBinding((RelativeLayout) r3, r5, r6);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public RelativeLayout b() {
        return this.f71016a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
