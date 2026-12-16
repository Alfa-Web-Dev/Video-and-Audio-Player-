package androidx.media3.common.audio;

import androidx.annotation.CallSuper;
import androidx.media3.common.util.UnstableApi;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class BaseAudioProcessor implements AudioProcessor {
    private ByteBuffer buffer;
    protected AudioProcessor.AudioFormat inputAudioFormat;
    private boolean inputEnded;
    protected AudioProcessor.AudioFormat outputAudioFormat;
    private ByteBuffer outputBuffer;
    private AudioProcessor.AudioFormat pendingInputAudioFormat;
    private AudioProcessor.AudioFormat pendingOutputAudioFormat;

    public BaseAudioProcessor() {
        ByteBuffer r3 = AudioProcessor.EMPTY_BUFFER;
        this.buffer = r3;
        this.outputBuffer = r3;
        AudioProcessor.AudioFormat r4 = AudioProcessor.AudioFormat.NOT_SET;
        this.pendingInputAudioFormat = r4;
        this.pendingOutputAudioFormat = r4;
        this.inputAudioFormat = r4;
        this.outputAudioFormat = r4;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final AudioProcessor.AudioFormat configure(AudioProcessor.AudioFormat r3) throws AudioProcessor.UnhandledAudioFormatException {
        this.pendingInputAudioFormat = r3;
        this.pendingOutputAudioFormat = onConfigure(r3);
        if (isActive() == false) goto L7;
        return this.pendingOutputAudioFormat;
    L7:
        return AudioProcessor.AudioFormat.NOT_SET;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    @Deprecated
    public final void flush() {
        flush(AudioProcessor.StreamMetadata.DEFAULT);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    @CallSuper
    public ByteBuffer getOutput() {
        ByteBuffer r3 = this.outputBuffer;
        this.outputBuffer = AudioProcessor.EMPTY_BUFFER;
        return r3;
    }

    protected final boolean hasPendingOutput() {
        return this.outputBuffer.hasRemaining();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    @CallSuper
    public boolean isActive() {
        if (this.pendingOutputAudioFormat == AudioProcessor.AudioFormat.NOT_SET) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    @CallSuper
    public boolean isEnded() {
        if (this.inputEnded == true) goto L5;
        return false;
    L5:
        if (this.outputBuffer != AudioProcessor.EMPTY_BUFFER) goto L10;
        return true;
    L10:
        return false;
    }

    protected AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat r3) throws AudioProcessor.UnhandledAudioFormatException {
        return AudioProcessor.AudioFormat.NOT_SET;
    }

    @Deprecated
    protected void onFlush() {
    }

    protected void onQueueEndOfStream() {
    }

    protected void onReset() {
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void queueEndOfStream() {
        this.inputEnded = true;
        onQueueEndOfStream();
    }

    protected final ByteBuffer replaceOutputBuffer(int r3) {
        if (this.buffer.capacity() >= r3) goto L5;
        this.buffer = ByteBuffer.allocateDirect(r3).order(ByteOrder.nativeOrder());
    L6:
        ByteBuffer r4 = this.buffer;
        this.outputBuffer = r4;
        return r4;
    L5:
        this.buffer.clear();
        goto L6
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void reset() {
        ByteBuffer r3 = AudioProcessor.EMPTY_BUFFER;
        this.outputBuffer = r3;
        this.inputEnded = false;
        this.buffer = r3;
        AudioProcessor.AudioFormat r4 = AudioProcessor.AudioFormat.NOT_SET;
        this.pendingInputAudioFormat = r4;
        this.pendingOutputAudioFormat = r4;
        this.inputAudioFormat = r4;
        this.outputAudioFormat = r4;
        onReset();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void flush(AudioProcessor.StreamMetadata r3) {
        this.outputBuffer = AudioProcessor.EMPTY_BUFFER;
        this.inputEnded = false;
        this.inputAudioFormat = this.pendingInputAudioFormat;
        this.outputAudioFormat = this.pendingOutputAudioFormat;
        onFlush(r3);
    }

    protected void onFlush(AudioProcessor.StreamMetadata r3) {
        onFlush();
    }
}
