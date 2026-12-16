package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.id3.ID3v23Frames;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyTYER extends AbstractFrameBodyTextInfo implements ID3v23FrameBody {
    public FrameBodyTYER() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return ID3v23Frames.FRAME_ID_V3_TYER;
    }

    public FrameBodyTYER(FrameBodyTYER r3) {
        super(r3);
    }

    public FrameBodyTYER(FrameBodyTDRC r3) {
        setObjectValue(DataTypes.OBJ_TEXT_ENCODING, (byte) 0);
        setObjectValue(DataTypes.OBJ_TEXT, r3.getText());
    }

    public FrameBodyTYER(byte r3, String r4) {
        super(r3, r4);
    }

    public FrameBodyTYER(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
