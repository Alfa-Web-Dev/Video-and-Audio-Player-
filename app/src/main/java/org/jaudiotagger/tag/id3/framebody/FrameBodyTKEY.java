package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.reference.MusicalKey;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyTKEY extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
    public FrameBodyTKEY() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "TKEY";
    }

    public boolean isValid() {
        return MusicalKey.isValid(getFirstTextValue());
    }

    public FrameBodyTKEY(FrameBodyTKEY r3) {
        super(r3);
    }

    public FrameBodyTKEY(byte r3, String r4) {
        super(r3, r4);
    }

    public FrameBodyTKEY(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
