package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public final class YoutubeHomeHeaderItemBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f71044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f71045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RecyclerView f71046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f71047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f71048e;

    private YoutubeHomeHeaderItemBinding(LinearLayout r3, LinearLayout r4, RecyclerView r5, TextView r6, LinearLayout r7) {
        this.f71044a = r3;
        this.f71045b = r4;
        this.f71046c = r5;
        this.f71047d = r6;
        this.f71048e = r7;
    }

    public static YoutubeHomeHeaderItemBinding a(View r8) {
        int r3 = R.id.header_text;
        LinearLayout r4 = (LinearLayout) ViewBindings.findChildViewById(r8, r3);
        if (r4 == null) goto L13;
        r3 = R.id.recyclerView;
        RecyclerView r5 = (RecyclerView) ViewBindings.findChildViewById(r8, r3);
        if (r5 == null) goto L13;
        r3 = R.id.textRp;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r8, r3);
        if (r6 == null) goto L13;
        r3 = R.id.viewallIv;
        LinearLayout r7 = (LinearLayout) ViewBindings.findChildViewById(r8, r3);
        if (r7 == null) goto L13;
        return new YoutubeHomeHeaderItemBinding((LinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r3)));
    }

    public static YoutubeHomeHeaderItemBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.youtube_home_header_item, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f71044a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
