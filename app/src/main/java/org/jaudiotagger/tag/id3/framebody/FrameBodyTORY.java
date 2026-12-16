package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.id3.ID3v23Frames;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyTORY extends AbstractFrameBodyTextInfo implements ID3v23FrameBody {
    private static final int NUMBER_OF_DIGITS_IN_YEAR = 4;

    public FrameBodyTORY() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return ID3v23Frames.FRAME_ID_V3_TORY;
    }

    public FrameBodyTORY(FrameBodyTORY r3) {
        super(r3);
    }

    public FrameBodyTORY(byte r3, String r4) {
        super(r3, r4);
    }

    public FrameBodyTORY(FrameBodyTDOR r5) {
        setObjectValue(DataTypes.OBJ_TEXT_ENCODING, (byte) 0);
        String r3 = r5.getText();
        if (r5.getText().length() <= 4) goto L5;
        r3 = r5.getText().substring(0, 4);
    L5:
        setObjectValue(DataTypes.OBJ_TEXT, r3);
    }

    public FrameBodyTORY(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
