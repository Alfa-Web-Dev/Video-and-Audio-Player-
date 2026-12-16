package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.datatype.NumberFixedLength;
import org.jaudiotagger.tag.datatype.StringNullTerminated;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyGRID extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
    public FrameBodyGRID() {
    }

    public byte getGroupSymbol() {
        if (getObjectValue(DataTypes.OBJ_GROUP_SYMBOL) != null) goto L5;
        return 0;
    L5:
        return ((Long) getObjectValue(DataTypes.OBJ_GROUP_SYMBOL)).byteValue();
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "GRID";
    }

    public String getOwner() {
        return (String) getObjectValue(DataTypes.OBJ_OWNER);
    }

    public void setGroupSymbol(byte r3) {
        setObjectValue(DataTypes.OBJ_GROUP_SYMBOL, Byte.valueOf(r3));
    }

    public void setOwner(String r3) {
        setObjectValue(DataTypes.OBJ_OWNER, r3);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new StringNullTerminated(DataTypes.OBJ_OWNER, this));
        this.objectList.add(new NumberFixedLength(DataTypes.OBJ_GROUP_SYMBOL, this, 1));
        this.objectList.add(new ByteArraySizeTerminated(DataTypes.OBJ_GROUP_DATA, this));
    }

    public FrameBodyGRID(FrameBodyGRID r3) {
        super(r3);
    }

    public FrameBodyGRID(String r3, byte r4, byte[] r5) {
        setObjectValue(DataTypes.OBJ_OWNER, r3);
        setObjectValue(DataTypes.OBJ_GROUP_SYMBOL, Byte.valueOf(r4));
        setObjectValue(DataTypes.OBJ_GROUP_DATA, r5);
    }

    public FrameBodyGRID(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
