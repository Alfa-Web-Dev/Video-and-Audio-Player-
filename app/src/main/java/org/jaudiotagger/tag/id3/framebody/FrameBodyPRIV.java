package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.datatype.StringNullTerminated;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyPRIV extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
    public FrameBodyPRIV() {
        setObjectValue(DataTypes.OBJ_OWNER, "");
        setObjectValue(DataTypes.OBJ_DATA, new byte[0]);
    }

    public byte[] getData() {
        return (byte[]) getObjectValue(DataTypes.OBJ_DATA);
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "PRIV";
    }

    public String getOwner() {
        return (String) getObjectValue(DataTypes.OBJ_OWNER);
    }

    public void setData(byte[] r3) {
        setObjectValue(DataTypes.OBJ_DATA, r3);
    }

    public void setOwner(String r3) {
        setObjectValue(DataTypes.OBJ_OWNER, r3);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new StringNullTerminated(DataTypes.OBJ_OWNER, this));
        this.objectList.add(new ByteArraySizeTerminated(DataTypes.OBJ_DATA, this));
    }

    public FrameBodyPRIV(FrameBodyPRIV r3) {
        super(r3);
    }

    public FrameBodyPRIV(String r3, byte[] r4) {
        setObjectValue(DataTypes.OBJ_OWNER, r3);
        setObjectValue(DataTypes.OBJ_DATA, r4);
    }

    public FrameBodyPRIV(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
