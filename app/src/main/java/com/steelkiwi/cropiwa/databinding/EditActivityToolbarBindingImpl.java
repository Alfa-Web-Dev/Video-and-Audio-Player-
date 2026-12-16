package com.steelkiwi.cropiwa.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.rocks.themelibrary.CustomRelativeLayout;
import com.steelkiwi.cropiwa.R;

/* JADX INFO: loaded from: classes6.dex */
public class EditActivityToolbarBindingImpl extends EditActivityToolbarBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ViewDataBinding.IncludedLayouts f79570f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final SparseIntArray f79571g = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f79572e;

    static {
        SparseIntArray r3 = new SparseIntArray();
        f79571g = r3;
        r3.put(R.id.imgSave, 1);
        r3.put(R.id.iconToolbar, 2);
        r3.put(R.id.toolbarText, 3);
    }

    public EditActivityToolbarBindingImpl(DataBindingComponent r4, View r5) {
        this(r4, r5, ViewDataBinding.mapBindings(r4, r5, 4, f79570f, f79571g));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        monitor-enter(this);
        this.f79572e = 0;     // Catch: Throwable -> L7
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
        if (this.f79572e != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L8
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        monitor-enter(this);
        this.f79572e = 1;     // Catch: Throwable -> L8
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

    private EditActivityToolbarBindingImpl(DataBindingComponent r10, View r11, Object[] r12) {
        super(r10, r11, 0, (CustomRelativeLayout) r12[0], (ImageView) r12[2], (TextView) r12[1], (TextView) r12[3]);
        this.f79572e = -1;
        this.f79566a.setTag(null);
        setRootTag(r11);
        invalidateAll();
    }
}
