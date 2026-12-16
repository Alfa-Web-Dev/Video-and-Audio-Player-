package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public final class LayoutFolderItemExpandedBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FrameLayout f70307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f70308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f70309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f70310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f70311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f70312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f70313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CardView f70314h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CardView f70315i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinearLayout f70316j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ImageView f70317k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ImageView f70318l;

    private LayoutFolderItemExpandedBinding(FrameLayout r3, ImageView r4, TextView r5, TextView r6, ImageView r7, TextView r8, TextView r9, CardView r10, CardView r11, LinearLayout r12, ImageView r13, ImageView r14) {
        this.f70307a = r3;
        this.f70308b = r4;
        this.f70309c = r5;
        this.f70310d = r6;
        this.f70311e = r7;
        this.f70312f = r8;
        this.f70313g = r9;
        this.f70314h = r10;
        this.f70315i = r11;
        this.f70316j = r12;
        this.f70317k = r13;
        this.f70318l = r14;
    }

    public static LayoutFolderItemExpandedBinding a(View r15) {
        int r3 = R.id.ch_exp_chevron;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r15, r3);
        if (r4 == null) goto L27;
        r3 = R.id.ch_exp_duration_1;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r15, r3);
        if (r5 == null) goto L27;
        r3 = R.id.ch_exp_duration_2;
        TextView r6 = (TextView) ViewBindings.findChildViewById(r15, r3);
        if (r6 == null) goto L27;
        r3 = R.id.ch_exp_folder_icon;
        ImageView r7 = (ImageView) ViewBindings.findChildViewById(r15, r3);
        if (r7 == null) goto L27;
        r3 = R.id.ch_exp_folder_subtitle;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r15, r3);
        if (r8 == null) goto L27;
        r3 = R.id.ch_exp_folder_title;
        TextView r9 = (TextView) ViewBindings.findChildViewById(r15, r3);
        if (r9 == null) goto L27;
        r3 = R.id.ch_exp_preview_1;
        CardView r10 = (CardView) ViewBindings.findChildViewById(r15, r3);
        if (r10 == null) goto L27;
        r3 = R.id.ch_exp_preview_2;
        CardView r11 = (CardView) ViewBindings.findChildViewById(r15, r3);
        if (r11 == null) goto L27;
        r3 = R.id.ch_exp_previews_row;
        LinearLayout r12 = (LinearLayout) ViewBindings.findChildViewById(r15, r3);
        if (r12 == null) goto L27;
        r3 = R.id.ch_exp_thumb_1;
        ImageView r13 = (ImageView) ViewBindings.findChildViewById(r15, r3);
        if (r13 == null) goto L27;
        r3 = R.id.ch_exp_thumb_2;
        ImageView r14 = (ImageView) ViewBindings.findChildViewById(r15, r3);
        if (r14 == null) goto L27;
        return new LayoutFolderItemExpandedBinding((FrameLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r3)));
    }

    public static LayoutFolderItemExpandedBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.layout_folder_item_expanded, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public FrameLayout b() {
        return this.f70307a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
