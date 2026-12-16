package com.example.common_player.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.example.common_player.R;
import com.rocks.themelibrary.CustomRelativeLayout;

/* JADX INFO: loaded from: classes3.dex */
public class BrightnessDialogCommonBindingImpl extends BrightnessDialogCommonBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ViewDataBinding.IncludedLayouts f29180g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final SparseIntArray f29181h = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CustomRelativeLayout f29182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f29183f;

    static {
        SparseIntArray r3 = new SparseIntArray();
        f29181h = r3;
        r3.put(R.id.brightness, 1);
        r3.put(R.id.textViewValume, 2);
        r3.put(R.id.content, 3);
        r3.put(R.id.brightness_progressbar, 4);
    }

    public BrightnessDialogCommonBindingImpl(DataBindingComponent r4, View r5) {
        this(r4, r5, ViewDataBinding.mapBindings(r4, r5, 5, f29180g, f29181h));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        monitor-enter(this);
        this.f29183f = 0;     // Catch: Throwable -> L7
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
        if (this.f29183f != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L8
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        monitor-enter(this);
        this.f29183f = 1;     // Catch: Throwable -> L8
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

    private BrightnessDialogCommonBindingImpl(DataBindingComponent r10, View r11, Object[] r12) {
        super(r10, r11, 0, (ImageView) r12[1], (ProgressBar) r12[4], (LinearLayout) r12[3], (TextView) r12[2]);
        this.f29183f = -1;
        CustomRelativeLayout r13 = (CustomRelativeLayout) r12[0];
        this.f29182e = r13;
        r13.setTag(null);
        setRootTag(r11);
        invalidateAll();
    }
}
