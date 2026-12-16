package com.rocks.music.videoplayer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class TimeClockRemainTimeDialogBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f70933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CheckBox f70934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f70935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f70936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CheckBox f70937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f70938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CheckBox f70939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearLayout f70940h;

    protected TimeClockRemainTimeDialogBinding(Object r3, View r4, int r5, LinearLayout r6, CheckBox r7, TextView r8, LinearLayout r9, CheckBox r10, TextView r11, CheckBox r12, LinearLayout r13) {
        super(r3, r4, r5);
        this.f70933a = r6;
        this.f70934b = r7;
        this.f70935c = r8;
        this.f70936d = r9;
        this.f70937e = r10;
        this.f70938f = r11;
        this.f70939g = r12;
        this.f70940h = r13;
    }

    public static TimeClockRemainTimeDialogBinding c(LayoutInflater r3) {
        return d(r3, DataBindingUtil.getDefaultComponent());
    }

    public static TimeClockRemainTimeDialogBinding d(LayoutInflater r3, Object r4) {
        return (TimeClockRemainTimeDialogBinding) ViewDataBinding.inflateInternal(r3, R.layout.time_clock_remain_time_dialog, null, false, r4);
    }
}
