package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.datatype.PartOfSet;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyTRCK extends AbstractFrameBodyNumberTotal implements ID3v23FrameBody, ID3v24FrameBody {
    public FrameBodyTRCK() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractFrameBodyNumberTotal, org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "TRCK";
    }

    public Integer getTrackNo() {
        return getNumber();
    }

    public String getTrackNoAsText() {
        return getNumberAsText();
    }

    public Integer getTrackTotal() {
        return getTotal();
    }

    public String getTrackTotalAsText() {
        return getTotalAsText();
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractFrameBodyNumberTotal
    public void setText(String r3) {
        setObjectValue(DataTypes.OBJ_TEXT, new PartOfSet.PartOfSetValue(r3));
    }

    public void setTrackNo(Integer r3) {
        setNumber(r3);
    }

    public void setTrackTotal(Integer r3) {
        setTotal(r3);
    }

    public FrameBodyTRCK(FrameBodyTRCK r3) {
        super(r3);
    }

    public void setTrackNo(String r3) {
        setNumber(r3);
    }

    public void setTrackTotal(String r3) {
        setTotal(r3);
    }

    public FrameBodyTRCK(byte r3, String r4) {
        super(r3, r4);
    }

    public FrameBodyTRCK(byte r3, Integer r4, Integer r5) {
        super(r3, r4, r5);
    }

    public FrameBodyTRCK(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
