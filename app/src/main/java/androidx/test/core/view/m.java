package androidx.test.core.view;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Window;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class m {
    public static /* bridge */ /* synthetic */ void a(Window r3, Rect r4, Bitmap r5, PixelCopy.OnPixelCopyFinishedListener r6, Handler r7) {
        PixelCopy.request(r3, r4, r5, r6, r7);
    }
}
