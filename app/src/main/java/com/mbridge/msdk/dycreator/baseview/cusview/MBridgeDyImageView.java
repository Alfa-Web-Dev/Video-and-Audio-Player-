package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeDyImageView extends ImageView {
    public MBridgeDyImageView(Context r3) {
        super(r3);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r3) {
        super.onDraw(r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        q0.b("MBridgeDyImageView", th.getMessage());
    }

    public MBridgeDyImageView(Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
    }

    public MBridgeDyImageView(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }
}
