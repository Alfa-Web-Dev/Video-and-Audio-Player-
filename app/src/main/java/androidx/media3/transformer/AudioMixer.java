package androidx.media3.transformer;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.UnstableApi;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface AudioMixer {

    public interface Factory {
        AudioMixer create();
    }

    int addSource(AudioProcessor.AudioFormat r3, long r4) throws AudioProcessor.UnhandledAudioFormatException;

    void configure(AudioProcessor.AudioFormat r3, int r4, long r5) throws AudioProcessor.UnhandledAudioFormatException;

    ByteBuffer getOutput();

    boolean hasSource(int r3);

    boolean isEnded();

    void queueInput(int r3, ByteBuffer r4);

    void removeSource(int r3);

    void reset();

    void setEndTimeUs(long r3);

    void setSourceVolume(int r3, float r4);

    boolean supportsSourceAudioFormat(AudioProcessor.AudioFormat r3);
}
