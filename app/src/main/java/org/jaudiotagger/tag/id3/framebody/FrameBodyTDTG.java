package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.id3.ID3v24Frames;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyTDTG extends AbstractFrameBodyTextInfo implements ID3v24FrameBody {
    public FrameBodyTDTG() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return ID3v24Frames.FRAME_ID_TAGGING_TIME;
    }

    public FrameBodyTDTG(FrameBodyTDTG r3) {
        super(r3);
    }

    public FrameBodyTDTG(byte r3, String r4) {
        super(r3, r4);
    }

    public FrameBodyTDTG(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
