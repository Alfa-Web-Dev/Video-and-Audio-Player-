package org.jaudiotagger.tag.datatype;

import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.valuepair.EventTimingTypes;

/* JADX INFO: loaded from: classes4.dex */
public class SynchronisedTempoCode extends AbstractDataType implements Cloneable {
    private TempoCode tempo;
    private NumberFixedLength timestamp;

    public SynchronisedTempoCode(SynchronisedTempoCode r5) {
        super(r5);
        this.tempo = new TempoCode(DataTypes.OBJ_SYNCHRONISED_TEMPO_DATA, null, 1);
        this.timestamp = new NumberFixedLength("DateTime", null, 4);
        this.tempo.setValue(r5.tempo.getValue());
        this.timestamp.setValue(r5.timestamp.getValue());
    }

    public Object clone() throws CloneNotSupportedException {
        return new SynchronisedTempoCode(this);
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
        SynchronisedTempoCode r8 = (SynchronisedTempoCode) r7;
        if (getTempo() != r8.getTempo()) goto L19;
        if (getTimestamp() != r8.getTimestamp()) goto L19;
        return true;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public int getSize() {
        return this.tempo.getSize() + this.timestamp.getSize();
    }

    public int getTempo() {
        return ((Number) this.tempo.getValue()).intValue();
    }

    public long getTimestamp() {
        return ((Number) this.timestamp.getValue()).longValue();
    }

    public int hashCode() {
        TempoCode r3 = this.tempo;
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
        this.tempo.readByteArray(r5, r6);
        this.timestamp.readByteArray(r5, r6 + this.tempo.getSize());
        this.timestamp.getSize();
        return;
    L6:
        AbstractDataType.logger.warning("Invalid size for FrameBody");
        throw new InvalidDataTypeException("Invalid size for FrameBody");
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void setBody(AbstractTagFrameBody r3) {
        super.setBody(r3);
        this.tempo.setBody(r3);
        this.timestamp.setBody(r3);
    }

    public void setTempo(int r4) {
        if (r4 < 0) goto L8;
        if (r4 > 510) goto L8;
        this.tempo.setValue(Integer.valueOf(r4));
        return;
    L8:
        throw new IllegalArgumentException("Tempo must be a positive value less than 511: " + r4);
    }

    public void setTimestamp(long r3) {
        this.timestamp.setValue(Long.valueOf(r3));
    }

    public String toString() {
        return "" + getTempo() + " (\"" + EventTimingTypes.getInstanceOf().getValueForId(getTempo()) + "\"), " + getTimestamp();
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public byte[] writeByteArray() {
        byte[] r3 = this.tempo.writeByteArray();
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

    public SynchronisedTempoCode(String r7, AbstractTagFrameBody r8) {
        this(r7, r8, 0, 0);
    }

    public SynchronisedTempoCode(String r4, AbstractTagFrameBody r5, int r6, long r7) {
        super(r4, r5);
        this.tempo = new TempoCode(DataTypes.OBJ_SYNCHRONISED_TEMPO_DATA, null, 1);
        this.timestamp = new NumberFixedLength("DateTime", null, 4);
        setBody(r5);
        this.tempo.setValue(Integer.valueOf(r6));
        this.timestamp.setValue(Long.valueOf(r7));
    }
}
