package com.yalantis.ucrop.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yalantis.ucrop.callback.BitmapLoadCallback;
import com.yalantis.ucrop.task.BitmapLoadTask;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class BitmapLoadUtils {
    private static final String TAG = "BitmapLoadUtils";

    public BitmapLoadUtils() {
    }

    public static int calculateInSampleSize(@NonNull BitmapFactory.Options r3, int r4, int r5) {
        int r6 = r3.outHeight;
        int r7 = r3.outWidth;
        int r8 = 1;
        if (r6 > r5) goto L8;
        if (r7 > r4) goto L8;
        return 1;
    L8:
        if ((r6 / r8) > r5) goto L13;
        if ((r7 / r8) > r4) goto L13;
        return r8;
    L13:
        r8 = r8 * 2;
        goto L8
    }

    public static int calculateMaxBitmapSize(@NonNull Context r7) {
        WindowManager r8 = (WindowManager) r7.getSystemService("window");
        Point r3 = new Point();
        if (r8 == null) goto L5;
        r8.getDefaultDisplay().getSize(r3);
    L5:
        int r9 = (int) Math.sqrt(Math.pow(r3.x, 2.0d) + Math.pow(r3.y, 2.0d));
        Canvas r4 = new Canvas();
        int r5 = Math.min(r4.getMaximumBitmapWidth(), r4.getMaximumBitmapHeight());
        if (r5 <= 0) goto L8;
        r9 = Math.min(r9, r5);
    L8:
        int r6 = EglUtils.getMaxTextureSize();
        if (r6 <= 0) goto L11;
        r9 = Math.min(r9, r6);
    L11:
        Log.d(TAG, "maxBitmapSize: " + r9);
        return r9;
    }

    public static void close(@Nullable Closeable r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if ((r3 instanceof Closeable) == false) goto L11;
        r3.close();     // Catch: IOException -> L7
        return;
    L12:
        return;
    }

    public static void decodeBitmapInBackground(@NonNull Context r7, @NonNull Uri r8, @Nullable Uri r9, int r10, int r11, BitmapLoadCallback r12) {
        new BitmapLoadTask(r7, r8, r9, r10, r11, r12).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public static int exifToDegrees(int r3) {
        switch(r3) {
            case 3: goto L9;
            case 4: goto L9;
            case 5: goto L7;
            case 6: goto L7;
            case 7: goto L5;
            case 8: goto L5;
            default: goto L3;
        };
    L3:
        return 0;
    L5:
        return 270;
    L7:
        return 90;
    L9:
        return 180;
    }

    public static int exifToTranslation(int r3) {
        if (r3 != 2) goto L5;
        return -1;
    L5:
        if (r3 != 7) goto L7;
        return -1;
    L7:
        if (r3 != 4) goto L9;
        return -1;
    L9:
        if (r3 == 5) goto L16;
        return 1;
    L16:
        return -1;
    }

    public static int getExifOrientation(@NonNull Context r3, @NonNull Uri r4) {
        int r5 = 0;
        InputStream r6 = r3.getContentResolver().openInputStream(r4);     // Catch: IOException -> L8
        if (r6 != null) goto L6;
        return 0;
    L6:
        r5 = new ImageHeaderParser(r6).getOrientation();     // Catch: IOException -> L8
        close(r6);     // Catch: IOException -> L8
        return r5;
    L8:
        e = move-exception;
        Log.e(TAG, "getExifOrientation: " + r4.toString(), e);
        return r5;
    }

    public static Bitmap transformBitmap(@NonNull Bitmap r8, @NonNull Matrix r9) {
        Bitmap r3 = r8;
        Bitmap r10 = Bitmap.createBitmap(r3, 0, 0, r8.getWidth(), r8.getHeight(), r9, true);     // Catch: OutOfMemoryError -> L8
        if (r3.sameAs(r10) == true) goto L7;
        return r10;
    L7:
        return r3;
    L8:
        e = e;
    L12:
        Log.e(TAG, "transformBitmap: ", e);
        return r3;
    L10:
        e = e;
        r3 = r8;
        goto L12
    }
}
