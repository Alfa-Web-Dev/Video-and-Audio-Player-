package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.datatype.StringFixedLength;
import org.jaudiotagger.tag.datatype.StringNullTerminated;
import org.jaudiotagger.tag.datatype.StringSizeTerminated;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyLINK extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
    public FrameBodyLINK() {
    }

    public String getAdditionalData() {
        return (String) getObjectValue(DataTypes.OBJ_ID);
    }

    public String getFrameIdentifier() {
        return (String) getObjectValue(DataTypes.OBJ_DESCRIPTION);
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "LINK";
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new StringFixedLength(DataTypes.OBJ_DESCRIPTION, this, 4));
        this.objectList.add(new StringNullTerminated(DataTypes.OBJ_URL, this));
        this.objectList.add(new StringSizeTerminated(DataTypes.OBJ_ID, this));
    }

    public FrameBodyLINK(FrameBodyLINK r3) {
        super(r3);
    }

    public void getAdditionalData(String r3) {
        setObjectValue(DataTypes.OBJ_ID, r3);
    }

    public void getFrameIdentifier(String r3) {
        setObjectValue(DataTypes.OBJ_DESCRIPTION, r3);
    }

    public FrameBodyLINK(String r3, String r4, String r5) {
        setObjectValue(DataTypes.OBJ_DESCRIPTION, r3);
        setObjectValue(DataTypes.OBJ_URL, r4);
        setObjectValue(DataTypes.OBJ_ID, r5);
    }

    public FrameBodyLINK(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
