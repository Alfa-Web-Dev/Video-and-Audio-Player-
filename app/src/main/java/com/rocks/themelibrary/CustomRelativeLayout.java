package com.rocks.themelibrary;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public class CustomRelativeLayout extends RelativeLayout {
    public CustomRelativeLayout(Context r3, AttributeSet r4) {
        super(r3, r4, 0);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int r4, int r5) {
        super.onMeasure(r4, r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.d("class_cast", "onMeasure: " + th.getMessage());
        setMeasuredDimension(View.MeasureSpec.getSize(r4), View.MeasureSpec.getSize(r5));     // Catch: Throwable -> L8
        return;
    }
}
