package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.resource.drawable.a;
import com.bumptech.glide.load.resource.drawable.b;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class xg implements com.bytedance.sdk.component.wc.rmk {
    private final WeakReference<ImageView> qam;

    public xg(ImageView r3) {
        this.qam = new WeakReference(r3);
    }

    @Override // com.bytedance.sdk.component.wc.rmk
    public void qam(com.bytedance.sdk.component.wc.dvi r7) {
        ImageView r3 = this.qam.get();
        if (r3 != null) goto L25;
        return;
    L25:
        Object r8 = r7.nf();     // Catch: Throwable -> L10
        if ((r8 instanceof Bitmap) == false) goto L13;
        r3.setImageBitmap((Bitmap) r8);     // Catch: Throwable -> L10
        return;
    L13:
        if ((r8 instanceof Drawable) == true) goto L15;
        r3.setVisibility(8);     // Catch: Throwable -> L10
        return;
    L15:
        if (Build.VERSION.SDK_INT >= 28) goto L17;
    L19:
        r3.setImageDrawable((Drawable) r8);     // Catch: Throwable -> L10
        return;
    L17:
        if (a.a(r8) == false) goto L19;
        com.bytedance.adsdk.ugeno.nih.sh.a.a(b.a(r8));     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "aO8rkCqxaMCFZthciDKhJFfsLJYI", "VOAegAC/bNST", 45);
        r3.setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.wc.rmk
    public void qam(int r3, String r4, @Nullable Throwable r5) {
        ImageView r6 = this.qam.get();
        if (r6 != null) goto L5;
        return;
    L5:
        r6.setVisibility(8);
    }
}
