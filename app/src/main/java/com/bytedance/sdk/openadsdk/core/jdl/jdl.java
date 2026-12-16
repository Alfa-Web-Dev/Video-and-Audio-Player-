package com.bytedance.sdk.openadsdk.core.jdl;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class jdl extends LinearLayout {
    public jdl(@NonNull Context r3) {
        super(r3);
        init();
    }

    private void init() {
        setLayoutDirection(3);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
    }

    @Override // android.widget.LinearLayout
    public void setGravity(int r3) {
        super.setGravity(xi.qam(r3));
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams r3) {
        super.setLayoutParams(xi.qam(this, r3));
    }

    @Override // android.view.View
    public void setPadding(int r3, int r4, int r5, int r6) {
        super.setPaddingRelative(r3, r4, r5, r6);
    }

    public jdl(@NonNull Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        init();
    }

    public jdl(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        init();
    }
}
