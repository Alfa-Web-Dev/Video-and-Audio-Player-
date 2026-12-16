package i;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class k {
    public static /* bridge */ /* synthetic */ Bitmap a(HardwareBuffer r3, ColorSpace r4) {
        return Bitmap.wrapHardwareBuffer(r3, r4);
    }
}
