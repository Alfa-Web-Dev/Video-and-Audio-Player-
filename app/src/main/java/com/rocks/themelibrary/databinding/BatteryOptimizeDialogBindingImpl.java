package com.rocks.themelibrary.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public class BatteryOptimizeDialogBindingImpl extends BatteryOptimizeDialogBinding {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ViewDataBinding.IncludedLayouts f75532e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final SparseIntArray f75533f = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinearLayout f75534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f75535d;

    static {
        SparseIntArray r3 = new SparseIntArray();
        f75533f = r3;
        r3.put(R.id.allow, 1);
        r3.put(R.id.not_now, 2);
    }

    public BatteryOptimizeDialogBindingImpl(DataBindingComponent r4, View r5) {
        this(r4, r5, ViewDataBinding.mapBindings(r4, r5, 3, f75532e, f75533f));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        monitor-enter(this);
        this.f75535d = 0;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f75535d != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L8
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        monitor-enter(this);
        this.f75535d = 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        requestRebind();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int r3, Object r4, int r5) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int r3, Object r4) {
        return true;
    }

    private BatteryOptimizeDialogBindingImpl(DataBindingComponent r8, View r9, Object[] r10) {
        super(r8, r9, 0, (TextView) r10[1], (TextView) r10[2]);
        this.f75535d = -1;
        LinearLayout r11 = (LinearLayout) r10[0];
        this.f75534c = r11;
        r11.setTag(null);
        setRootTag(r9);
        invalidateAll();
    }
}
