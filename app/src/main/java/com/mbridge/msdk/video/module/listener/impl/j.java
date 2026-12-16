package com.mbridge.msdk.video.module.listener.impl;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.p0;

/* JADX INFO: loaded from: classes5.dex */
public class j extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f57918d;

    public j(ImageView r3, int r4) {
        super(r3);
        this.f57918d = r4;
    }

    @Override // com.mbridge.msdk.video.module.listener.impl.e, com.mbridge.msdk.foundation.same.image.c
    public void onSuccessLoad(Bitmap r3, String r4) {
        if (r3 == null) goto L23;
    L12:
        th = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L22;
        th.printStackTrace();
        return;
    L22:
        return;
    L5:
        if (this.f57911a != null) goto L7;
        return;
    L7:
        if (r3.isRecycled() == true) goto L20;
        Bitmap r5 = p0.a(r3, 1, this.f57918d);     // Catch: Throwable -> L12
        if (r5 == null) goto L21;
        this.f57911a.setImageBitmap(r5);     // Catch: Throwable -> L12
        return;
    L21:
        return;
    L20:
        return;
    }
}
