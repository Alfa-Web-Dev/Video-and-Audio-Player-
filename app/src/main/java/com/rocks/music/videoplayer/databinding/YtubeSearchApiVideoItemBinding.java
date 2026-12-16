package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;
import com.rocks.themelibrary.CustomRelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class YtubeSearchApiVideoItemBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f71094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CardView f71095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f71096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f71097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f71098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f71099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f71100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageView f71101h;

    private YtubeSearchApiVideoItemBinding(CustomRelativeLayout r3, CardView r4, TextView r5, ImageView r6, LinearLayout r7, ImageView r8, TextView r9, ImageView r10) {
        this.f71094a = r3;
        this.f71095b = r4;
        this.f71096c = r5;
        this.f71097d = r6;
        this.f71098e = r7;
        this.f71099f = r8;
        this.f71100g = r9;
        this.f71101h = r10;
    }

    public static YtubeSearchApiVideoItemBinding a(View r11) {
        int r3 = R.id.card_view;
        CardView r4 = (CardView) ViewBindings.findChildViewById(r11, r3);
        if (r4 == null) goto L19;
        r3 = R.id.channel;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r11, r3);
        if (r5 == null) goto L19;
        r3 = R.id.fav_icon;
        ImageView r6 = (ImageView) ViewBindings.findChildViewById(r11, r3);
        if (r6 == null) goto L19;
        r3 = R.id.icon_holder;
        LinearLayout r7 = (LinearLayout) ViewBindings.findChildViewById(r11, r3);
        if (r7 == null) goto L19;
        r3 = R.id.share;
        ImageView r8 = (ImageView) ViewBindings.findChildViewById(r11, r3);
        if (r8 == null) goto L19;
        r3 = R.id.title;
        TextView r9 = (TextView) ViewBindings.findChildViewById(r11, r3);
        if (r9 == null) goto L19;
        r3 = R.id.videoThumbNail;
        ImageView r10 = (ImageView) ViewBindings.findChildViewById(r11, r3);
        if (r10 == null) goto L19;
        return new YtubeSearchApiVideoItemBinding((CustomRelativeLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r3)));
    }

    public static YtubeSearchApiVideoItemBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.ytube_search_api_video_item, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f71094a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
