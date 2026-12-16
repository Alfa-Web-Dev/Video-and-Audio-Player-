package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;
import com.rocks.music.ytube.RoundCornerImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class ItemTrendingNowCardBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f70300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RoundCornerImageView f70301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f70302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f70303d;

    private ItemTrendingNowCardBinding(LinearLayout r3, RoundCornerImageView r4, TextView r5, TextView r6) {
        this.f70300a = r3;
        this.f70301b = r4;
        this.f70302c = r5;
        this.f70303d = r6;
    }

    public static ItemTrendingNowCardBinding a(View r4) {
        int r3 = R.id.item_image;
        RoundCornerImageView r5 = (RoundCornerImageView) ViewBindings.findChildViewById(r4, r3);
        if (r5 == null) goto L11;
        r3 = R.id.item_name;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r4, r3);
        if (r6 == null) goto L11;
        r3 = R.id.trending_label;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r4, r3);
        if (r7 == null) goto L11;
        return new ItemTrendingNowCardBinding((LinearLayout) r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r3)));
    }

    public static ItemTrendingNowCardBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.item_trending_now_card, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f70300a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
