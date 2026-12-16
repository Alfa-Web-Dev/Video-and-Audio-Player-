package com.mbridge.msdk.video.dynview.ordercamp;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.GridView;

/* JADX INFO: loaded from: classes5.dex */
public class AblGridView extends GridView {
    public AblGridView(Context r3, AttributeSet r4) {
        super(r3, r4);
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int r3, int r4) {
        super.onMeasure(r3, View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
    }

    public AblGridView(Context r3) {
        super(r3);
    }

    public AblGridView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }
}
