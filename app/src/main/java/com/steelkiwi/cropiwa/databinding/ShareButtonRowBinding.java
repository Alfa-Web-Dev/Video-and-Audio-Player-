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
public abstract class ShareButtonRowBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f79573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f79574b;

    protected ShareButtonRowBinding(Object r3, View r4, int r5, ImageView r6, TextView r7) {
        super(r3, r4, r5);
        this.f79573a = r6;
        this.f79574b = r7;
    }

    public static ShareButtonRowBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        return d(r3, r4, r5, DataBindingUtil.getDefaultComponent());
    }

    public static ShareButtonRowBinding d(LayoutInflater r3, ViewGroup r4, boolean r5, Object r6) {
        return (ShareButtonRowBinding) ViewDataBinding.inflateInternal(r3, R.layout.share_button_row, r4, r5, r6);
    }
}
