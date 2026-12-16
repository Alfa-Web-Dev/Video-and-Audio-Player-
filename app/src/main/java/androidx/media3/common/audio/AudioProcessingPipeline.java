package androidx.media3.common.audio;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class AudioProcessingPipeline {
    private final List<AudioProcessor> activeAudioProcessors;
    private final ImmutableList<AudioProcessor> audioProcessors;
    private boolean inputEnded;
    private AudioProcessor.AudioFormat outputAudioFormat;
    private ByteBuffer[] outputBuffers;
    private AudioProcessor.AudioFormat pendingOutputAudioFormat;

    public AudioProcessingPipeline(ImmutableList<AudioProcessor> r3) {
        this.audioProcessors = r3;
        this.activeAudioProcessors = new ArrayList();
        this.outputBuffers = new ByteBuffer[0];
        AudioProcessor.AudioFormat r4 = AudioProcessor.AudioFormat.NOT_SET;
        this.outputAudioFormat = r4;
        this.pendingOutputAudioFormat = r4;
        this.inputEnded = false;
    }

    private int getFinalOutputBufferIndex() {
        return this.outputBuffers.length - 1;
    }

    private void processData(ByteBuffer r10) {
        boolean r3 = true;
    L3:
        if (r3 == false) goto L33;
        boolean r4 = false;
        int r5 = 0;
    L6:
        if (r5 > getFinalOutputBufferIndex()) goto L32;
        if (this.outputBuffers[r5].hasRemaining() == true) goto L31;
        AudioProcessor r6 = this.activeAudioProcessors.get(r5);
        if (r6.isEnded() == true) goto L13;
        if (r5 <= 0) goto L20;
        ByteBuffer r7 = this.outputBuffers[r5 - 1];
    L23:
        long r8 = r7.remaining();
        r6.queueInput(r7);
        this.outputBuffers[r5] = r6.getOutput();
        if ((r8 - ((long) r7.remaining())) <= 0) goto L26;
    L29:
        boolean r9 = true;
    L30:
        r4 = r4 | r9;
        goto L31
    L26:
        if (this.outputBuffers[r5].hasRemaining() == true) goto L29;
        r9 = false;
        goto L30
    L20:
        if (r10.hasRemaining() == false) goto L22;
        r7 = r10;
        goto L23
    L22:
        r7 = AudioProcessor.EMPTY_BUFFER;
        goto L23
    L13:
        if (this.outputBuffers[r5].hasRemaining() == true) goto L31;
        if (r5 >= getFinalOutputBufferIndex()) goto L31;
        this.activeAudioProcessors.get(r5 + 1).queueEndOfStream();
    L31:
        r5 = r5 + 1;
        goto L6
    L32:
        r3 = r4;
        goto L3
    }

    @CanIgnoreReturnValue
    public AudioProcessor.AudioFormat configure(AudioProcessor.AudioFormat r4) throws AudioProcessor.UnhandledAudioFormatException {
        if (r4.equals(AudioProcessor.AudioFormat.NOT_SET) == true) goto L14;
        int r3 = 0;
    L6:
        if (r3 >= this.audioProcessors.size()) goto L11;
        AudioProcessor r5 = this.audioProcessors.get(r3);
        AudioProcessor.AudioFormat r6 = r5.configure(r4);
        if (r5.isActive() == false) goto L10;
        Preconditions.z(!r6.equals(AudioProcessor.AudioFormat.NOT_SET));
        r4 = r6;
    L10:
        r3 = r3 + 1;
        goto L6
    L11:
        this.pendingOutputAudioFormat = r4;
        return r4;
    L14:
        throw new AudioProcessor.UnhandledAudioFormatException(r4);
    }

    public boolean equals(@Nullable Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof AudioProcessingPipeline) == true) goto L8;
        return false;
    L8:
        AudioProcessingPipeline r7 = (AudioProcessingPipeline) r6;
        if (this.audioProcessors.size() == r7.audioProcessors.size()) goto L11;
        return false;
    L11:
        int r3 = 0;
    L13:
        if (r3 >= this.audioProcessors.size()) goto L18;
        if (this.audioProcessors.get(r3) != r7.audioProcessors.get(r3)) goto L16;
        r3 = r3 + 1;
        goto L13
    L16:
        return false;
    L18:
        return true;
    }

    @Deprecated
    public void flush() {
        flush(AudioProcessor.StreamMetadata.DEFAULT);
    }

    public ByteBuffer getOutput() {
        if (isOperational() == false) goto L5;
        ByteBuffer r3 = this.outputBuffers[getFinalOutputBufferIndex()];
        if (r3.hasRemaining() == false) goto L9;
        return r3;
    L9:
        processData(AudioProcessor.EMPTY_BUFFER);
        return this.outputBuffers[getFinalOutputBufferIndex()];
    L5:
        return AudioProcessor.EMPTY_BUFFER;
    }

    public AudioProcessor.AudioFormat getOutputAudioFormat() {
        return this.outputAudioFormat;
    }

    public int hashCode() {
        return this.audioProcessors.hashCode();
    }

    public boolean isEnded() {
        if (this.inputEnded == true) goto L5;
        return false;
    L5:
        if (this.activeAudioProcessors.get(getFinalOutputBufferIndex()).isEnded() == true) goto L7;
        return false;
    L7:
        if (this.outputBuffers[getFinalOutputBufferIndex()].hasRemaining() == true) goto L13;
        return true;
    L13:
        return false;
    }

    public boolean isOperational() {
        return !this.activeAudioProcessors.isEmpty();
    }

    public void queueEndOfStream() {
        if (isOperational() == true) goto L5;
        return;
    L5:
        if (this.inputEnded == true) goto L10;
        this.inputEnded = true;
        this.activeAudioProcessors.get(0).queueEndOfStream();
        return;
    }

    public void queueInput(ByteBuffer r3) {
        if (isOperational() == true) goto L5;
        return;
    L5:
        if (this.inputEnded == true) goto L10;
        processData(r3);
        return;
    }

    public void reset() {
        int r3 = 0;
    L4:
        if (r3 >= this.audioProcessors.size()) goto L6;
        AudioProcessor r4 = this.audioProcessors.get(r3);
        r4.flush(AudioProcessor.StreamMetadata.DEFAULT);
        r4.reset();
        r3 = r3 + 1;
        goto L4
    L6:
        this.activeAudioProcessors.clear();
        this.outputBuffers = new ByteBuffer[0];
        AudioProcessor.AudioFormat r5 = AudioProcessor.AudioFormat.NOT_SET;
        this.outputAudioFormat = r5;
        this.pendingOutputAudioFormat = r5;
        this.inputEnded = false;
    }

    public void flush(AudioProcessor.StreamMetadata r7) {
        this.activeAudioProcessors.clear();
        this.outputAudioFormat = this.pendingOutputAudioFormat;
        int r3 = 0;
        this.inputEnded = false;
        long r4 = r7.positionOffsetUs;
        int r8 = 0;
    L4:
        if (r8 >= this.audioProcessors.size()) goto L14;
        AudioProcessor r5 = this.audioProcessors.get(r8);
        r5.flush(new AudioProcessor.StreamMetadata(r4));
        if (r5.isActive() == false) goto L13;
        r4 = r5.getDurationAfterProcessorApplied(r4);
        if (r4 < 0) goto L11;
        boolean r6 = true;
    L12:
        Preconditions.z(r6);
        this.activeAudioProcessors.add(r5);
        goto L13
    L11:
        r6 = false;
    L13:
        r8 = r8 + 1;
        goto L4
    L14:
        this.outputBuffers = new ByteBuffer[this.activeAudioProcessors.size()];
    L16:
        if (r3 > getFinalOutputBufferIndex()) goto L18;
        this.outputBuffers[r3] = this.activeAudioProcessors.get(r3).getOutput();
        r3 = r3 + 1;
        goto L16
    }
}
