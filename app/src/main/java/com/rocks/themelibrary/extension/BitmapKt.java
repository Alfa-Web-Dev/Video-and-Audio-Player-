package com.rocks.themelibrary.extension;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/graphics/Bitmap;", "Landroid/content/Context;", "context", "", "a", "(Landroid/graphics/Bitmap;Landroid/content/Context;)Ljava/lang/String;", "themelibrary_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BitmapKt {
    public static final String a(Bitmap r6, Context r7) {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();     // Catch: Throwable -> L6
        if (r6 == null) goto L8;
        r6.compress(Bitmap.CompressFormat.JPEG, 80, r3);     // Catch: Throwable -> L6
    L8:
        if (r7 == null) goto L12;
        File r8 = r7.getCacheDir();     // Catch: Throwable -> L6
        if (r8 == null) goto L12;
        String r9 = r8.getAbsolutePath();     // Catch: Throwable -> L6
    L13:
        File r10 = new File(r9 + "/.saveVideosFromInternetVp");     // Catch: Throwable -> L6
        if (r10.exists() == true) goto L16;
        r10.mkdir();     // Catch: Throwable -> L6
    L16:
        File r11 = new File(r10.getAbsolutePath() + File.separator + System.currentTimeMillis() + ".jpeg");     // Catch: Throwable -> L6
        r11.createNewFile();     // Catch: Throwable -> L21
        FileOutputStream r12 = new FileOutputStream(r11);     // Catch: Throwable -> L21
        r12.write(r3.toByteArray());     // Catch: Throwable -> L21
        r12.close();     // Catch: Throwable -> L21
    L18:
        if (r11 != null) goto L20;
        return null;
    L20:
        return r11.getAbsolutePath();
    L12:
        r9 = null;
    L6:
        r11 = null;
        goto L18
    }
}
