package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.datatype.NumberFixedLength;
import org.jaudiotagger.tag.datatype.StringNullTerminated;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyAENC extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
    public FrameBodyAENC() {
        setObjectValue(DataTypes.OBJ_OWNER, "");
        setObjectValue(DataTypes.OBJ_PREVIEW_START, (short) 0);
        setObjectValue(DataTypes.OBJ_PREVIEW_LENGTH, (short) 0);
        setObjectValue(DataTypes.OBJ_ENCRYPTION_INFO, new byte[0]);
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "AENC";
    }

    public String getOwner() {
        return (String) getObjectValue(DataTypes.OBJ_OWNER);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new StringNullTerminated(DataTypes.OBJ_OWNER, this));
        this.objectList.add(new NumberFixedLength(DataTypes.OBJ_PREVIEW_START, this, 2));
        this.objectList.add(new NumberFixedLength(DataTypes.OBJ_PREVIEW_LENGTH, this, 2));
        this.objectList.add(new ByteArraySizeTerminated(DataTypes.OBJ_ENCRYPTION_INFO, this));
    }

    public void getOwner(String r3) {
        setObjectValue(DataTypes.OBJ_OWNER, r3);
    }

    public FrameBodyAENC(FrameBodyAENC r3) {
        super(r3);
    }

    public FrameBodyAENC(String r3, short r4, short r5, byte[] r6) {
        setObjectValue(DataTypes.OBJ_OWNER, r3);
        setObjectValue(DataTypes.OBJ_PREVIEW_START, Short.valueOf(r4));
        setObjectValue(DataTypes.OBJ_PREVIEW_LENGTH, Short.valueOf(r5));
        setObjectValue(DataTypes.OBJ_ENCRYPTION_INFO, r6);
    }

    public FrameBodyAENC(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
