package androidx.media3.effect;

import android.content.Context;
import androidx.media3.common.GlObjectsProvider;
import androidx.media3.common.GlTextureInfo;
import androidx.media3.common.VideoFrameProcessingException;
import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class TimestampWrapperShaderProgram implements GlShaderProgram, GlShaderProgram.InputListener {
    private final GlShaderProgram copyShaderProgram;
    private final long endTimeUs;
    private int pendingCopyGlShaderProgramFrames;
    private int pendingWrappedGlShaderProgramFrames;
    private final long startTimeUs;
    private final GlShaderProgram wrappedShaderProgram;
    private final WrappedShaderProgramInputListener wrappedShaderProgramInputListener;

    /* JADX INFO: renamed from: androidx.media3.effect.TimestampWrapperShaderProgram$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class WrappedShaderProgramInputListener implements GlShaderProgram.InputListener {
        private boolean forwardCalls;
        private GlShaderProgram.InputListener listener;
        public int readyFrameCount;

        private WrappedShaderProgramInputListener() {
        }

        @Override // androidx.media3.effect.GlShaderProgram.InputListener
        public void onFlush() {
        }

        @Override // androidx.media3.effect.GlShaderProgram.InputListener
        public void onInputFrameProcessed(GlTextureInfo r3) {
            ((GlShaderProgram.InputListener) Preconditions.t(this.listener)).onInputFrameProcessed(r3);
        }

        @Override // androidx.media3.effect.GlShaderProgram.InputListener
        public void onReadyToAcceptInputFrame() {
            GlShaderProgram.InputListener r3 = this.listener;
            if (r3 != null) goto L6;
            this.readyFrameCount++;
        L6:
            if (this.forwardCalls == false) goto L9;
            ((GlShaderProgram.InputListener) Preconditions.t(r3)).onReadyToAcceptInputFrame();
            return;
        }

        public void setListener(GlShaderProgram.InputListener r3) {
            this.listener = r3;
        }

        public void setToForwardingMode(boolean r3) {
            if (r3 == true) goto L4;
        L7:
            boolean r4 = true;
        L8:
            Preconditions.z(r4);
            this.forwardCalls = r3;
            return;
        L4:
            if (this.listener != null) goto L7;
            r4 = false;
            goto L8
        }

        /* synthetic */ WrappedShaderProgramInputListener(AnonymousClass1 r3) {
            this();
        }
    }

    public TimestampWrapperShaderProgram(Context r3, boolean r4, TimestampWrapper r5) throws VideoFrameProcessingException {
        this.startTimeUs = r5.startTimeUs;
        this.endTimeUs = r5.endTimeUs;
        GlShaderProgram r6 = r5.glEffect.toGlShaderProgram(r3, r4);
        this.wrappedShaderProgram = r6;
        WrappedShaderProgramInputListener r7 = new WrappedShaderProgramInputListener(null);
        this.wrappedShaderProgramInputListener = r7;
        r6.setInputListener(r7);
        this.copyShaderProgram = new FrameCache(r7.readyFrameCount).toGlShaderProgram(r3, r4);
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void flush() {
        this.wrappedShaderProgramInputListener.setToForwardingMode(false);
        this.wrappedShaderProgram.flush();
        this.wrappedShaderProgramInputListener.setToForwardingMode(true);
        this.copyShaderProgram.flush();
        this.pendingCopyGlShaderProgramFrames = 0;
        this.pendingWrappedGlShaderProgramFrames = 0;
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void queueInputFrame(GlObjectsProvider r3, GlTextureInfo r4, long r5) {
        if (this.startTimeUs <= r5) goto L5;
    L8:
        this.pendingCopyGlShaderProgramFrames++;
        this.copyShaderProgram.queueInputFrame(r3, r4, r5);
        return;
    L5:
        if (r5 > this.endTimeUs) goto L8;
        this.pendingWrappedGlShaderProgramFrames++;
        this.wrappedShaderProgram.queueInputFrame(r3, r4, r5);
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void release() throws VideoFrameProcessingException {
        this.copyShaderProgram.release();
        this.wrappedShaderProgram.release();
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void releaseOutputFrame(GlTextureInfo r3) {
        if (this.pendingCopyGlShaderProgramFrames <= 0) goto L7;
        this.copyShaderProgram.releaseOutputFrame(r3);
        this.pendingCopyGlShaderProgramFrames--;
        return;
    L7:
        if (this.pendingWrappedGlShaderProgramFrames <= 0) goto L11;
        this.wrappedShaderProgram.releaseOutputFrame(r3);
        this.pendingWrappedGlShaderProgramFrames--;
        return;
    L11:
        throw new IllegalArgumentException("Output texture not contained in either shader.");
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void setErrorListener(Executor r3, GlShaderProgram.ErrorListener r4) {
        this.wrappedShaderProgram.setErrorListener(r3, r4);
        this.copyShaderProgram.setErrorListener(r3, r4);
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void setInputListener(GlShaderProgram.InputListener r3) {
        this.wrappedShaderProgramInputListener.setListener(r3);
        this.wrappedShaderProgramInputListener.setToForwardingMode(true);
        this.copyShaderProgram.setInputListener(r3);
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void setOutputListener(GlShaderProgram.OutputListener r3) {
        this.wrappedShaderProgram.setOutputListener(r3);
        this.copyShaderProgram.setOutputListener(r3);
    }

    @Override // androidx.media3.effect.GlShaderProgram
    public void signalEndOfCurrentInputStream() {
        this.wrappedShaderProgram.signalEndOfCurrentInputStream();
    }
}
