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
public final class TopCountryItemBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f70949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RoundCornerImageView f70950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f70951c;

    private TopCountryItemBinding(LinearLayout r3, RoundCornerImageView r4, TextView r5) {
        this.f70949a = r3;
        this.f70950b = r4;
        this.f70951c = r5;
    }

    public static TopCountryItemBinding a(View r3) {
        int r4 = R.id.item_image;
        RoundCornerImageView r5 = (RoundCornerImageView) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L9;
        r4 = R.id.item_name;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r3, r4);
        if (r6 == null) goto L9;
        return new TopCountryItemBinding((LinearLayout) r3, r5, r6);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public static TopCountryItemBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.top_country_item, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f70949a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
