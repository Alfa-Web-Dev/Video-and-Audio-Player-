package com.rocks.music.videoplayer.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.rocks.music.videoplayer.R;

/* JADX INFO: loaded from: classes6.dex */
public class YtVideoItemBindingImpl extends YtVideoItemBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ViewDataBinding.IncludedLayouts f71089g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final SparseIntArray f71090h = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LinearLayout f71091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f71092f;

    static {
        SparseIntArray r3 = new SparseIntArray();
        f71090h = r3;
        r3.put(R.id.icon_frame, 1);
        r3.put(R.id.title, 2);
        r3.put(R.id.subtitle, 3);
        r3.put(R.id.arrow, 4);
    }

    public YtVideoItemBindingImpl(DataBindingComponent r4, View r5) {
        this(r4, r5, ViewDataBinding.mapBindings(r4, r5, 5, f71089g, f71090h));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        monitor-enter(this);
        this.f71092f = 0;     // Catch: Throwable -> L7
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
        if (this.f71092f != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L8
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        monitor-enter(this);
        this.f71092f = 1;     // Catch: Throwable -> L8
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

    private YtVideoItemBindingImpl(DataBindingComponent r10, View r11, Object[] r12) {
        super(r10, r11, 0, (ImageView) r12[4], (LinearLayout) r12[1], (TextView) r12[3], (TextView) r12[2]);
        this.f71092f = -1;
        LinearLayout r13 = (LinearLayout) r12[0];
        this.f71091e = r13;
        r13.setTag(null);
        setRootTag(r11);
        invalidateAll();
    }
}
