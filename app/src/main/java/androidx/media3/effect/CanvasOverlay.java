package androidx.media3.effect;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import androidx.annotation.Nullable;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class CanvasOverlay extends BitmapOverlay {
    private volatile int height;

    @Nullable
    private Bitmap lastBitmap;
    private Canvas lastCanvas;
    private final boolean useInputFrameSize;
    private volatile int width;

    public CanvasOverlay(boolean r3) {
        this.useInputFrameSize = r3;
    }

    @Override // androidx.media3.effect.TextureOverlay
    public void configure(Size r3) {
        super.configure(r3);
        if (this.useInputFrameSize == false) goto L6;
        setCanvasSize(r3.getWidth(), r3.getHeight());
        return;
    }

    @Override // androidx.media3.effect.BitmapOverlay
    public Bitmap getBitmap(long r4) {
        Bitmap r3 = this.lastBitmap;
        if (r3 != null) goto L5;
    L8:
        this.lastBitmap = Bitmap.createBitmap(this.width, this.height, Bitmap.Config.ARGB_8888);
        this.lastCanvas = new Canvas(this.lastBitmap);
    L9:
        onDraw((Canvas) Preconditions.t(this.lastCanvas), r4);
        return (Bitmap) Preconditions.t(this.lastBitmap);
    L5:
        if (r3.getWidth() != this.width) goto L8;
        if (this.lastBitmap.getHeight() == this.height) goto L9;
        goto L8
    }

    public abstract void onDraw(Canvas r3, long r4);

    @Override // androidx.media3.effect.BitmapOverlay, androidx.media3.effect.TextureOverlay
    public void release() throws VideoFrameProcessingException {
        super.release();
        Bitmap r3 = this.lastBitmap;
        if (r3 == null) goto L6;
        r3.recycle();
        this.lastBitmap = null;
        return;
    }

    public void setCanvasSize(int r3, int r4) {
        this.width = r3;
        this.height = r4;
    }
}
