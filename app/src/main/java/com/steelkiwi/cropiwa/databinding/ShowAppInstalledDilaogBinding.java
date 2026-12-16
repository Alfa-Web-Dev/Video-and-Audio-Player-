package com.steelkiwi.cropiwa.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.steelkiwi.cropiwa.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ShowAppInstalledDilaogBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f79579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f79580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f79581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f79582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f79583e;

    protected ShowAppInstalledDilaogBinding(Object r3, View r4, int r5, TextView r6, TextView r7, TextView r8, TextView r9, TextView r10) {
        super(r3, r4, r5);
        this.f79579a = r6;
        this.f79580b = r7;
        this.f79581c = r8;
        this.f79582d = r9;
        this.f79583e = r10;
    }

    public static ShowAppInstalledDilaogBinding c(LayoutInflater r3) {
        return d(r3, DataBindingUtil.getDefaultComponent());
    }

    public static ShowAppInstalledDilaogBinding d(LayoutInflater r3, Object r4) {
        return (ShowAppInstalledDilaogBinding) ViewDataBinding.inflateInternal(r3, R.layout.show_app_installed_dilaog, null, false, r4);
    }
}
