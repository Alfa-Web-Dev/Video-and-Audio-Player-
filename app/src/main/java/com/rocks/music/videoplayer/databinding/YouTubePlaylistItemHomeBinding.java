package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;
import com.rocks.themelibrary.CustomRelativeLayout;
import com.rocks.themelibrary.ui.RoundCornerImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class YouTubePlaylistItemHomeBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f71039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f71040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RoundCornerImageView f71041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f71042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f71043e;

    private YouTubePlaylistItemHomeBinding(CustomRelativeLayout r3, FrameLayout r4, RoundCornerImageView r5, TextView r6, TextView r7) {
        this.f71039a = r3;
        this.f71040b = r4;
        this.f71041c = r5;
        this.f71042d = r6;
        this.f71043e = r7;
    }

    public static YouTubePlaylistItemHomeBinding a(View r8) {
        int r3 = R.id.image_container;
        FrameLayout r4 = (FrameLayout) ViewBindings.findChildViewById(r8, r3);
        if (r4 == null) goto L13;
        r3 = R.id.playlist_image;
        RoundCornerImageView r5 = (RoundCornerImageView) ViewBindings.findChildViewById(r8, r3);
        if (r5 == null) goto L13;
        r3 = R.id.playlist_title;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r6 == null) goto L13;
        r3 = R.id.video_count_label;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r7 == null) goto L13;
        return new YouTubePlaylistItemHomeBinding((CustomRelativeLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r3)));
    }

    public static YouTubePlaylistItemHomeBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.you_tube_playlist_item_home, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f71039a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
