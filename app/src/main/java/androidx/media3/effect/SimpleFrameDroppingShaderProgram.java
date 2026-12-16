package androidx.media3.effect;

import androidx.media3.common.GlObjectsProvider;
import androidx.media3.common.GlTextureInfo;
import androidx.media3.common.VideoFrameProcessingException;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class SimpleFrameDroppingShaderProgram extends PassthroughShaderProgram {
    private int framesReceived;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f20799n;

    public SimpleFrameDroppingShaderProgram(float r3, float r4) {
        int r5 = Math.round(r3 / r4);
        this.f20799n = r5;
        boolean r6 = true;
        if (r5 >= 1) goto L6;
        r6 = false;
    L6:
        Preconditions.e(r6, "The input frame rate should be greater than the target frame rate.");
    }

    @Override // androidx.media3.effect.PassthroughShaderProgram, androidx.media3.effect.GlShaderProgram
    public void flush() {
        super.flush();
        this.framesReceived = 0;
    }

    @Override // androidx.media3.effect.PassthroughShaderProgram, androidx.media3.effect.GlShaderProgram
    public void queueInputFrame(GlObjectsProvider r3, GlTextureInfo r4, long r5) {
        if ((this.framesReceived % this.f20799n) != 0) goto L5;
        super.queueInputFrame(r3, r4, r5);
    L6:
        this.framesReceived++;
        return;
    L5:
        getInputListener().onInputFrameProcessed(r4);
        getInputListener().onReadyToAcceptInputFrame();
        goto L6
    }

    @Override // androidx.media3.effect.PassthroughShaderProgram, androidx.media3.effect.GlShaderProgram
    public void release() throws VideoFrameProcessingException {
        super.release();
        this.framesReceived = 0;
    }

    @Override // androidx.media3.effect.PassthroughShaderProgram, androidx.media3.effect.GlShaderProgram
    public void signalEndOfCurrentInputStream() {
        super.signalEndOfCurrentInputStream();
        this.framesReceived = 0;
    }
}
