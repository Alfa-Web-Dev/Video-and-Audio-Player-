package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.PartOfSet;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractFrameBodyNumberTotal extends AbstractID3v2FrameBody {
    public AbstractFrameBodyNumberTotal() {
        setObjectValue(DataTypes.OBJ_TEXT_ENCODING, (byte) 0);
        setObjectValue(DataTypes.OBJ_TEXT, new PartOfSet.PartOfSetValue());
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public abstract String getIdentifier();

    public Integer getNumber() {
        return ((PartOfSet.PartOfSetValue) getObjectValue(DataTypes.OBJ_TEXT)).getCount();
    }

    public String getNumberAsText() {
        return ((PartOfSet.PartOfSetValue) getObjectValue(DataTypes.OBJ_TEXT)).getCountAsText();
    }

    public String getText() {
        return getObjectValue(DataTypes.OBJ_TEXT).toString();
    }

    public Integer getTotal() {
        return ((PartOfSet.PartOfSetValue) getObjectValue(DataTypes.OBJ_TEXT)).getTotal();
    }

    public String getTotalAsText() {
        return ((PartOfSet.PartOfSetValue) getObjectValue(DataTypes.OBJ_TEXT)).getTotalAsText();
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    public String getUserFriendlyValue() {
        return String.valueOf(((PartOfSet.PartOfSetValue) getObjectValue(DataTypes.OBJ_TEXT)).getCount());
    }

    public void setNumber(Integer r3) {
        ((PartOfSet.PartOfSetValue) getObjectValue(DataTypes.OBJ_TEXT)).setCount(r3);
    }

    public void setText(String r3) {
        setObjectValue(DataTypes.OBJ_TEXT, new PartOfSet.PartOfSetValue(r3));
    }

    public void setTotal(Integer r3) {
        ((PartOfSet.PartOfSetValue) getObjectValue(DataTypes.OBJ_TEXT)).setTotal(r3);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new NumberHashMap(DataTypes.OBJ_TEXT_ENCODING, this, 1));
        this.objectList.add(new PartOfSet(DataTypes.OBJ_TEXT, this));
    }

    public void setNumber(String r3) {
        ((PartOfSet.PartOfSetValue) getObjectValue(DataTypes.OBJ_TEXT)).setCount(r3);
    }

    public void setTotal(String r3) {
        ((PartOfSet.PartOfSetValue) getObjectValue(DataTypes.OBJ_TEXT)).setTotal(r3);
    }

    public AbstractFrameBodyNumberTotal(AbstractFrameBodyNumberTotal r3) {
        super(r3);
    }

    public AbstractFrameBodyNumberTotal(byte r3, String r4) {
        setObjectValue(DataTypes.OBJ_TEXT_ENCODING, Byte.valueOf(r3));
        setObjectValue(DataTypes.OBJ_TEXT, new PartOfSet.PartOfSetValue(r4));
    }

    public AbstractFrameBodyNumberTotal(byte r3, Integer r4, Integer r5) {
        setObjectValue(DataTypes.OBJ_TEXT_ENCODING, Byte.valueOf(r3));
        setObjectValue(DataTypes.OBJ_TEXT, new PartOfSet.PartOfSetValue(r4, r5));
    }

    public AbstractFrameBodyNumberTotal(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
