package androidx.media3.datasource;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.UnstableApi;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class BitmapUtil {
    private BitmapUtil() {
    }

    public static Bitmap decode(byte[] r10, int r11, @Nullable BitmapFactory.Options r12, int r13) throws IOException {
        if (r13 == (-1)) goto L9;
        if (r12 != null) goto L6;
        r12 = new BitmapFactory.Options();
    L6:
        r12.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(r10, 0, r11, r12);
        int r3 = Math.max(r12.outWidth, r12.outHeight);
        r12.inJustDecodeBounds = false;
        r12.inSampleSize = 1;
    L7:
        if (r3 <= r13) goto L9;
        r12.inSampleSize *= 2;
        r3 = r3 / 2;
    L9:
        Bitmap r4 = BitmapFactory.decodeByteArray(r10, 0, r11, r12);
        if (r12 == null) goto L12;
        r12.inSampleSize = 1;
    L12:
        if (r4 == null) goto L28;
        ByteArrayInputStream r14 = new ByteArrayInputStream(r10);
        ExifInterface r15 = new ExifInterface(r14);     // Catch: Throwable -> L20
        r14.close();
        int r16 = r15.getRotationDegrees();
        if (r16 == 0) goto L19;
        Matrix r8 = new Matrix();
        r8.postRotate(r16);
        return Bitmap.createBitmap(r4, 0, 0, r4.getWidth(), r4.getHeight(), r8, false);
    L19:
        return r4;
    L20:
        th = move-exception;
        r14.close();     // Catch: Throwable -> L24
        throw th;
    L24:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L28:
        throw ParserException.createForMalformedContainer("Could not decode image data", new IllegalStateException());
    }

    public static Bitmap makeShared(Bitmap r3) {
        if (Build.VERSION.SDK_INT >= 31) goto L5;
        return r3;
    L5:
        return a.a(r3);
    }
}
