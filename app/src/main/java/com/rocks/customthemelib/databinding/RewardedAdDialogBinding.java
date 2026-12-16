package com.rocks.customthemelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.rocks.customthemelib.R;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RewardedAdDialogBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f60713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f60714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f60715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f60716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f60717e;

    protected RewardedAdDialogBinding(Object r3, View r4, int r5, ImageView r6, TextView r7, TextView r8, TextView r9, LinearLayout r10) {
        super(r3, r4, r5);
        this.f60713a = r6;
        this.f60714b = r7;
        this.f60715c = r8;
        this.f60716d = r9;
        this.f60717e = r10;
    }

    public static RewardedAdDialogBinding c(LayoutInflater r3) {
        return d(r3, DataBindingUtil.getDefaultComponent());
    }

    public static RewardedAdDialogBinding d(LayoutInflater r3, Object r4) {
        return (RewardedAdDialogBinding) ViewDataBinding.inflateInternal(r3, R.layout.rewarded_ad_dialog, null, false, r4);
    }
}
