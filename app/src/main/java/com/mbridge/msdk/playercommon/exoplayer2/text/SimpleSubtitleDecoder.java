package com.mbridge.msdk.playercommon.exoplayer2.text;

import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.OutputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.SimpleDecoder;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SimpleSubtitleDecoder extends SimpleDecoder<SubtitleInputBuffer, SubtitleOutputBuffer, SubtitleDecoderException> implements SubtitleDecoder {
    private final String name;

    protected SimpleSubtitleDecoder(String r3) {
        super(new SubtitleInputBuffer[2], new SubtitleOutputBuffer[2]);
        this.name = r3;
        setInitialInputBufferSize(1024);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.SimpleDecoder
    protected /* bridge */ /* synthetic */ DecoderInputBuffer createInputBuffer() {
        return createInputBuffer();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.SimpleDecoder
    protected /* bridge */ /* synthetic */ OutputBuffer createOutputBuffer() {
        return createOutputBuffer();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.SimpleDecoder
    protected /* bridge */ /* synthetic */ Exception createUnexpectedDecodeException(Throwable r3) {
        return createUnexpectedDecodeException(r3);
    }

    protected abstract Subtitle decode(byte[] r3, int r4, boolean r5) throws SubtitleDecoderException;

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.SimpleDecoder
    protected /* bridge */ /* synthetic */ Exception decode(DecoderInputBuffer r3, OutputBuffer r4, boolean r5) {
        return decode((SubtitleInputBuffer) r3, (SubtitleOutputBuffer) r4, r5);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public final String getName() {
        return this.name;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.SimpleDecoder
    protected /* bridge */ /* synthetic */ void releaseOutputBuffer(OutputBuffer r3) {
        releaseOutputBuffer((SubtitleOutputBuffer) r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoder
    public void setPositionUs(long r3) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.SimpleDecoder
    protected final SubtitleInputBuffer createInputBuffer() {
        return new SubtitleInputBuffer();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.SimpleDecoder
    protected final SubtitleOutputBuffer createOutputBuffer() {
        return new SimpleSubtitleOutputBuffer(this);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.SimpleDecoder
    protected final SubtitleDecoderException createUnexpectedDecodeException(Throwable r3) {
        return new SubtitleDecoderException("Unexpected decode error", r3);
    }

    protected final SubtitleDecoderException decode(SubtitleInputBuffer r9, SubtitleOutputBuffer r10, boolean r11) {
        ByteBuffer r3 = r9.data;     // Catch: SubtitleDecoderException -> L5
        Subtitle r5 = decode(r3.array(), r3.limit(), r11);     // Catch: SubtitleDecoderException -> L5
        r10.setContent(r9.timeUs, r5, r9.subsampleOffsetUs);     // Catch: SubtitleDecoderException -> L5
        r10.clearFlag(Integer.MIN_VALUE);     // Catch: SubtitleDecoderException -> L5
        return null;
    L5:
        e = move-exception;
        return e;
    }

    protected final void releaseOutputBuffer(SubtitleOutputBuffer r3) {
        super.releaseOutputBuffer(r3);
    }
}
