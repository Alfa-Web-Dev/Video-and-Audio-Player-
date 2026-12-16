package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rocks.music.videoplayer.R;
import com.rocks.themelibrary.CustomRelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class PremiumItemView14feb2024Binding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f70727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f70728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CustomRelativeLayout f70729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f70730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f70731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f70732f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CustomRelativeLayout f70733g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f70734h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CustomRelativeLayout f70735i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinearLayout f70736j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f70737k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextView f70738l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinearLayout f70739m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TextView f70740n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TextView f70741o;

    private PremiumItemView14feb2024Binding(ConstraintLayout r3, ImageView r4, CustomRelativeLayout r5, TextView r6, TextView r7, TextView r8, CustomRelativeLayout r9, TextView r10, CustomRelativeLayout r11, LinearLayout r12, TextView r13, TextView r14, LinearLayout r15, TextView r16, TextView r17) {
        this.f70727a = r3;
        this.f70728b = r4;
        this.f70729c = r5;
        this.f70730d = r6;
        this.f70731e = r7;
        this.f70732f = r8;
        this.f70733g = r9;
        this.f70734h = r10;
        this.f70735i = r11;
        this.f70736j = r12;
        this.f70737k = r13;
        this.f70738l = r14;
        this.f70739m = r15;
        this.f70740n = r16;
        this.f70741o = r17;
    }

    public static PremiumItemView14feb2024Binding a(View r19) {
        int r3 = R.id.checkItem;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r19, r3);
        if (r5 == null) goto L33;
        r3 = R.id.full_price;
        CustomRelativeLayout r6 = (CustomRelativeLayout) ViewBindings.findChildViewById(r19, r3);
        if (r6 == null) goto L33;
        r3 = R.id.offer_name;
        TextView r7 = (TextView) ViewBindings.findChildViewById(r19, r3);
        if (r7 == null) goto L33;
        r3 = R.id.onetime_price;
        TextView r8 = (TextView) ViewBindings.findChildViewById(r19, r3);
        if (r8 == null) goto L33;
        r3 = R.id.packName;
        TextView r9 = (TextView) ViewBindings.findChildViewById(r19, r3);
        if (r9 == null) goto L33;
        r3 = R.id.parent_view;
        CustomRelativeLayout r10 = (CustomRelativeLayout) ViewBindings.findChildViewById(r19, r3);
        if (r10 == null) goto L33;
        r3 = R.id.recurring_text;
        TextView r11 = (TextView) ViewBindings.findChildViewById(r19, r3);
        if (r11 == null) goto L33;
        r3 = R.id.rl_show_price;
        CustomRelativeLayout r12 = (CustomRelativeLayout) ViewBindings.findChildViewById(r19, r3);
        if (r12 == null) goto L33;
        r3 = R.id.save;
        LinearLayout r13 = (LinearLayout) ViewBindings.findChildViewById(r19, r3);
        if (r13 == null) goto L33;
        r3 = R.id.save_percent;
        TextView r14 = (TextView) ViewBindings.findChildViewById(r19, r3);
        if (r14 == null) goto L33;
        r3 = R.id.show_price;
        TextView r15 = (TextView) ViewBindings.findChildViewById(r19, r3);
        if (r15 == null) goto L33;
        r3 = R.id.sp_offer;
        LinearLayout r16 = (LinearLayout) ViewBindings.findChildViewById(r19, r3);
        if (r16 == null) goto L33;
        r3 = R.id.tvMsg;
        TextView r17 = (TextView) ViewBindings.findChildViewById(r19, r3);
        if (r17 == null) goto L33;
        r3 = R.id.tv_save_percent;
        TextView r18 = (TextView) ViewBindings.findChildViewById(r19, r3);
        if (r18 == null) goto L33;
        return new PremiumItemView14feb2024Binding((ConstraintLayout) r19, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    L33:
        throw new NullPointerException("Missing required view with ID: ".concat(r19.getResources().getResourceName(r3)));
    }

    public static PremiumItemView14feb2024Binding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.premium_item_view_14feb2024, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ConstraintLayout b() {
        return this.f70727a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
