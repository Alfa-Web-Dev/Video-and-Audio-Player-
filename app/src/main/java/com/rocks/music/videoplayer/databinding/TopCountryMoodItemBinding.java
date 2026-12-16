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
public final class TopCountryMoodItemBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f70955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RoundCornerImageView f70956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f70957c;

    private TopCountryMoodItemBinding(LinearLayout r3, RoundCornerImageView r4, TextView r5) {
        this.f70955a = r3;
        this.f70956b = r4;
        this.f70957c = r5;
    }

    public static TopCountryMoodItemBinding a(View r3) {
        int r4 = R.id.item_image;
        RoundCornerImageView r5 = (RoundCornerImageView) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L9;
        r4 = R.id.item_name;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r3, r4);
        if (r6 == null) goto L9;
        return new TopCountryMoodItemBinding((LinearLayout) r3, r5, r6);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public static TopCountryMoodItemBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.top_country_mood_item, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f70955a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
