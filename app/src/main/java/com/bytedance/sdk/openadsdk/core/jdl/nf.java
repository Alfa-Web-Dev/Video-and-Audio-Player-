package com.bytedance.sdk.openadsdk.core.jdl;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class nf extends EditText {
    public nf(Context r3) {
        super(r3);
        qam();
    }

    private void qam() {
        setTextDirection(5);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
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
}
