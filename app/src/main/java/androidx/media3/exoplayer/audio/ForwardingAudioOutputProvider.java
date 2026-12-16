package androidx.media3.exoplayer.audio;

import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
public class ForwardingAudioOutputProvider implements AudioOutputProvider {
    private final AudioOutputProvider audioOutputProvider;

    public ForwardingAudioOutputProvider(AudioOutputProvider r3) {
        this.audioOutputProvider = r3;
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    public void addListener(AudioOutputProvider.Listener r3) {
        this.audioOutputProvider.addListener(r3);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    public AudioOutput getAudioOutput(AudioOutputProvider.OutputConfig r3) throws AudioOutputProvider.InitializationException {
        return this.audioOutputProvider.getAudioOutput(r3);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    public AudioOutputProvider.FormatSupport getFormatSupport(AudioOutputProvider.FormatConfig r3) {
        return this.audioOutputProvider.getFormatSupport(r3);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    public AudioOutputProvider.OutputConfig getOutputConfig(AudioOutputProvider.FormatConfig r3) throws AudioOutputProvider.ConfigurationException {
        return this.audioOutputProvider.getOutputConfig(r3);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    public void release() {
        this.audioOutputProvider.release();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    public void removeListener(AudioOutputProvider.Listener r3) {
        this.audioOutputProvider.removeListener(r3);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    @UnstableApi
    public void setClock(Clock r3) {
        this.audioOutputProvider.setClock(r3);
    }
}
