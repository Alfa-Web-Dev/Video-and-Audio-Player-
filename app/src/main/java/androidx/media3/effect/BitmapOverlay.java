package androidx.media3.effect;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.opengl.Matrix;
import androidx.annotation.Nullable;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class BitmapOverlay extends TextureOverlay {
    private final float[] flipVerticallyMatrix;

    @Nullable
    private Bitmap lastBitmap;
    private int lastBitmapGenerationId;
    private int lastTextureId;

    public BitmapOverlay() {
        float[] r3 = GlUtil.create4x4IdentityMatrix();
        Matrix.scaleM(r3, 0, 1.0f, -1.0f, 1.0f);
        this.flipVerticallyMatrix = r3;
        this.lastTextureId = -1;
    }

    public static BitmapOverlay createStaticBitmapOverlay(final Bitmap r3) {
        return new AnonymousClass1(r3);
    }

    public abstract Bitmap getBitmap(long r3) throws VideoFrameProcessingException;

    @Override // androidx.media3.effect.TextureOverlay
    public int getTextureId(long r3) throws VideoFrameProcessingException {
        Bitmap r4 = getBitmap(r3);
        int r5 = r4.getGenerationId();
        if (r4 == this.lastBitmap) goto L5;
    L6:
        this.lastBitmap = r4;
        this.lastBitmapGenerationId = r5;
    L10:
        e = move-exception;
        throw new VideoFrameProcessingException(e);
    L8:
        if (this.lastTextureId != (-1)) goto L12;
        this.lastTextureId = GlUtil.generateTexture();     // Catch: GlUtil.GlException -> L10
    L12:
        GlUtil.setTexture(this.lastTextureId, r4);     // Catch: GlUtil.GlException -> L10
    L14:
        return this.lastTextureId;
    L5:
        if (r5 == this.lastBitmapGenerationId) goto L14;
        goto L6
    }

    @Override // androidx.media3.effect.TextureOverlay
    public Size getTextureSize(long r3) {
        return new Size(((Bitmap) Preconditions.t(this.lastBitmap)).getWidth(), ((Bitmap) Preconditions.t(this.lastBitmap)).getHeight());
    }

    @Override // androidx.media3.effect.TextureOverlay
    public float[] getVertexTransformation(long r3) {
        return this.flipVerticallyMatrix;
    }

    @Override // androidx.media3.effect.TextureOverlay
    public void release() throws VideoFrameProcessingException {
        super.release();
        this.lastBitmap = null;
        int r3 = this.lastTextureId;
        if (r3 != (-1)) goto L11;
    L9:
        this.lastTextureId = -1;
        return;
    L11:
        GlUtil.deleteTexture(r3);     // Catch: GlUtil.GlException -> L6
    L6:
        e = move-exception;
        throw new VideoFrameProcessingException(e);
    }

    public static BitmapOverlay createStaticBitmapOverlay(final Bitmap r3, final StaticOverlaySettings r4) {
        return new AnonymousClass2(r3, r4);
    }

    public static BitmapOverlay createStaticBitmapOverlay(final Context r3, final Uri r4, final StaticOverlaySettings r5) {
        return new AnonymousClass3(r3, r4, r5);
    }
}
