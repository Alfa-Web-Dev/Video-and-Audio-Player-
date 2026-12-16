package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.chip.ChipGroup;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public final class SearchHistoryItemBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f70839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f70840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f70841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ChipGroup f70842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f70843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f70844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f70845g;

    private SearchHistoryItemBinding(LinearLayout r3, ImageView r4, LinearLayout r5, ChipGroup r6, LinearLayout r7, TextView r8, TextView r9) {
        this.f70839a = r3;
        this.f70840b = r4;
        this.f70841c = r5;
        this.f70842d = r6;
        this.f70843e = r7;
        this.f70844f = r8;
        this.f70845g = r9;
    }

    public static SearchHistoryItemBinding a(View r10) {
        int r3 = R.id.delete;
        ImageView r4 = (ImageView) ViewBindings.findChildViewById(r10, r3);
        if (r4 == null) goto L17;
        r3 = R.id.header;
        LinearLayout r5 = (LinearLayout) ViewBindings.findChildViewById(r10, r3);
        if (r5 == null) goto L17;
        r3 = R.id.historyRV;
        ChipGroup r6 = (ChipGroup) ViewBindings.findChildViewById(r10, r3);
        if (r6 == null) goto L17;
        r3 = R.id.linearLayout;
        LinearLayout r7 = (LinearLayout) ViewBindings.findChildViewById(r10, r3);
        if (r7 == null) goto L17;
        r3 = R.id.textRp;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r10, r3);
        if (r8 == null) goto L17;
        r3 = R.id.viewall;
        TextView r9 = (TextView) ViewBindings.findChildViewById(r10, r3);
        if (r9 == null) goto L17;
        return new SearchHistoryItemBinding((LinearLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r3)));
    }

    public static SearchHistoryItemBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.search_history_item, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f70839a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
