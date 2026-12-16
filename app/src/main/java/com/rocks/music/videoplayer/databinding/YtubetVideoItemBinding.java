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
import com.rocks.music.videoplayer.NonScrollImageView;
import com.rocks.music.videoplayer.R;
import com.rocks.themelibrary.CustomRelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class YtubetVideoItemBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CustomRelativeLayout f71109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f71110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f71111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CardView f71112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f71113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f71114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final NonScrollImageView f71115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageView f71116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CustomRelativeLayout f71117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageView f71118j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ImageView f71119k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextView f71120l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ViewsCardBinding f71121m;

    private YtubetVideoItemBinding(CustomRelativeLayout r3, LinearLayout r4, TextView r5, CardView r6, TextView r7, ImageView r8, NonScrollImageView r9, ImageView r10, CustomRelativeLayout r11, ImageView r12, ImageView r13, TextView r14, ViewsCardBinding r15) {
        this.f71109a = r3;
        this.f71110b = r4;
        this.f71111c = r5;
        this.f71112d = r6;
        this.f71113e = r7;
        this.f71114f = r8;
        this.f71115g = r9;
        this.f71116h = r10;
        this.f71117i = r11;
        this.f71118j = r12;
        this.f71119k = r13;
        this.f71120l = r14;
        this.f71121m = r15;
    }

    public static YtubetVideoItemBinding a(View r17) {
        int r3 = R.id.abc;
        LinearLayout r5 = (LinearLayout) ViewBindings.findChildViewById(r17, r3);
        if (r5 == null) goto L29;
        r3 = R.id.byfileSize;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r17, r3);
        if (r6 == null) goto L29;
        r3 = R.id.card_view;
        CardView r7 = (CardView) ViewBindings.findChildViewById(r17, r3);
        if (r7 == null) goto L29;
        r3 = R.id.duration;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r17, r3);
        if (r8 == null) goto L29;
        r3 = R.id.fav_icon;
        ImageView r9 = (ImageView) ViewBindings.findChildViewById(r17, r3);
        if (r9 == null) goto L29;
        r3 = R.id.menu;
        NonScrollImageView r10 = (NonScrollImageView) ViewBindings.findChildViewById(r17, r3);
        if (r10 == null) goto L29;
        r3 = R.id.play_icon;
        ImageView r11 = (ImageView) ViewBindings.findChildViewById(r17, r3);
        if (r11 == null) goto L29;
        r3 = R.id.relativeLayout;
        CustomRelativeLayout r12 = (CustomRelativeLayout) ViewBindings.findChildViewById(r17, r3);
        if (r12 == null) goto L29;
        r3 = R.id.share;
        ImageView r13 = (ImageView) ViewBindings.findChildViewById(r17, r3);
        if (r13 == null) goto L29;
        r3 = R.id.thumbnailimageView1;
        ImageView r14 = (ImageView) ViewBindings.findChildViewById(r17, r3);
        if (r14 == null) goto L29;
        r3 = R.id.title;
        TextView r15 = (TextView) ViewBindings.findChildViewById(r17, r3);
        if (r15 == null) goto L29;
        r3 = R.id.views_layout;
        View r4 = ViewBindings.findChildViewById(r17, r3);
        if (r4 == null) goto L29;
        CustomRelativeLayout r16 = (CustomRelativeLayout) r17;
        return new YtubetVideoItemBinding(r16, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, ViewsCardBinding.a(r4));
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r3)));
    }

    public static YtubetVideoItemBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.ytubet_video_item, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public CustomRelativeLayout b() {
        return this.f71109a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
