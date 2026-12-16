package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyTSST extends AbstractFrameBodyTextInfo implements ID3v23FrameBody, ID3v24FrameBody {
    public FrameBodyTSST() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "TSST";
    }

    public FrameBodyTSST(FrameBodyTSST r3) {
        super(r3);
    }

    public FrameBodyTSST(byte r3, String r4) {
        super(r3, r4);
    }

    public FrameBodyTSST(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
