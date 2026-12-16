package com.rocks.music.videoplayer.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public class PlayerControllerDelayDialogBindingImpl extends PlayerControllerDelayDialogBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ViewDataBinding.IncludedLayouts f70695g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final SparseIntArray f70696h = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LinearLayout f70697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f70698f;

    static {
        SparseIntArray r3 = new SparseIntArray();
        f70696h = r3;
        r3.put(R.id.seek_bar, 1);
        r3.put(R.id.time, 2);
        r3.put(R.id.cancel, 3);
        r3.put(R.id.ok, 4);
    }

    public PlayerControllerDelayDialogBindingImpl(DataBindingComponent r4, View r5) {
        this(r4, r5, ViewDataBinding.mapBindings(r4, r5, 5, f70695g, f70696h));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        monitor-enter(this);
        this.f70698f = 0;     // Catch: Throwable -> L7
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
        if (this.f70698f != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L8
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        monitor-enter(this);
        this.f70698f = 1;     // Catch: Throwable -> L8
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

    private PlayerControllerDelayDialogBindingImpl(DataBindingComponent r10, View r11, Object[] r12) {
        super(r10, r11, 0, (TextView) r12[3], (TextView) r12[4], (SeekBar) r12[1], (TextView) r12[2]);
        this.f70698f = -1;
        LinearLayout r13 = (LinearLayout) r12[0];
        this.f70697e = r13;
        r13.setTag(null);
        setRootTag(r11);
        invalidateAll();
    }
}
