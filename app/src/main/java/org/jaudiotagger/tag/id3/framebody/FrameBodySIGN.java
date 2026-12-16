package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.datatype.NumberFixedLength;
import org.jaudiotagger.tag.id3.ID3v24Frames;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodySIGN extends AbstractID3v2FrameBody implements ID3v24FrameBody {
    public FrameBodySIGN() {
    }

    public byte getGroupSymbol() {
        if (getObjectValue(DataTypes.OBJ_GROUP_SYMBOL) != null) goto L5;
        return 0;
    L5:
        return ((Byte) getObjectValue(DataTypes.OBJ_GROUP_SYMBOL)).byteValue();
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return ID3v24Frames.FRAME_ID_SIGNATURE;
    }

    public byte[] getSignature() {
        return (byte[]) getObjectValue(DataTypes.OBJ_SIGNATURE);
    }

    public void setGroupSymbol(byte r3) {
        setObjectValue(DataTypes.OBJ_GROUP_SYMBOL, Byte.valueOf(r3));
    }

    public void setSignature(byte[] r3) {
        setObjectValue(DataTypes.OBJ_SIGNATURE, r3);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new NumberFixedLength(DataTypes.OBJ_GROUP_SYMBOL, this, 1));
        this.objectList.add(new ByteArraySizeTerminated(DataTypes.OBJ_SIGNATURE, this));
    }

    public FrameBodySIGN(FrameBodySIGN r3) {
        super(r3);
    }

    public FrameBodySIGN(byte r3, byte[] r4) {
        setObjectValue(DataTypes.OBJ_GROUP_SYMBOL, Byte.valueOf(r3));
        setObjectValue(DataTypes.OBJ_SIGNATURE, r4);
    }

    public FrameBodySIGN(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
