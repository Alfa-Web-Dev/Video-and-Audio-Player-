package com.mbridge.msdk.splash.view.nativeview;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes5.dex */
public class MBNoRecycledCrashImageView extends ImageView {
    public MBNoRecycledCrashImageView(Context r3) {
        super(r3);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r3) {
        super.onDraw(r3);     // Catch: RuntimeException -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    public MBNoRecycledCrashImageView(Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
    }

    public MBNoRecycledCrashImageView(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }

    @RequiresApi(api = 21)
    public MBNoRecycledCrashImageView(Context r3, @Nullable AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
    }
}
