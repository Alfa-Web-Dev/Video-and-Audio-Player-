package com.andrognito.pinlockview;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;

/* JADX INFO: loaded from: classes2.dex */
public class LTRGridLayoutManager extends GridLayoutManager {
    public LTRGridLayoutManager(Context r3, AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    protected boolean isLayoutRTL() {
        return false;
    }
}
