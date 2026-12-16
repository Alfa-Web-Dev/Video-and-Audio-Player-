package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.datatype.StringNullTerminated;
import org.jaudiotagger.tag.id3.ID3v22Frames;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyCRM extends AbstractID3v2FrameBody implements ID3v22FrameBody {
    public FrameBodyCRM() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return ID3v22Frames.FRAME_ID_V2_ENCRYPTED_FRAME;
    }

    public String getOwner() {
        return (String) getObjectValue(DataTypes.OBJ_OWNER);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new StringNullTerminated(DataTypes.OBJ_OWNER, this));
        this.objectList.add(new StringNullTerminated(DataTypes.OBJ_DESCRIPTION, this));
        this.objectList.add(new ByteArraySizeTerminated(DataTypes.OBJ_ENCRYPTED_DATABLOCK, this));
    }

    public FrameBodyCRM(FrameBodyCRM r3) {
        super(r3);
    }

    public void getOwner(String r3) {
        setObjectValue(DataTypes.OBJ_OWNER, r3);
    }

    public FrameBodyCRM(String r3, String r4, byte[] r5) {
        setObjectValue(DataTypes.OBJ_OWNER, r3);
        setObjectValue(DataTypes.OBJ_DESCRIPTION, r4);
        setObjectValue(DataTypes.OBJ_ENCRYPTED_DATABLOCK, r5);
    }

    public FrameBodyCRM(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
