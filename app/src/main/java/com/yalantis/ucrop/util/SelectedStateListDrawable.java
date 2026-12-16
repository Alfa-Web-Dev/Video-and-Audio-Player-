package com.yalantis.ucrop.util;

import android.R;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;

/* JADX INFO: loaded from: classes6.dex */
public class SelectedStateListDrawable extends StateListDrawable {
    private int mSelectionColor;

    public SelectedStateListDrawable(Drawable r3, int r4) {
        this.mSelectionColor = r4;
        addState(new int[]{R.attr.state_selected}, r3);
        addState(new int[0], r3);
    }

    @Override // android.graphics.drawable.StateListDrawable, android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.StateListDrawable, android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] r6) {
        int r3 = r6.length;
        int r4 = 0;
        boolean r5 = false;
    L3:
        if (r4 >= r3) goto L8;
        if (r6[r4] != 16842913) goto L7;
        r5 = true;
    L7:
        r4 = r4 + 1;
        goto L3
    L8:
        if (r5 == false) goto L10;
        super.setColorFilter(this.mSelectionColor, PorterDuff.Mode.SRC_ATOP);
    L12:
        return super.onStateChange(r6);
    L10:
        super.clearColorFilter();
        goto L12
    }
}
