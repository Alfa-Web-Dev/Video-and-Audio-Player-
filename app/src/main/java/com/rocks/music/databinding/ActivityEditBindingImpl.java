package com.rocks.music.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.rocks.music.R;

/* JADX INFO: loaded from: classes5.dex */
public class ActivityEditBindingImpl extends ActivityEditBinding {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ViewDataBinding.IncludedLayouts f62742n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final SparseIntArray f62743o = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final LinearLayout f62744l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f62745m;

    static {
        SparseIntArray r3 = new SparseIntArray();
        f62743o = r3;
        r3.put(R.id.backpressButton, 1);
        r3.put(R.id.editImage, 2);
        r3.put(R.id.trackNameCopy, 3);
        r3.put(R.id.artistNameCopy, 4);
        r3.put(R.id.editIcon, 5);
        r3.put(R.id.deleteIcon, 6);
        r3.put(R.id.actionTrack, 7);
        r3.put(R.id.albumName, 8);
        r3.put(R.id.artistName, 9);
        r3.put(R.id.actionGenres, 10);
        r3.put(R.id.confirmButton, 11);
    }

    public ActivityEditBindingImpl(DataBindingComponent r4, View r5) {
        this(r4, r5, ViewDataBinding.mapBindings(r4, r5, 12, f62742n, f62743o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        monitor-enter(this);
        this.f62745m = 0;     // Catch: Throwable -> L7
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
        if (this.f62745m != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L8
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        monitor-enter(this);
        this.f62745m = 1;     // Catch: Throwable -> L8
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

    private ActivityEditBindingImpl(DataBindingComponent r16, View r17, Object[] r18) {
        super(r16, r17, 0, (EditText) r18[10], (EditText) r18[7], (EditText) r18[8], (EditText) r18[9], (TextView) r18[4], (ImageView) r18[1], (TextView) r18[11], (ImageView) r18[6], (ImageView) r18[5], (ImageView) r18[2], (TextView) r18[3]);
        this.f62745m = -1;
        LinearLayout r3 = (LinearLayout) r18[0];
        this.f62744l = r3;
        r3.setTag(null);
        setRootTag(r17);
        invalidateAll();
    }
}
