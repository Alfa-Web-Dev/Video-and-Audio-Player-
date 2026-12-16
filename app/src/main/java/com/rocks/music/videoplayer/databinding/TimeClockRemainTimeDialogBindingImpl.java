package com.rocks.music.videoplayer.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public class TimeClockRemainTimeDialogBindingImpl extends TimeClockRemainTimeDialogBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final ViewDataBinding.IncludedLayouts f70941k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final SparseIntArray f70942l = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final LinearLayout f70943i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f70944j;

    static {
        SparseIntArray r3 = new SparseIntArray();
        f70942l = r3;
        r3.put(R.id.remaining_time, 1);
        r3.put(R.id.remaining_check, 2);
        r3.put(R.id.clock, 3);
        r3.put(R.id.clock_check, 4);
        r3.put(R.id.battery, 5);
        r3.put(R.id.battery_check, 6);
        r3.put(R.id.cancel, 7);
        r3.put(R.id.ok, 8);
    }

    public TimeClockRemainTimeDialogBindingImpl(DataBindingComponent r4, View r5) {
        this(r4, r5, ViewDataBinding.mapBindings(r4, r5, 9, f70941k, f70942l));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        monitor-enter(this);
        this.f70944j = 0;     // Catch: Throwable -> L7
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
        if (this.f70944j != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L8
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        monitor-enter(this);
        this.f70944j = 1;     // Catch: Throwable -> L8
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

    private TimeClockRemainTimeDialogBindingImpl(DataBindingComponent r13, View r14, Object[] r15) {
        super(r13, r14, 0, (LinearLayout) r15[5], (CheckBox) r15[6], (TextView) r15[7], (LinearLayout) r15[3], (CheckBox) r15[4], (TextView) r15[8], (CheckBox) r15[2], (LinearLayout) r15[1]);
        this.f70944j = -1;
        LinearLayout r3 = (LinearLayout) r15[0];
        this.f70943i = r3;
        r3.setTag(null);
        setRootTag(r14);
        invalidateAll();
    }
}
