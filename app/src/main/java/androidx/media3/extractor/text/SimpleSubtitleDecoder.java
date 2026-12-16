package androidx.media3.extractor.text;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.decoder.DecoderOutputBuffer;
import androidx.media3.decoder.SimpleDecoder;
import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class SimpleSubtitleDecoder extends SimpleDecoder<SubtitleInputBuffer, SubtitleOutputBuffer, SubtitleDecoderException> implements SubtitleDecoder {
    private final String name;

    protected SimpleSubtitleDecoder(String r3) {
        super(new SubtitleInputBuffer[2], new SubtitleOutputBuffer[2]);
        this.name = r3;
        setInitialInputBufferSize(1024);
    }

    static /* synthetic */ void access$000(SimpleSubtitleDecoder r3, DecoderOutputBuffer r4) {
        r3.releaseOutputBuffer(r4);
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    protected /* bridge */ /* synthetic */ DecoderInputBuffer createInputBuffer() {
        return createInputBuffer();
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    protected /* bridge */ /* synthetic */ DecoderOutputBuffer createOutputBuffer() {
        return createOutputBuffer();
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    protected /* bridge */ /* synthetic */ DecoderException createUnexpectedDecodeException(Throwable r3) {
        return createUnexpectedDecodeException(r3);
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    @Nullable
    protected /* bridge */ /* synthetic */ DecoderException decode(DecoderInputBuffer r3, DecoderOutputBuffer r4, boolean r5) {
        return decode((SubtitleInputBuffer) r3, (SubtitleOutputBuffer) r4, r5);
    }

    protected abstract Subtitle decode(byte[] r3, int r4, boolean r5) throws SubtitleDecoderException;

    @Override // androidx.media3.decoder.Decoder
    public final String getName() {
        return this.name;
    }

    @Override // androidx.media3.extractor.text.SubtitleDecoder
    public void setPositionUs(long r3) {
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    protected final SubtitleInputBuffer createInputBuffer() {
        return new SubtitleInputBuffer();
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    protected final SubtitleOutputBuffer createOutputBuffer() {
        return new AnonymousClass1(this);
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    protected final SubtitleDecoderException createUnexpectedDecodeException(Throwable r3) {
        return new SubtitleDecoderException("Unexpected decode error", r3);
    }

    @Nullable
    protected final SubtitleDecoderException decode(SubtitleInputBuffer r9, SubtitleOutputBuffer r10, boolean r11) {
        ByteBuffer r3 = (ByteBuffer) Preconditions.t(r9.data);     // Catch: SubtitleDecoderException -> L5
        Subtitle r5 = decode(r3.array(), r3.limit(), r11);     // Catch: SubtitleDecoderException -> L5
        r10.setContent(r9.timeUs, r5, r9.subsampleOffsetUs);     // Catch: SubtitleDecoderException -> L5
        r10.shouldBeSkipped = false;     // Catch: SubtitleDecoderException -> L5
        return null;
    L5:
        e = move-exception;
        return e;
    }
}
