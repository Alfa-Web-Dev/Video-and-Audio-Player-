package com.example.common_player.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.example.common_player.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ProgressDialogCommonBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f29416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f29417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f29418c;

    protected ProgressDialogCommonBinding(Object r3, View r4, int r5, LinearLayout r6, TextView r7, TextView r8) {
        super(r3, r4, r5);
        this.f29416a = r6;
        this.f29417b = r7;
        this.f29418c = r8;
    }

    public static ProgressDialogCommonBinding c(LayoutInflater r3) {
        return d(r3, DataBindingUtil.getDefaultComponent());
    }

    public static ProgressDialogCommonBinding d(LayoutInflater r3, Object r4) {
        return (ProgressDialogCommonBinding) ViewDataBinding.inflateInternal(r3, R.layout.progress_dialog_common, null, false, r4);
    }
}
