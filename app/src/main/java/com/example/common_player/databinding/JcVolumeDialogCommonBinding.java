package com.example.common_player.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.example.common_player.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class JcVolumeDialogCommonBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f29349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ProgressBar f29350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f29351c;

    protected JcVolumeDialogCommonBinding(Object r3, View r4, int r5, TextView r6, ProgressBar r7, ImageView r8) {
        super(r3, r4, r5);
        this.f29349a = r6;
        this.f29350b = r7;
        this.f29351c = r8;
    }

    public static JcVolumeDialogCommonBinding c(LayoutInflater r3) {
        return d(r3, DataBindingUtil.getDefaultComponent());
    }

    public static JcVolumeDialogCommonBinding d(LayoutInflater r3, Object r4) {
        return (JcVolumeDialogCommonBinding) ViewDataBinding.inflateInternal(r3, R.layout.jc_volume_dialog_common, null, false, r4);
    }
}
