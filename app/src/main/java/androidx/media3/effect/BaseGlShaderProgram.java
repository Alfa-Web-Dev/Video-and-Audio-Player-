package androidx.media3.effect;

import androidx.annotation.CallSuper;
import androidx.media3.common.GlObjectsProvider;
import androidx.media3.common.GlTextureInfo;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.UnstableApi;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class BaseGlShaderProgram implements GlShaderProgram {
    private static final String TAG = "BaseGlShaderProgram";
    private GlShaderProgram.ErrorListener errorListener;
    private Executor errorListenerExecutor;
    private int inputHeight;
    private GlShaderProgram.InputListener inputListener;
    private int inputWidth;
    private GlShaderProgram.OutputListener outputListener;
    protected final TexturePool outputTexturePool;

    public BaseGlShaderProgram(boolean r3, int r4) {
        this.outputTexturePool = new TexturePool(r3, r4);
        this.inputListener = new AnonymousClass1(this);
        this.outputListener = new AnonymousClass2(this);
        this.errorListener = new a();
        this.errorListenerExecutor = MoreExecutors.a();
        this.inputWidth = -1;
        this.inputHeight = -1;
    }

    public static /* synthetic */ void a(BaseGlShaderProgram r3, Exception r4) {
        r3.errorListener.onError(VideoFrameProcessingException.from(r4));
    }

    public static /* synthetic */ void b(BaseGlShaderProgram r3, Exception r4) {
        r3.errorListener.onError(VideoFrameProcessingException.from(r4));
    }

    public static /* synthetic */ void c(VideoFrameProcessingException r3) {
        Log.e(TAG, "Exception caught by default BaseGlShaderProgram errorListener.", r3);
    }

    public abstract Size configure(int r3, int r4) throws VideoFrameProcessingException;

    public abstract void drawFrame(int r3, long r4) throws VideoFrameProcessingException;

    @Override // androidx.media3.effect.GlShaderProgram
    @CallSuper
    public void flush() {
        this.outputTexturePool.freeAllTextures();
        this.inputListener.onFlush();
        int r3 = 0;
    L4:
        if (r3 >= this.outputTexturePool.capacity()) goto L6;
        this.inputListener.onReadyToAcceptInputFrame();
        r3 = r3 + 1;
        goto L4
    }

    protected final GlShaderProgram.InputListener getInputListener() {
        return this.inputListener;
    }

    protected final GlShaderProgram.OutputListener getOutputListener() {
        return this.outputListener;
    }

    protected final void onError(final Exception r3) {
        this.errorListenerExecutor.execute(new c(this, r3));
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void queueInputFrame(GlObjectsProvider r4, GlTextureInfo r5, long r6) {
    L11:
        e = e;
    L19:
        this.errorListenerExecutor.execute(new b(this, e));
        return;
    L9:
        e = e;
        goto L19
    L3:
        if (this.inputWidth == r5.width) goto L5;
    L13:
        int r3 = r5.width;     // Catch: GlUtil.GlException -> L9 VideoFrameProcessingException -> L11
        this.inputWidth = r3;     // Catch: GlUtil.GlException -> L9 VideoFrameProcessingException -> L11
        int r7 = r5.height;     // Catch: GlUtil.GlException -> L9 VideoFrameProcessingException -> L11
        this.inputHeight = r7;     // Catch: GlUtil.GlException -> L9 VideoFrameProcessingException -> L11
        Size r8 = configure(r3, r7);     // Catch: GlUtil.GlException -> L9 VideoFrameProcessingException -> L11
        this.outputTexturePool.ensureConfigured(r4, r8.getWidth(), r8.getHeight());     // Catch: GlUtil.GlException -> L9 VideoFrameProcessingException -> L11
    L14:
        GlTextureInfo r9 = this.outputTexturePool.useTexture();     // Catch: GlUtil.GlException -> L9 VideoFrameProcessingException -> L11
        GlUtil.focusFramebufferUsingCurrentContext(r9.fboId, r9.width, r9.height);     // Catch: GlUtil.GlException -> L9 VideoFrameProcessingException -> L11
        if (shouldClearTextureBuffer() == false) goto L17;
        GlUtil.clearFocusedBuffers();     // Catch: GlUtil.GlException -> L9 VideoFrameProcessingException -> L11
    L17:
        drawFrame(r5.texId, r6);     // Catch: GlUtil.GlException -> L9 VideoFrameProcessingException -> L11
        this.inputListener.onInputFrameProcessed(r5);     // Catch: GlUtil.GlException -> L9 VideoFrameProcessingException -> L11
        this.outputListener.onOutputFrameAvailable(r9, r6);     // Catch: GlUtil.GlException -> L9 VideoFrameProcessingException -> L11
        return;
    L5:
        if (this.inputHeight != r5.height) goto L13;
        if (this.outputTexturePool.isConfigured() == true) goto L14;
        goto L14
    }

    @Override // androidx.media3.effect.GlShaderProgram
    @CallSuper
    public void release() throws VideoFrameProcessingException {
        this.outputTexturePool.deleteAllTextures();     // Catch: GlUtil.GlException -> L4
        return;
    L4:
        e = move-exception;
        throw new VideoFrameProcessingException(e);
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void releaseOutputFrame(GlTextureInfo r3) {
        if (this.outputTexturePool.isUsingTexture(r3) == true) goto L5;
        return;
    L5:
        this.outputTexturePool.freeTexture(r3);
        this.inputListener.onReadyToAcceptInputFrame();
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void setErrorListener(Executor r3, GlShaderProgram.ErrorListener r4) {
        this.errorListenerExecutor = r3;
        this.errorListener = r4;
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void setInputListener(GlShaderProgram.InputListener r3) {
        this.inputListener = r3;
        int r4 = 0;
    L4:
        if (r4 >= this.outputTexturePool.freeTextureCount()) goto L6;
        r3.onReadyToAcceptInputFrame();
        r4 = r4 + 1;
        goto L4
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void setOutputListener(GlShaderProgram.OutputListener r3) {
        this.outputListener = r3;
    }

    public boolean shouldClearTextureBuffer() {
        return true;
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void signalEndOfCurrentInputStream() {
        this.outputListener.onCurrentOutputStreamEnded();
    }
}
