package com.rocks.themelibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class InAppUpdateBottomSheetBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f75642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f75643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f75644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f75645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f75646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f75647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinearLayout f75648g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f75649h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f75650i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f75651j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f75652k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextView f75653l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextView f75654m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TextView f75655n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TextView f75656o;

    protected InAppUpdateBottomSheetBinding(Object r3, View r4, int r5, ImageView r6, TextView r7, LinearLayout r8, LinearLayout r9, LinearLayout r10, LinearLayout r11, LinearLayout r12, TextView r13, TextView r14, TextView r15, TextView r16, TextView r17, TextView r18, TextView r19, TextView r110) {
        super(r3, r4, r5);
        this.f75642a = r6;
        this.f75643b = r7;
        this.f75644c = r8;
        this.f75645d = r9;
        this.f75646e = r10;
        this.f75647f = r11;
        this.f75648g = r12;
        this.f75649h = r13;
        this.f75650i = r14;
        this.f75651j = r15;
        this.f75652k = r16;
        this.f75653l = r17;
        this.f75654m = r18;
        this.f75655n = r19;
        this.f75656o = r110;
    }

    public static InAppUpdateBottomSheetBinding c(LayoutInflater r3) {
        return d(r3, DataBindingUtil.getDefaultComponent());
    }

    public static InAppUpdateBottomSheetBinding d(LayoutInflater r3, Object r4) {
        return (InAppUpdateBottomSheetBinding) ViewDataBinding.inflateInternal(r3, R.layout.in_app_update_bottom_sheet, null, false, r4);
    }
}
