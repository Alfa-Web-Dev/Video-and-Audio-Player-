package androidx.media3.effect;

import androidx.media3.common.GlObjectsProvider;
import androidx.media3.common.GlTextureInfo;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class PassthroughShaderProgram implements GlShaderProgram {
    private GlShaderProgram.ErrorListener errorListener;
    private Executor errorListenerExecutor;
    private GlShaderProgram.InputListener inputListener;
    private GlShaderProgram.OutputListener outputListener;
    private boolean released;
    private int texIdInUse;

    public PassthroughShaderProgram() {
        this.inputListener = new AnonymousClass1(this);
        this.outputListener = new AnonymousClass2(this);
        this.errorListener = new p3();
        this.errorListenerExecutor = MoreExecutors.a();
        this.texIdInUse = -1;
    }

    public static /* synthetic */ void a(PassthroughShaderProgram r3, Exception r4) {
        r3.errorListener.onError(VideoFrameProcessingException.from(r4));
    }

    public static /* synthetic */ void b(VideoFrameProcessingException r3) {
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void flush() {
        this.texIdInUse = -1;
        this.inputListener.onFlush();
        this.inputListener.onReadyToAcceptInputFrame();
    }

    protected final GlShaderProgram.InputListener getInputListener() {
        return this.inputListener;
    }

    protected final void onError(final Exception r3) {
        this.errorListenerExecutor.execute(new q3(this, r3));
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void queueInputFrame(GlObjectsProvider r3, GlTextureInfo r4, long r5) {
        this.texIdInUse = r4.texId;
        this.outputListener.onOutputFrameAvailable(r4, r5);
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void release() throws VideoFrameProcessingException {
        this.released = true;
        this.texIdInUse = -1;
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void releaseOutputFrame(GlTextureInfo r3) {
        if (r3.texId != this.texIdInUse) goto L5;
    L8:
        boolean r4 = true;
    L9:
        Preconditions.z(r4);
        this.texIdInUse = -1;
        this.inputListener.onInputFrameProcessed(r3);
        this.inputListener.onReadyToAcceptInputFrame();
        return;
    L5:
        if (this.released == true) goto L8;
        r4 = false;
        goto L9
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void setErrorListener(Executor r3, GlShaderProgram.ErrorListener r4) {
        this.errorListenerExecutor = r3;
        this.errorListener = r4;
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void setInputListener(GlShaderProgram.InputListener r3) {
        this.inputListener = r3;
        if (this.texIdInUse != (-1)) goto L6;
        r3.onReadyToAcceptInputFrame();
        return;
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void setOutputListener(GlShaderProgram.OutputListener r3) {
        this.outputListener = r3;
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void signalEndOfCurrentInputStream() {
        this.outputListener.onCurrentOutputStreamEnded();
    }
}
