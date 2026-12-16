package com.example.game_lib;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes3.dex */
public class CustomRelativeLayout extends RelativeLayout {
    public CustomRelativeLayout(Context r3, AttributeSet r4) {
        super(r3, r4, 0);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);     // Catch: Throwable -> L4
        return;
    }
}
