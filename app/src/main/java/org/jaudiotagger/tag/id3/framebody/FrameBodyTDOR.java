package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.id3.ID3v24Frames;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyTDOR extends AbstractFrameBodyTextInfo implements ID3v24FrameBody {
    public FrameBodyTDOR() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return ID3v24Frames.FRAME_ID_ORIGINAL_RELEASE_TIME;
    }

    public FrameBodyTDOR(FrameBodyTDOR r3) {
        super(r3);
    }

    public FrameBodyTDOR(FrameBodyTORY r3) {
        setObjectValue(DataTypes.OBJ_TEXT_ENCODING, (byte) 0);
        setObjectValue(DataTypes.OBJ_TEXT, r3.getText());
    }

    public FrameBodyTDOR(byte r3, String r4) {
        super(r3, r4);
    }

    public FrameBodyTDOR(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
