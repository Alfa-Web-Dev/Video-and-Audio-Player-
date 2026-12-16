package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"AppCompatCustomView"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class VisibilityAwareImageButton extends ImageButton {
    private int userSetVisibility;

    public VisibilityAwareImageButton(Context r3) {
        this(r3, null);
    }

    public final int getUserSetVisibility() {
        return this.userSetVisibility;
    }

    public final void internalSetVisibility(int r3, boolean r4) {
        super.setVisibility(r3);
        if (r4 == false) goto L6;
        this.userSetVisibility = r3;
        return;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int r3) {
        internalSetVisibility(r3, true);
    }

    public VisibilityAwareImageButton(Context r3, AttributeSet r4) {
        this(r3, r4, 0);
    }

    public VisibilityAwareImageButton(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.userSetVisibility = getVisibility();
    }
}
