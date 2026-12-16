package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyWCOP extends AbstractFrameBodyUrlLink implements ID3v24FrameBody, ID3v23FrameBody {
    public FrameBodyWCOP() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "WCOP";
    }

    public FrameBodyWCOP(String r3) {
        super(r3);
    }

    public FrameBodyWCOP(FrameBodyWCOP r3) {
        super(r3);
    }

    public FrameBodyWCOP(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
