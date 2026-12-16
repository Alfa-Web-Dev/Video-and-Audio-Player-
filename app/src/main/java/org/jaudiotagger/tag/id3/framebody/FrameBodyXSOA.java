package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.id3.ID3v23Frames;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyXSOA extends AbstractFrameBodyTextInfo implements ID3v23FrameBody {
    public FrameBodyXSOA() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return ID3v23Frames.FRAME_ID_V3_ALBUM_SORT_ORDER_MUSICBRAINZ;
    }

    public FrameBodyXSOA(FrameBodyXSOA r3) {
        super(r3);
    }

    public FrameBodyXSOA(byte r3, String r4) {
        super(r3, r4);
    }

    public FrameBodyXSOA(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
