package org.jaudiotagger.tag.datatype;

import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

/* JADX INFO: loaded from: classes4.dex */
public class ByteArraySizeTerminated extends AbstractDataType {
    public ByteArraySizeTerminated(String r3, AbstractTagFrameBody r4) {
        super(r3, r4);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r3) {
        if ((r3 instanceof ByteArraySizeTerminated) == true) goto L5;
        return false;
    L5:
        if (super.equals(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public int getSize() {
        Object r3 = this.value;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return ((byte[]) r3).length;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r4, int r5) throws InvalidDataTypeException {
        if (r4 == null) goto L13;
        if (r5 < 0) goto L11;
        if (r5 < r4.length) goto L8;
        this.value = null;
        return;
    L8:
        int r3 = r4.length - r5;
        byte[] r6 = new byte[r3];
        this.value = r6;
        System.arraycopy(r4, r5, r6, 0, r3);
        return;
    L11:
        throw new IndexOutOfBoundsException("Offset to byte array is out of bounds: offset = " + r5 + ", array.length = " + r4.length);
    L13:
        throw new NullPointerException("Byte array is null");
    }

    public String toString() {
        return getSize() + " bytes";
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public byte[] writeByteArray() {
        AbstractDataType.logger.config("Writing byte array" + getIdentifier());
        return (byte[]) this.value;
    }

    public ByteArraySizeTerminated(ByteArraySizeTerminated r3) {
        super(r3);
    }
}
