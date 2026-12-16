package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyMVNM extends AbstractFrameBodyTextInfo implements ID3v23FrameBody, ID3v24FrameBody {
    public FrameBodyMVNM() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "MVNM";
    }

    public FrameBodyMVNM(FrameBodyMVNM r3) {
        super(r3);
    }

    public FrameBodyMVNM(byte r3, String r4) {
        super(r3, r4);
    }

    public FrameBodyMVNM(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
