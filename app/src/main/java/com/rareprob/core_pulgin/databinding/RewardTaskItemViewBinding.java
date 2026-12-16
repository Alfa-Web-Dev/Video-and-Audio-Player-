package com.rareprob.core_pulgin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.rareprob.core_pulgin.R;

/* JADX INFO: loaded from: classes5.dex */
public final class RewardTaskItemViewBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f59010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f59011b;

    private RewardTaskItemViewBinding(LinearLayout r3, TextView r4) {
        this.f59010a = r3;
        this.f59011b = r4;
    }

    public static RewardTaskItemViewBinding a(View r3) {
        int r4 = R.id.tvRewardName;
        TextView r5 = (TextView) ViewBindings.findChildViewById(r3, r4);
        if (r5 == null) goto L7;
        return new RewardTaskItemViewBinding((LinearLayout) r3, r5);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r4)));
    }

    public static RewardTaskItemViewBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        View r6 = r3.inflate(R.layout.reward_task_item_view, r4, false);
        if (r5 == false) goto L6;
        r4.addView(r6);
    L6:
        return a(r6);
    }

    public LinearLayout b() {
        return this.f59010a;
    }

    @Override // androidx.viewbinding.ViewBinding
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
