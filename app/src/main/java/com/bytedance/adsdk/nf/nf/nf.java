package com.bytedance.adsdk.nf.nf;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.bytedance.adsdk.nf.nih;
import com.bytedance.adsdk.nf.sh;
import com.bytedance.adsdk.nf.wc.wc;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    private static final Object qam = null;
    private final Map<String, nih> jdl;
    private final String lej;
    private final Context nf;
    private sh sh;

    static {
        qam = new Object();
    }

    public nf(Drawable.Callback r3, String r4, sh r5, Map<String, nih> r6) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
    L7:
        this.lej = r4;
    L8:
        this.jdl = r6;
        qam(r5);
        if ((r3 instanceof View) == true) goto L12;
        this.nf = null;
        return;
    L12:
        this.nf = ((View) r3).getContext().getApplicationContext();
        return;
    L5:
        if (r4.charAt(r4.length() - 1) == '/') goto L7;
        this.lej = r4 + '/';
        goto L8
    }

    private Bitmap nf(String r3, Bitmap r4) {
        Object r5 = qam;
        monitor-enter(r5);
        this.jdl.get(r3).qam(r4);     // Catch: Throwable -> L7
        monitor-exit(r5);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public void qam(sh r3) {
        this.sh = r3;
    }

    public Bitmap qam(String r3, Bitmap r4) {
        if (r4 != null) goto L5;
        nih r5 = this.jdl.get(r3);
        Bitmap r6 = r5.dvi();
        r5.qam(null);
        return r6;
    L5:
        Bitmap r7 = this.jdl.get(r3).dvi();
        nf(r3, r4);
        return r7;
    }

    public Bitmap qam(String r8) {
        nih r3 = this.jdl.get(r8);
        if (r3 != null) goto L5;
        return null;
    L5:
        Bitmap r4 = r3.dvi();
        if (r4 == null) goto L8;
        return r4;
    L8:
        sh r5 = this.sh;
        if (r5 != null) goto L11;
        Context r6 = this.nf;
        if (r6 != null) goto L15;
        return null;
    L15:
        String r7 = r3.xi();
        BitmapFactory.Options r9 = new BitmapFactory.Options();
        r9.inScaled = true;
        r9.inDensity = 160;
        if (r7.startsWith("data:") == true) goto L18;
    L41:
    L40:
        return null;
    L25:
        if (TextUtils.isEmpty(this.lej) == true) goto L39;
        InputStream r10 = r6.getAssets().open(this.lej + r7);     // Catch: IOException -> L40
        Bitmap r11 = BitmapFactory.decodeStream(r10, null, r9);     // Catch: Throwable -> L33 IllegalArgumentException -> L36
        wc.qam(r10);
        if (r11 != null) goto L32;
        return null;
    L32:
        return nf(r8, wc.qam(r11, r3.qam(), r3.nf()));
    L36:
        wc.qam(r10);
        return null;
    L33:
        th = move-exception;
        wc.qam(r10);
        throw th;
    L39:
        throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");     // Catch: IOException -> L40
    L18:
        if (r7.indexOf("base64,") <= 0) goto L41;
        byte[] r12 = Base64.decode(r7.substring(r7.indexOf(44) + 1), 0);     // Catch: IllegalArgumentException -> L23
        return nf(r8, BitmapFactory.decodeByteArray(r12, 0, r12.length, r9));
    L23:
        return null;
    L11:
        return r5.qam(r3);
    }

    public boolean qam(Context r3) {
        if (r3 != null) goto L6;
        if (this.nf != null) goto L6;
        return true;
    L6:
        if (this.nf.equals(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }
}
