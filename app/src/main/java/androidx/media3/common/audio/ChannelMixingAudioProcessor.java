package androidx.media3.common.audio;

import android.util.SparseArray;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ChannelMixingAudioProcessor extends BaseAudioProcessor {
    private final SparseArray<ChannelMixingMatrix> matrixByInputChannelCount;

    public ChannelMixingAudioProcessor() {
        this.matrixByInputChannelCount = new SparseArray();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    protected AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat r4) throws AudioProcessor.UnhandledAudioFormatException {
        if (AudioMixingUtil.canMix(r4) == false) goto L15;
        ChannelMixingMatrix r3 = this.matrixByInputChannelCount.get(r4.channelCount);
        if (r3 == null) goto L13;
        if (r3.isIdentity() == false) goto L11;
        return AudioProcessor.AudioFormat.NOT_SET;
    L11:
        return new AudioProcessor.AudioFormat(r4.sampleRate, r3.getOutputChannelCount(), r4.encoding);
    L13:
        throw new AudioProcessor.UnhandledAudioFormatException("No mixing matrix for input channel count", r4);
    L15:
        throw new AudioProcessor.UnhandledAudioFormatException(r4);
    }

    public void putChannelMixingMatrix(ChannelMixingMatrix r3) {
        int r4 = r3.getInputChannelCount();
        this.matrixByInputChannelCount.put(r4, r3);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer r10) {
        ChannelMixingMatrix r5 = (ChannelMixingMatrix) Preconditions.t(this.matrixByInputChannelCount.get(this.inputAudioFormat.channelCount));
        int r6 = r10.remaining() / this.inputAudioFormat.bytesPerFrame;
        ByteBuffer r3 = replaceOutputBuffer(this.outputAudioFormat.bytesPerFrame * r6);
        AudioMixingUtil.mix(r10, this.inputAudioFormat, r3, this.outputAudioFormat, r5, r6, false, true);
        r3.flip();
    }
}
