package androidx.media3.transformer;

import android.media.metrics.LogSessionId;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.media3.common.Format;

/* JADX INFO: loaded from: classes2.dex */
final class CapturingDecoderFactory implements Codec.DecoderFactory {

    @Nullable
    private String audioDecoderName;
    private final Codec.DecoderFactory decoderFactory;

    @Nullable
    private String videoDecoderName;

    public CapturingDecoderFactory(Codec.DecoderFactory r3) {
        this.decoderFactory = r3;
    }

    @Override // androidx.media3.transformer.Codec.DecoderFactory
    public Codec createForAudioDecoding(Format r3, @Nullable LogSessionId r4) throws ExportException {
        Codec r5 = this.decoderFactory.createForAudioDecoding(r3, r4);
        this.audioDecoderName = r5.getName();
        return r5;
    }

    @Override // androidx.media3.transformer.Codec.DecoderFactory
    public Codec createForVideoDecoding(Format r3, Surface r4, boolean r5, @Nullable LogSessionId r6) throws ExportException {
        Codec r7 = this.decoderFactory.createForVideoDecoding(r3, r4, r5, r6);
        this.videoDecoderName = r7.getName();
        return r7;
    }

    @Nullable
    public String getAudioDecoderName() {
        return this.audioDecoderName;
    }

    @Nullable
    public String getVideoDecoderName() {
        return this.videoDecoderName;
    }
}
