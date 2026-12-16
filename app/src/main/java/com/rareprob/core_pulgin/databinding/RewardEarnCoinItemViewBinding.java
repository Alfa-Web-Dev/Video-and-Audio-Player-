package com.rareprob.core_pulgin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rareprob.core_pulgin.R;

/* JADX INFO: loaded from: classes5.dex */
public final class RewardEarnCoinItemViewBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f58997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ProgressBar f58998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f58999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f59000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f59001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f59002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConstraintLayout f59003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f59004h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f59005i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f59006j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f59007k;

    private RewardEarnCoinItemViewBinding(ConstraintLayout r3, ProgressBar r4, ImageView r5, ImageView r6, LinearLayout r7, LinearLayout r8, ConstraintLayout r9, TextView r10, TextView r11, TextView r12, TextView r13) {
        this.f58997a = r3;
        this.f58998b = r4;
        this.f58999c = r5;
        this.f59000d = r6;
        this.f59001e = r7;
        this.f59002f = r8;
        this.f59003g = r9;
        this.f59004h = r10;
        this.f59005i = r11;
        this.f59006j = r12;
        this.f59007k = r13;
    }

    public static RewardEarnCoinItemViewBinding a(View r14) {
        int r3 = R.id.ad_loader;
        ProgressBar r4 = (ProgressBar) ViewBindings.findChildViewById(r14, r3);
        if (r4 == null) goto L23;
        r3 = R.id.icon;
        ImageView r5 = (ImageView) ViewBindings.findChildViewById(r14, r3);
        if (r5 == null) goto L23;
        r3 = R.id.ivRewardIcon;
        ImageView r6 = (ImageView) ViewBindings.findChildViewById(r14, r3);
        if (r6 == null) goto L23;
        r3 = R.id.llClickToAction;
        LinearLayout r7 = (LinearLayout) ViewBindings.findChildViewById(r14, r3);
        if (r7 == null) goto L23;
        r3 = R.id.llTextInfo;
        LinearLayout r8 = (LinearLayout) ViewBindings.findChildViewById(r14, r3);
        if (r8 == null) goto L23;
        ConstraintLayout r9 = (ConstraintLayout) r14;
        r3 = R.id.tvActionBtn;
        TextView r10 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r10 == null) goto L23;
        r3 = R.id.tvClaimBtn;
        TextView r11 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r11 == null) goto L23;
        r3 = R.id.tvRewardCount;
        TextView r12 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r12 == null) goto L23;
        r3 = R.id.tvRewardTitle;
        TextView r13 = (TextView) ViewBindings.findChildViewById(r14, r3);
        if (r13 == null) goto L23;
        return new RewardEarnCoinItemViewBinding(r9, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r3)));
    }

    public static RewardEarnCoinItemViewBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.reward_earn_coin_item_view, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public ConstraintLayout b() {
        return this.f58997a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
