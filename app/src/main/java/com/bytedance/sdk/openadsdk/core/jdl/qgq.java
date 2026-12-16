package com.bytedance.sdk.openadsdk.core.jdl;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.vpf;

/* JADX INFO: loaded from: classes3.dex */
public class qgq extends TextView {
    public qgq(Context r3) {
        super(r3);
        qam();
    }

    private void qam() {
        setTextDirection(5);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int r4, int r5) {
        super.onMeasure(r4, r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7TiGF7Nk0YlPwA==", "a88KoQakffGJT8A=", "VOAAkAKvfNWF", 89);
        vpf.lej("PAGTextView", th.toString());
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(@Nullable Drawable r3, @Nullable Drawable r4, @Nullable Drawable r5, @Nullable Drawable r6) {
        super.setCompoundDrawablesRelative(r3, r4, r5, r6);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int r3, int r4, int r5, int r6) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(r3, r4, r5, r6);
    }

    @Override // android.widget.TextView
    public void setGravity(int r3) {
        super.setGravity(xi.qam(r3));
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams r3) {
        super.setLayoutParams(xi.qam(this, r3));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int r3, int r4, int r5, int r6) {
        super.setPaddingRelative(r3, r4, r5, r6);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(@Nullable Drawable r3, @Nullable Drawable r4, @Nullable Drawable r5, @Nullable Drawable r6) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(r3, r4, r5, r6);
    }

    public qgq(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        qam();
    }
}
