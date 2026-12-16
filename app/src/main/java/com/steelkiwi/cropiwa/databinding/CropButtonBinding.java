package com.steelkiwi.cropiwa.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.steelkiwi.cropiwa.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class CropButtonBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f79560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f79561b;

    protected CropButtonBinding(Object r3, View r4, int r5, TextView r6, ImageView r7) {
        super(r3, r4, r5);
        this.f79560a = r6;
        this.f79561b = r7;
    }

    public static CropButtonBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        return d(r3, r4, r5, DataBindingUtil.getDefaultComponent());
    }

    public static CropButtonBinding d(LayoutInflater r3, ViewGroup r4, boolean r5, Object r6) {
        return (CropButtonBinding) ViewDataBinding.inflateInternal(r3, R.layout.crop_button, r4, r5, r6);
    }
}
