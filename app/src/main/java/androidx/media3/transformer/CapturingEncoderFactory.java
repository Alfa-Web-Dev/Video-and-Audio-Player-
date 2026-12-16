package androidx.media3.transformer;

import android.media.metrics.LogSessionId;
import androidx.annotation.Nullable;
import androidx.media3.common.Format;

/* JADX INFO: loaded from: classes2.dex */
final class CapturingEncoderFactory implements Codec.EncoderFactory {

    @Nullable
    private String audioEncoderName;
    private final Codec.EncoderFactory encoderFactory;

    @Nullable
    private String videoEncoderName;

    public CapturingEncoderFactory(Codec.EncoderFactory r3) {
        this.encoderFactory = r3;
    }

    @Override // androidx.media3.transformer.Codec.EncoderFactory
    public boolean audioNeedsEncoding() {
        return this.encoderFactory.audioNeedsEncoding();
    }

    @Override // androidx.media3.transformer.Codec.EncoderFactory
    public Codec createForAudioEncoding(Format r3, @Nullable LogSessionId r4) throws ExportException {
        Codec r5 = this.encoderFactory.createForAudioEncoding(r3, r4);
        this.audioEncoderName = r5.getName();
        return r5;
    }

    @Override // androidx.media3.transformer.Codec.EncoderFactory
    public Codec createForVideoEncoding(Format r3, @Nullable LogSessionId r4) throws ExportException {
        Codec r5 = this.encoderFactory.createForVideoEncoding(r3, r4);
        this.videoEncoderName = r5.getName();
        return r5;
    }

    @Nullable
    public String getAudioEncoderName() {
        return this.audioEncoderName;
    }

    @Nullable
    public String getVideoEncoderName() {
        return this.videoEncoderName;
    }

    @Override // androidx.media3.transformer.Codec.EncoderFactory
    public boolean videoNeedsEncoding() {
        return this.encoderFactory.videoNeedsEncoding();
    }
}
