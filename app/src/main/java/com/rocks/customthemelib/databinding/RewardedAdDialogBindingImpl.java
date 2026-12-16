package com.rocks.customthemelib.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.rocks.customthemelib.R;

/* JADX INFO: loaded from: classes5.dex */
public class RewardedAdDialogBindingImpl extends RewardedAdDialogBinding {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ViewDataBinding.IncludedLayouts f60718h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final SparseIntArray f60719i = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final LinearLayout f60720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f60721g;

    static {
        SparseIntArray r3 = new SparseIntArray();
        f60719i = r3;
        r3.put(R.id.cancel, 1);
        r3.put(R.id.title, 2);
        r3.put(R.id.text5, 3);
        r3.put(R.id.watch_ad, 4);
        r3.put(R.id.unlock_all, 5);
    }

    public RewardedAdDialogBindingImpl(DataBindingComponent r4, View r5) {
        this(r4, r5, ViewDataBinding.mapBindings(r4, r5, 6, f60718h, f60719i));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        monitor-enter(this);
        this.f60721g = 0;     // Catch: Throwable -> L7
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
        if (this.f60721g != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L8
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        monitor-enter(this);
        this.f60721g = 1;     // Catch: Throwable -> L8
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

    private RewardedAdDialogBindingImpl(DataBindingComponent r11, View r12, Object[] r13) {
        super(r11, r12, 0, (ImageView) r13[1], (TextView) r13[3], (TextView) r13[2], (TextView) r13[5], (LinearLayout) r13[4]);
        this.f60721g = -1;
        LinearLayout r14 = (LinearLayout) r13[0];
        this.f60720f = r14;
        r14.setTag(null);
        setRootTag(r12);
        invalidateAll();
    }
}
