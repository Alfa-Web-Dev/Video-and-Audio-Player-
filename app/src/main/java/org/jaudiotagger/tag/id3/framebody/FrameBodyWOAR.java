package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyWOAR extends AbstractFrameBodyUrlLink implements ID3v24FrameBody, ID3v23FrameBody {
    public FrameBodyWOAR() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "WOAR";
    }

    public FrameBodyWOAR(String r3) {
        super(r3);
    }

    public FrameBodyWOAR(FrameBodyWOAR r3) {
        super(r3);
    }

    public FrameBodyWOAR(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
