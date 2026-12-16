package com.mbridge.msdk.videocommon.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.mbridge.msdk.widget.MBImageView;

/* JADX INFO: loaded from: classes5.dex */
public class MyImageView extends MBImageView {
    public MyImageView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.widget.MBImageView, android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r3) {
        super.onDraw(r3);     // Catch: Exception -> L4
        return;
    }

    public MyImageView(Context r3, AttributeSet r4) {
        super(r3, r4);
    }

    public MyImageView(Context r3) {
        super(r3);
    }
}
