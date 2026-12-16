package androidx.media3.effect;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.media3.common.GlObjectsProvider;
import androidx.media3.common.GlTextureInfo;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Size;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class DefaultFrameDroppingShaderProgram extends FrameCacheGlShaderProgram {
    private int framesReceived;
    private long lastQueuedPresentationTimeUs;
    private long previousPresentationTimeUs;

    @Nullable
    private GlTextureInfo previousTexture;
    private final long targetFrameDeltaUs;
    private final boolean useHdr;

    public DefaultFrameDroppingShaderProgram(Context r3, boolean r4, float r5) throws VideoFrameProcessingException {
        super(r3, 1, r4);
        this.useHdr = r4;
        this.targetFrameDeltaUs = (long) (1000000.0f / r5);
        this.lastQueuedPresentationTimeUs = -9223372036854775807L;
        this.previousPresentationTimeUs = -9223372036854775807L;
    }

    private void copyTextureToPreviousFrame(GlObjectsProvider r4, GlTextureInfo r5, long r6) {
    L7:
        e = e;
    L16:
        onError(e);
        return;
    L5:
        e = e;
        goto L16
    L3:
        if (this.previousTexture != null) goto L9;
        this.previousTexture = r4.createBuffersForTexture(GlUtil.createTexture(r5.width, r5.height, this.useHdr), r5.width, r5.height);     // Catch: GlUtil.GlException -> L5 VideoFrameProcessingException -> L7
    L9:
        GlTextureInfo r3 = (GlTextureInfo) Preconditions.t(this.previousTexture);     // Catch: GlUtil.GlException -> L5 VideoFrameProcessingException -> L7
        if (r3.height == r5.height) goto L12;
    L13:
        r3.release();     // Catch: GlUtil.GlException -> L5 VideoFrameProcessingException -> L7
        r3 = r4.createBuffersForTexture(GlUtil.createTexture(r5.width, r5.height, this.useHdr), r5.width, r5.height);     // Catch: GlUtil.GlException -> L5 VideoFrameProcessingException -> L7
    L14:
        GlUtil.focusFramebufferUsingCurrentContext(r3.fboId, r3.width, r3.height);     // Catch: GlUtil.GlException -> L5 VideoFrameProcessingException -> L7
        GlUtil.clearFocusedBuffers();     // Catch: GlUtil.GlException -> L5 VideoFrameProcessingException -> L7
        drawFrame(r5.texId, r6);     // Catch: GlUtil.GlException -> L5 VideoFrameProcessingException -> L7
        this.previousPresentationTimeUs = r6;     // Catch: GlUtil.GlException -> L5 VideoFrameProcessingException -> L7
        this.previousTexture = r3;     // Catch: GlUtil.GlException -> L5 VideoFrameProcessingException -> L7
        return;
    L12:
        if (r3.width == r5.width) goto L14;
        goto L13
    }

    private void queuePreviousFrame(GlObjectsProvider r5) {
        GlTextureInfo r3 = (GlTextureInfo) Preconditions.t(this.previousTexture);     // Catch: Throwable -> L4 VideoFrameProcessingException -> L6
        Size r4 = configure(r3.width, r3.height);     // Catch: Throwable -> L4 VideoFrameProcessingException -> L6
        this.outputTexturePool.ensureConfigured(r5, r4.getWidth(), r4.getHeight());     // Catch: Throwable -> L4 VideoFrameProcessingException -> L6
        GlTextureInfo r6 = this.outputTexturePool.useTexture();     // Catch: Throwable -> L4 VideoFrameProcessingException -> L6
        GlUtil.focusFramebufferUsingCurrentContext(r6.fboId, r6.width, r6.height);     // Catch: Throwable -> L4 VideoFrameProcessingException -> L6
        GlUtil.clearFocusedBuffers();     // Catch: Throwable -> L4 VideoFrameProcessingException -> L6
        drawFrame(r3.texId, this.previousPresentationTimeUs);     // Catch: Throwable -> L4 VideoFrameProcessingException -> L6
        getOutputListener().onOutputFrameAvailable(r6, this.previousPresentationTimeUs);     // Catch: Throwable -> L4 VideoFrameProcessingException -> L6
        this.lastQueuedPresentationTimeUs = this.previousPresentationTimeUs;     // Catch: Throwable -> L4 VideoFrameProcessingException -> L6
        return;
    L4:
        e = move-exception;
        onError(e);
    }

    private void reset() {
        GlTextureInfo r3 = this.previousTexture;     // Catch: GlUtil.GlException -> L6
        if (r3 == null) goto L8;
        r3.release();     // Catch: GlUtil.GlException -> L6
    L8:
        this.lastQueuedPresentationTimeUs = -9223372036854775807L;
        this.previousPresentationTimeUs = -9223372036854775807L;
        this.framesReceived = 0;
        return;
    L6:
        e = move-exception;
        onError(e);
        goto L8
    }

    private boolean shouldQueuePreviousFrame(long r6) {
        if (this.framesReceived != 2) goto L5;
        return false;
    L5:
        long r3 = this.previousPresentationTimeUs;
        long r4 = this.lastQueuedPresentationTimeUs;
        long r7 = r6 - r4;
        if (Math.abs((r3 - r4) - this.targetFrameDeltaUs) >= Math.abs(r7 - this.targetFrameDeltaUs)) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // androidx.media3.effect.BaseGlShaderProgram, androidx.media3.effect.GlShaderProgram
    public void flush() {
        super.flush();
        reset();
    }

    @Override // androidx.media3.effect.BaseGlShaderProgram, androidx.media3.effect.GlShaderProgram
    public void queueInputFrame(GlObjectsProvider r3, GlTextureInfo r4, long r5) {
        int r6 = this.framesReceived + 1;
        this.framesReceived = r6;
        if (r6 != 1) goto L7;
        copyTextureToPreviousFrame(r3, r4, r5);
        queuePreviousFrame(r3);
        getInputListener().onInputFrameProcessed(r4);
        getInputListener().onReadyToAcceptInputFrame();
        return;
    L7:
        if (shouldQueuePreviousFrame(r5) == false) goto L9;
        queuePreviousFrame(r3);
    L9:
        copyTextureToPreviousFrame(r3, r4, r5);
        getInputListener().onInputFrameProcessed(r4);
        if (this.outputTexturePool.freeTextureCount() <= 0) goto L13;
        getInputListener().onReadyToAcceptInputFrame();
        return;
    }

    @Override // androidx.media3.effect.FrameCacheGlShaderProgram, androidx.media3.effect.BaseGlShaderProgram, androidx.media3.effect.GlShaderProgram
    public void release() throws VideoFrameProcessingException {
        super.release();
        GlTextureInfo r3 = this.previousTexture;     // Catch: GlUtil.GlException -> L7
        if (r3 == null) goto L9;
        r3.release();     // Catch: GlUtil.GlException -> L7
        return;
    L9:
        return;
    L7:
        e = move-exception;
        throw new VideoFrameProcessingException(e);
    }

    @Override // androidx.media3.effect.BaseGlShaderProgram, androidx.media3.effect.GlShaderProgram
    public void signalEndOfCurrentInputStream() {
        super.signalEndOfCurrentInputStream();
        reset();
    }
}
