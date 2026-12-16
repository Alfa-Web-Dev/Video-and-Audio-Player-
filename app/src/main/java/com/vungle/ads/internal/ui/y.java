package com.vungle.ads.internal.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.util.Base64;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends ImageView {
    public y(Context r4, String r5) {
        Intrinsics.h(r4, "context");
        Intrinsics.h(r5, MBridgeConstans.EXTRA_KEY_WM);
        super(r4);
        byte[] r6 = Base64.decode(r5, 0);
        Intrinsics.g(r6, "overlayBytes");
        Bitmap r7 = BitmapFactory.decodeByteArray(r6, 0, r6.length);
        Intrinsics.g(r7, "overlayBm");
        Resources r3 = r4.getResources();
        Intrinsics.g(r3, "context.resources");
        BitmapDrawable r8 = new BitmapDrawable(r3, r7);
        Shader.TileMode r9 = Shader.TileMode.REPEAT;
        r8.setTileModeXY(r9, r9);
        r8.setTargetDensity(r4.getResources().getDisplayMetrics());
        setBackground(r8);
        setClickable(false);
        setFocusable(false);
    }
}
