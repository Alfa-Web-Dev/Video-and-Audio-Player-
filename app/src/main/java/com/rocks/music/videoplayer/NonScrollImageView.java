package com.rocks.music.videoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"AppCompatCustomView"})
public class NonScrollImageView extends AppCompatImageView {
    public NonScrollImageView(Context r3, AttributeSet r4) {
        super(r3, r4);
    }

    @Override // android.view.View
    public boolean requestRectangleOnScreen(Rect r3, boolean r4) {
        return false;
    }
}
