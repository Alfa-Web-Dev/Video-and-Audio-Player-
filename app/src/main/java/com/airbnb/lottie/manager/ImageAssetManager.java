package com.airbnb.lottie.manager;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ImageAssetManager {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f22785e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f22787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageAssetDelegate f22788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f22789d;

    static {
        f22785e = new Object();
    }

    public ImageAssetManager(Drawable.Callback r3, String r4, ImageAssetDelegate r5, Map r6) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
    L7:
        this.f22787b = r4;
    L8:
        this.f22789d = r6;
        d(r5);
        if ((r3 instanceof View) == true) goto L12;
        this.f22786a = null;
        return;
    L12:
        this.f22786a = ((View) r3).getContext().getApplicationContext();
        return;
    L5:
        if (r4.charAt(r4.length() - 1) == '/') goto L7;
        this.f22787b = r4 + '/';
        goto L8
    }

    private Bitmap c(String r3, Bitmap r4) {
        Object r5 = f22785e;
        monitor-enter(r5);
        ((LottieImageAsset) this.f22789d.get(r3)).g(r4);     // Catch: Throwable -> L7
        monitor-exit(r5);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public Bitmap a(String r8) {
        LottieImageAsset r3 = (LottieImageAsset) this.f22789d.get(r8);
        if (r3 != null) goto L5;
        return null;
    L5:
        Bitmap r4 = r3.b();
        if (r4 == null) goto L8;
        return r4;
    L8:
        ImageAssetDelegate r5 = this.f22788c;
        if (r5 == null) goto L14;
        Bitmap r6 = r5.a(r3);
        if (r6 == null) goto L13;
        c(r8, r6);
    L13:
        return r6;
    L14:
        Context r7 = this.f22786a;
        if (r7 != null) goto L17;
        return null;
    L17:
        String r9 = r3.c();
        BitmapFactory.Options r10 = new BitmapFactory.Options();
        r10.inScaled = true;
        r10.inDensity = 160;
        if (r9.startsWith("data:") == true) goto L20;
    L50:
    L40:
        e = move-exception;
        Logger.d("Unable to open asset.", e);
        return null;
    L29:
        if (TextUtils.isEmpty(this.f22787b) == true) goto L43;
        Bitmap r11 = BitmapFactory.decodeStream(r7.getAssets().open(this.f22787b + r9), null, r10);     // Catch: IllegalArgumentException -> L37
        if (r11 != null) goto L36;
        Logger.c("Decoded image `" + r8 + "` is null.");
        return null;
    L36:
        return c(r8, Utils.m(r11, r3.f(), r3.d()));
    L37:
        e = move-exception;
        Logger.d("Unable to decode image `" + r8 + "`.", e);
        return null;
    L43:
        throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");     // Catch: IOException -> L40
    L20:
        if (r9.indexOf("base64,") <= 0) goto L50;
        byte[] r12 = Base64.decode(r9.substring(r9.indexOf(44) + 1), 0);     // Catch: IllegalArgumentException -> L25
        return c(r8, Utils.m(BitmapFactory.decodeByteArray(r12, 0, r12.length, r10), r3.f(), r3.d()));
    L25:
        e = move-exception;
        Logger.d("data URL did not have correct base64 format.", e);
        return null;
    }

    public boolean b(Context r4) {
        if (r4 != null) goto L9;
        if (this.f22786a != null) goto L7;
        return true;
    L7:
        return false;
    L9:
        if ((this.f22786a instanceof Application) == false) goto L12;
        r4 = r4.getApplicationContext();
    L12:
        if (r4 != this.f22786a) goto L14;
        return true;
    L14:
        return false;
    }

    public void d(ImageAssetDelegate r3) {
        this.f22788c = r3;
    }
}
