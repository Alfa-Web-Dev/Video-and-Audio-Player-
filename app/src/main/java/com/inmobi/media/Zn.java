package com.inmobi.media;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Zn {
    public static final FrameLayout a(Context r3, byte[] r4, float r5) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "watermarkBytes");
        BitmapDrawable r6 = new BitmapDrawable(BitmapFactory.decodeByteArray(r4, 0, r4.length));
        Shader.TileMode r7 = Shader.TileMode.REPEAT;
        r6.setTileModeXY(r7, r7);
        r6.setTargetDensity(r3.getResources().getDisplayMetrics());
        ViewGroup.LayoutParams r8 = new ViewGroup.LayoutParams(-1, -1);
        FrameLayout r9 = new FrameLayout(r3);
        r9.setLayoutParams(r8);
        r9.setBackground(r6);
        r9.setElevation(Float.MAX_VALUE);
        r9.setAlpha(r5);
        r9.setClickable(false);
        r9.setFocusable(false);
        return r9;
    }
}
