package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.datatype.NumberFixedLength;
import org.jaudiotagger.tag.datatype.StringNullTerminated;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyCHAP extends AbstractID3v2FrameBody implements ID3v2ChapterFrameBody {
    public FrameBodyCHAP() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "CHAP";
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new StringNullTerminated(DataTypes.OBJ_ELEMENT_ID, this));
        this.objectList.add(new NumberFixedLength(DataTypes.OBJ_START_TIME, this, 4));
        this.objectList.add(new NumberFixedLength(DataTypes.OBJ_END_TIME, this, 4));
        this.objectList.add(new NumberFixedLength(DataTypes.OBJ_START_OFFSET, this, 4));
        this.objectList.add(new NumberFixedLength(DataTypes.OBJ_END_OFFSET, this, 4));
    }

    public FrameBodyCHAP(FrameBodyCHAP r3) {
        super(r3);
    }

    public FrameBodyCHAP(String r3, int r4, int r5, int r6, int r7) {
        setObjectValue(DataTypes.OBJ_ELEMENT_ID, r3);
        setObjectValue(DataTypes.OBJ_START_TIME, Integer.valueOf(r4));
        setObjectValue(DataTypes.OBJ_END_TIME, Integer.valueOf(r5));
        setObjectValue(DataTypes.OBJ_START_OFFSET, Integer.valueOf(r6));
        setObjectValue(DataTypes.OBJ_END_OFFSET, Integer.valueOf(r7));
    }

    public FrameBodyCHAP(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
