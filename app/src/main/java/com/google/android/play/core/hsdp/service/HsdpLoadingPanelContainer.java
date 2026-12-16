package com.google.android.play.core.hsdp.service;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public final class HsdpLoadingPanelContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Runnable f34348a;

    public HsdpLoadingPanelContainer(@NonNull Context r3, @NonNull AttributeSet r4) {
        super(r3, r4);
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration r3) {
        super.onConfigurationChanged(r3);
        Runnable r4 = this.f34348a;
        if (r4 == null) goto L6;
        removeCallbacks(r4);
        post(this.f34348a);
        return;
    }

    public void setOnConfigurationChangedListener(@NonNull Runnable r3) {
        this.f34348a = r3;
    }
}
