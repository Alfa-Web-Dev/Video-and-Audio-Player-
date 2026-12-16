package com.example.common_player.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.example.common_player.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BrightnessDialogCommonBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f29176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ProgressBar f29177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f29178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f29179d;

    protected BrightnessDialogCommonBinding(Object r3, View r4, int r5, ImageView r6, ProgressBar r7, LinearLayout r8, TextView r9) {
        super(r3, r4, r5);
        this.f29176a = r6;
        this.f29177b = r7;
        this.f29178c = r8;
        this.f29179d = r9;
    }

    public static BrightnessDialogCommonBinding c(LayoutInflater r3) {
        return d(r3, DataBindingUtil.getDefaultComponent());
    }

    public static BrightnessDialogCommonBinding d(LayoutInflater r3, Object r4) {
        return (BrightnessDialogCommonBinding) ViewDataBinding.inflateInternal(r3, R.layout.brightness_dialog_common, null, false, r4);
    }
}
