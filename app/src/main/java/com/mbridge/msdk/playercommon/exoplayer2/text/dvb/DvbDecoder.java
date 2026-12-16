package com.mbridge.msdk.playercommon.exoplayer2.text.dvb;

import com.mbridge.msdk.playercommon.exoplayer2.text.SimpleSubtitleDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class DvbDecoder extends SimpleSubtitleDecoder {
    private final DvbParser parser;

    public DvbDecoder(List<byte[]> r3) {
        super("DvbDecoder");
        ParsableByteArray r4 = new ParsableByteArray(r3.get(0));
        this.parser = new DvbParser(r4.readUnsignedShort(), r4.readUnsignedShort());
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.SimpleSubtitleDecoder
    protected /* bridge */ /* synthetic */ Subtitle decode(byte[] r3, int r4, boolean r5) throws SubtitleDecoderException {
        return decode(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.SimpleSubtitleDecoder
    protected DvbSubtitle decode(byte[] r3, int r4, boolean r5) {
        if (r5 == false) goto L5;
        this.parser.reset();
    L5:
        return new DvbSubtitle(this.parser.decode(r3, r4));
    }
}
