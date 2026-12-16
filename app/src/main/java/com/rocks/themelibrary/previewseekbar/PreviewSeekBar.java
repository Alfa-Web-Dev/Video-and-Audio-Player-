package com.rocks.themelibrary.previewseekbar;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.graphics.drawable.DrawableCompat;

/* JADX INFO: loaded from: classes6.dex */
public class PreviewSeekBar extends AppCompatSeekBar implements PreviewBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PreviewDelegate f76443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f76444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f76445c;

    @Override // android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        super.onLayout(r3, r4, r5, r6, r7);
        if (this.f76443a.d() == false) goto L5;
        return;
    L5:
        if (isInEditMode() == true) goto L11;
        FrameLayout r8 = PreviewDelegate.b((ViewGroup) getParent(), this.f76444b);
        if (r8 == null) goto L12;
        this.f76443a.a(r8);
        return;
    L12:
        return;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public synchronized void setMax(int r3) {
        monitor-enter(this);
        super.setMax(r3);     // Catch: Throwable -> L7
        PreviewDelegate r4 = this.f76443a;     // Catch: Throwable -> L7
        if (r4 == null) goto L9;
        r4.k(getProgress(), getMax());     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void setPreviewThumbTint(int r3) {
        Drawable r4 = DrawableCompat.wrap(getThumb());
        DrawableCompat.setTint(r4, r3);
        setThumb(r4);
        this.f76445c = r3;
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int r3) {
        monitor-enter(this);
        super.setProgress(r3);     // Catch: Throwable -> L7
        PreviewDelegate r4 = this.f76443a;     // Catch: Throwable -> L7
        if (r4 == null) goto L9;
        r4.k(r3, getMax());     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
