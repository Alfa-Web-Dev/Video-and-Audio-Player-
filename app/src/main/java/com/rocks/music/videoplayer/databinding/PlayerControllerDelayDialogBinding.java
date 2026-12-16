package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class PlayerControllerDelayDialogBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f70691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f70692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SeekBar f70693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f70694d;

    protected PlayerControllerDelayDialogBinding(Object r3, View r4, int r5, TextView r6, TextView r7, SeekBar r8, TextView r9) {
        super(r3, r4, r5);
        this.f70691a = r6;
        this.f70692b = r7;
        this.f70693c = r8;
        this.f70694d = r9;
    }

    public static PlayerControllerDelayDialogBinding c(LayoutInflater r3) {
        return d(r3, DataBindingUtil.getDefaultComponent());
    }

    public static PlayerControllerDelayDialogBinding d(LayoutInflater r3, Object r4) {
        return (PlayerControllerDelayDialogBinding) ViewDataBinding.inflateInternal(r3, R.layout.player_controller_delay_dialog, null, false, r4);
    }
}
