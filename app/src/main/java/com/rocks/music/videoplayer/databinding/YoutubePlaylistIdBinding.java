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
public final class YoutubePlaylistIdBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f71056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CardView f71057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CustomRelativeLayout f71058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f71059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f71060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f71061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f71062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CustomRelativeLayout f71063h;

    private YoutubePlaylistIdBinding(CustomRelativeLayout r3, CardView r4, CustomRelativeLayout r5, LinearLayout r6, ImageView r7, TextView r8, TextView r9, CustomRelativeLayout r10) {
        this.f71056a = r3;
        this.f71057b = r4;
        this.f71058c = r5;
        this.f71059d = r6;
        this.f71060e = r7;
        this.f71061f = r8;
        this.f71062g = r9;
        this.f71063h = r10;
    }

    public static YoutubePlaylistIdBinding a(View r11) {
        int r3 = R.id.card_view;
        CardView r4 = (CardView) ViewBindings.findChildViewById(r11, r3);
        if (r4 == null) goto L19;
        r3 = R.id.relativeLayout;
        CustomRelativeLayout r5 = (CustomRelativeLayout) ViewBindings.findChildViewById(r11, r3);
        if (r5 == null) goto L19;
        r3 = R.id.textholder;
        LinearLayout r6 = (LinearLayout) ViewBindings.findChildViewById(r11, r3);
        if (r6 == null) goto L19;
        r3 = R.id.thumbnailimageView1;
        ImageView r7 = (ImageView) ViewBindings.findChildViewById(r11, r3);
        if (r7 == null) goto L19;
        r3 = R.id.title;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r11, r3);
        if (r8 == null) goto L19;
        r3 = R.id.videoCount;
        TextView r9 = (TextView) ViewBindings.findChildViewById(r11, r3);
        if (r9 == null) goto L19;
        r3 = R.id.viewforground;
        CustomRelativeLayout r10 = (CustomRelativeLayout) ViewBindings.findChildViewById(r11, r3);
        if (r10 == null) goto L19;
        return new YoutubePlaylistIdBinding((CustomRelativeLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r3)));
    }

    public static YoutubePlaylistIdBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.youtube_playlist_id, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f71056a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
