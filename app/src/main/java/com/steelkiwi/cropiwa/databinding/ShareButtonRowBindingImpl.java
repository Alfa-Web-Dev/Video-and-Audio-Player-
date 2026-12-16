package com.steelkiwi.cropiwa.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.steelkiwi.cropiwa.R;

/* JADX INFO: loaded from: classes6.dex */
public class ShareButtonRowBindingImpl extends ShareButtonRowBinding {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ViewDataBinding.IncludedLayouts f79575e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final SparseIntArray f79576f = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinearLayout f79577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f79578d;

    static {
        SparseIntArray r3 = new SparseIntArray();
        f79576f = r3;
        r3.put(R.id.image, 1);
        r3.put(R.id.text, 2);
    }

    public ShareButtonRowBindingImpl(DataBindingComponent r4, View r5) {
        this(r4, r5, ViewDataBinding.mapBindings(r4, r5, 3, f79575e, f79576f));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        monitor-enter(this);
        this.f79578d = 0;     // Catch: Throwable -> L7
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
        if (this.f79578d != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L8
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        monitor-enter(this);
        this.f79578d = 1;     // Catch: Throwable -> L8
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

    private ShareButtonRowBindingImpl(DataBindingComponent r8, View r9, Object[] r10) {
        super(r8, r9, 0, (ImageView) r10[1], (TextView) r10[2]);
        this.f79578d = -1;
        LinearLayout r11 = (LinearLayout) r10[0];
        this.f79577c = r11;
        r11.setTag(null);
        setRootTag(r9);
        invalidateAll();
    }
}
