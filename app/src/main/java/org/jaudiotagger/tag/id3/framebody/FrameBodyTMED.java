package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyTMED extends AbstractFrameBodyTextInfo implements ID3v23FrameBody, ID3v24FrameBody {
    public FrameBodyTMED() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "TMED";
    }

    public FrameBodyTMED(FrameBodyTMED r3) {
        super(r3);
    }

    public FrameBodyTMED(byte r3, String r4) {
        super(r3, r4);
    }

    public FrameBodyTMED(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
