package com.rocks.themelibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BatteryOptimizeDialogBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f75530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f75531b;

    protected BatteryOptimizeDialogBinding(Object r3, View r4, int r5, TextView r6, TextView r7) {
        super(r3, r4, r5);
        this.f75530a = r6;
        this.f75531b = r7;
    }

    public static BatteryOptimizeDialogBinding c(LayoutInflater r3) {
        return d(r3, DataBindingUtil.getDefaultComponent());
    }

    public static BatteryOptimizeDialogBinding d(LayoutInflater r3, Object r4) {
        return (BatteryOptimizeDialogBinding) ViewDataBinding.inflateInternal(r3, R.layout.battery_optimize_dialog, null, false, r4);
    }
}
