package org.jaudiotagger.tag.datatype;

import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

/* JADX INFO: loaded from: classes4.dex */
public class BooleanByte extends AbstractDataType {
    int bitPosition;

    public BooleanByte(String r3, AbstractTagFrameBody r4, int r5) {
        super(r3, r4);
        this.bitPosition = -1;
        if (r5 < 0) goto L9;
        if (r5 > 7) goto L9;
        this.bitPosition = r5;
        return;
    L9:
        throw new IndexOutOfBoundsException("Bit position needs to be from 0 - 7 : " + r5);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r4) {
        if ((r4 instanceof BooleanByte) == true) goto L6;
        return false;
    L6:
        if (this.bitPosition == ((BooleanByte) r4).bitPosition) goto L8;
    L11:
        return false;
    L8:
        if (super.equals(r4) == false) goto L11;
        return true;
    }

    public int getBitPosition() {
        return this.bitPosition;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public int getSize() {
        return 1;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r4, int r5) throws InvalidDataTypeException {
        if (r4 == null) goto L15;
        if (r5 < 0) goto L13;
        if (r5 >= r4.length) goto L13;
        byte r6 = (byte) (r4[r5] >> this.bitPosition);
        boolean r7 = true;
        if (((byte) (r6 & 1)) == 1) goto L10;
        r7 = false;
    L10:
        this.value = Boolean.valueOf(r7);
        return;
    L13:
        throw new IndexOutOfBoundsException("Offset to byte array is out of bounds: offset = " + r5 + ", array.length = " + r4.length);
    L15:
        throw new NullPointerException("Byte array is null");
    }

    public String toString() {
        return "" + this.value;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public byte[] writeByteArray() {
        byte[] r3 = new byte[1];
        Object r4 = this.value;
        if (r4 == null) goto L5;
        byte r5 = ((Boolean) r4).booleanValue() ? 1 : 0;
        r3[0] = r5;
        r3[0] = (byte) (r5 << this.bitPosition);
    L5:
        return r3;
    }

    public BooleanByte(BooleanByte r3) {
        super(r3);
        this.bitPosition = -1;
        this.bitPosition = r3.bitPosition;
    }
}
