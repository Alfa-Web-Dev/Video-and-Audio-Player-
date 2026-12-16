package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyTIT1 extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
    public FrameBodyTIT1() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "TIT1";
    }

    public FrameBodyTIT1(FrameBodyTIT1 r3) {
        super(r3);
    }

    public FrameBodyTIT1(byte r3, String r4) {
        super(r3, r4);
    }

    public FrameBodyTIT1(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
