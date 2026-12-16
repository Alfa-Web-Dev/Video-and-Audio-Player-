package com.mbridge.msdk.video.dynview.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.HorizontalScrollView;

/* JADX INFO: loaded from: classes5.dex */
public class ObservableScrollView extends HorizontalScrollView {
    public ObservableScrollView(Context r3) {
        super(r3);
    }

    @Override // android.widget.HorizontalScrollView
    public void fling(int r3) {
        super.fling(r3 / 4);
    }

    @Override // android.view.View
    protected void onScrollChanged(int r3, int r4, int r5, int r6) {
        super.onScrollChanged(r3, r4, r5, r6);
    }

    public ObservableScrollView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }

    public ObservableScrollView(Context r3, AttributeSet r4) {
        super(r3, r4);
    }
}
