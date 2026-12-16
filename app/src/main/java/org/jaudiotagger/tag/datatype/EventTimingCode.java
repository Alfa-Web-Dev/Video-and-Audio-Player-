package org.jaudiotagger.tag.datatype;

import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.valuepair.EventTimingTypes;

/* JADX INFO: loaded from: classes4.dex */
public class EventTimingCode extends AbstractDataType implements Cloneable {
    private static final int SIZE = 5;
    private NumberFixedLength timestamp;
    private NumberHashMap type;

    public EventTimingCode(EventTimingCode r5) {
        super(r5);
        this.type = new NumberHashMap(DataTypes.OBJ_TYPE_OF_EVENT, null, 1);
        this.timestamp = new NumberFixedLength("DateTime", null, 4);
        this.type.setValue(r5.type.getValue());
        this.timestamp.setValue(r5.timestamp.getValue());
    }

    public Object clone() throws CloneNotSupportedException {
        return new EventTimingCode(this);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L19:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L19;
        if (super.equals(r7) == true) goto L13;
        return false;
    L13:
        EventTimingCode r8 = (EventTimingCode) r7;
        if (getType() != r8.getType()) goto L19;
        if (getTimestamp() != r8.getTimestamp()) goto L19;
        return true;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public int getSize() {
        return 5;
    }

    public long getTimestamp() {
        return ((Number) this.timestamp.getValue()).longValue();
    }

    public int getType() {
        return ((Number) this.type.getValue()).intValue();
    }

    public int hashCode() {
        NumberHashMap r3 = this.type;
        int r4 = 0;
        if (r3 == null) goto L5;
        int r5 = r3.hashCode();
    L6:
        int r6 = r5 * 31;
        NumberFixedLength r7 = this.timestamp;
        if (r7 == null) goto L10;
        r4 = r7.hashCode();
    L10:
        return r6 + r4;
    L5:
        r5 = 0;
        goto L6
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r5, int r6) throws InvalidDataTypeException {
        int r3 = getSize();
        AbstractDataType.logger.finest("offset:" + r6);
        if (r6 > (r5.length - r3)) goto L6;
        this.type.readByteArray(r5, r6);
        this.timestamp.readByteArray(r5, r6 + this.type.getSize());
        this.timestamp.getSize();
        return;
    L6:
        AbstractDataType.logger.warning("Invalid size for FrameBody");
        throw new InvalidDataTypeException("Invalid size for FrameBody");
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void setBody(AbstractTagFrameBody r3) {
        super.setBody(r3);
        this.type.setBody(r3);
        this.timestamp.setBody(r3);
    }

    public void setTimestamp(long r3) {
        this.timestamp.setValue(Long.valueOf(r3));
    }

    public void setType(int r3) {
        this.type.setValue(Integer.valueOf(r3));
    }

    public String toString() {
        return "" + getType() + " (\"" + EventTimingTypes.getInstanceOf().getValueForId(getType()) + "\"), " + getTimestamp();
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public byte[] writeByteArray() {
        byte[] r3 = this.type.writeByteArray();
        byte[] r4 = this.timestamp.writeByteArray();
        if (r3 == null) goto L8;
        if (r4 == null) goto L10;
        byte[] r5 = new byte[r3.length + r4.length];
        System.arraycopy(r3, 0, r5, 0, r3.length);
        System.arraycopy(r4, 0, r5, r3.length, r4.length);
        return r5;
    L10:
        return null;
    L8:
        return null;
    }

    public EventTimingCode(String r7, AbstractTagFrameBody r8) {
        this(r7, r8, 0, 0);
    }

    public EventTimingCode(String r4, AbstractTagFrameBody r5, int r6, long r7) {
        super(r4, r5);
        this.type = new NumberHashMap(DataTypes.OBJ_TYPE_OF_EVENT, null, 1);
        this.timestamp = new NumberFixedLength("DateTime", null, 4);
        setBody(r5);
        this.type.setValue(Integer.valueOf(r6));
        this.timestamp.setValue(Long.valueOf(r7));
    }
}
