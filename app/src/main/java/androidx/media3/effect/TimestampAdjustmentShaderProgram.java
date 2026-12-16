package androidx.media3.effect;

import androidx.annotation.Nullable;
import androidx.media3.common.GlObjectsProvider;
import androidx.media3.common.GlTextureInfo;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class TimestampAdjustmentShaderProgram implements GlShaderProgram {
    private GlShaderProgram.InputListener inputListener;

    @Nullable
    private GlTextureInfo inputTexture;
    private GlShaderProgram.OutputListener outputListener;
    private final AtomicInteger pendingCallbacksCount;
    private final AtomicBoolean pendingEndOfStream;
    private final TimestampAdjustment.TimestampMap timestampMap;

    public TimestampAdjustmentShaderProgram(TimestampAdjustment.TimestampMap r3) {
        this.inputListener = new AnonymousClass1(this);
        this.outputListener = new AnonymousClass2(this);
        this.timestampMap = r3;
        this.pendingCallbacksCount = new AtomicInteger();
        this.pendingEndOfStream = new AtomicBoolean();
    }

    public static /* synthetic */ void a(TimestampAdjustmentShaderProgram r3, long r4) {
        r3.onOutputTimeAvailable(r4);
    }

    private void onOutputTimeAvailable(long r3) {
        this.outputListener.onOutputFrameAvailable((GlTextureInfo) Preconditions.t(this.inputTexture), r3);
        if (this.pendingEndOfStream.get() == false) goto L5;
        this.outputListener.onCurrentOutputStreamEnded();
        this.pendingEndOfStream.set(false);
    L5:
        this.pendingCallbacksCount.decrementAndGet();
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void flush() {
        throw new UnsupportedOperationException("This effect is not supported for previewing.");
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void queueInputFrame(GlObjectsProvider r3, GlTextureInfo r4, long r5) {
        this.inputTexture = r4;
        this.timestampMap.calculateOutputTimeUs(r5, new f4(this));
        this.pendingCallbacksCount.incrementAndGet();
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void release() throws VideoFrameProcessingException {
        this.inputTexture = null;
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void releaseOutputFrame(GlTextureInfo r3) {
        if (r3.texId != ((GlTextureInfo) Preconditions.t(this.inputTexture)).texId) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.z(r4);
        this.inputListener.onInputFrameProcessed(r3);
        this.inputListener.onReadyToAcceptInputFrame();
        return;
    L5:
        r4 = false;
        goto L6
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void setErrorListener(Executor r3, GlShaderProgram.ErrorListener r4) {
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void setInputListener(GlShaderProgram.InputListener r3) {
        this.inputListener = r3;
        if (this.inputTexture != null) goto L6;
        r3.onReadyToAcceptInputFrame();
        return;
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void setOutputListener(GlShaderProgram.OutputListener r3) {
        this.outputListener = r3;
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void signalEndOfCurrentInputStream() {
        if (this.pendingCallbacksCount.get() != 0) goto L6;
        this.outputListener.onCurrentOutputStreamEnded();
        return;
    L6:
        this.pendingEndOfStream.set(true);
    }
}
