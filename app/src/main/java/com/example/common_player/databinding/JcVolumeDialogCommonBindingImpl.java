package com.example.common_player.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.example.common_player.R;
import com.rocks.themelibrary.CustomRelativeLayout;

/* JADX INFO: loaded from: classes3.dex */
public class JcVolumeDialogCommonBindingImpl extends JcVolumeDialogCommonBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ViewDataBinding.IncludedLayouts f29352f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final SparseIntArray f29353g = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CustomRelativeLayout f29354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f29355e;

    static {
        SparseIntArray r3 = new SparseIntArray();
        f29353g = r3;
        r3.put(R.id.volume_progressbar, 1);
        r3.put(R.id.volumespeaker, 2);
        r3.put(R.id.textViewValume, 3);
    }

    public JcVolumeDialogCommonBindingImpl(DataBindingComponent r4, View r5) {
        this(r4, r5, ViewDataBinding.mapBindings(r4, r5, 4, f29352f, f29353g));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        monitor-enter(this);
        this.f29355e = 0;     // Catch: Throwable -> L7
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
        if (this.f29355e != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L8
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        monitor-enter(this);
        this.f29355e = 1;     // Catch: Throwable -> L8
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

    private JcVolumeDialogCommonBindingImpl(DataBindingComponent r9, View r10, Object[] r11) {
        super(r9, r10, 0, (TextView) r11[3], (ProgressBar) r11[1], (ImageView) r11[2]);
        this.f29355e = -1;
        CustomRelativeLayout r12 = (CustomRelativeLayout) r11[0];
        this.f29354d = r12;
        r12.setTag(null);
        setRootTag(r10);
        invalidateAll();
    }
}
