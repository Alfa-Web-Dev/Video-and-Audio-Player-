package org.jaudiotagger.tag.datatype;

import com.inmobi.media.core.config.models.AdConfig;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.ID3Tags;

/* JADX INFO: loaded from: classes4.dex */
public class NumberVariableLength extends AbstractDataType {
    private static final int MAXIMUM_NO_OF_DIGITS = 8;
    private static final int MINIMUM_NO_OF_DIGITS = 1;
    int minLength;

    public NumberVariableLength(String r3, AbstractTagFrameBody r4, int r5) {
        super(r3, r4);
        this.minLength = r5;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r4) {
        if ((r4 instanceof NumberVariableLength) == true) goto L6;
        return false;
    L6:
        if (this.minLength == ((NumberVariableLength) r4).minLength) goto L8;
    L11:
        return false;
    L8:
        if (super.equals(r4) == false) goto L11;
        return true;
    }

    public int getMaximumLenth() {
        return 8;
    }

    public int getMinimumLength() {
        return this.minLength;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public int getSize() {
        Object r3 = this.value;
        int r4 = 0;
        if (r3 != null) goto L5;
        return 0;
    L5:
        long r5 = ID3Tags.getWholeNumber(r3);
        int r6 = 1;
    L7:
        if (r6 > 8) goto L12;
        if ((((byte) r5) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 0) goto L11;
        r4 = r6;
    L11:
        r5 = r5 >> 8;
        r6 = r6 + 1;
        goto L7
    L12:
        int r7 = this.minLength;
        if (r7 <= r4) goto L15;
        return r7;
    L15:
        return r4;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r5, int r6) throws InvalidDataTypeException {
        if (r5 == null) goto L20;
        if (r6 < 0) goto L18;
        long r3 = 0;
        if (r6 < r5.length) goto L13;
        if (this.minLength != 0) goto L11;
        this.value = 0L;
        return;
    L11:
        throw new InvalidDataTypeException("Offset to byte array is out of bounds: offset = " + r6 + ", array.length = " + r5.length);
    L13:
        if (r6 >= r5.length) goto L15;
        r3 = (r3 << 8) + ((long) (r5[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        r6 = r6 + 1;
        goto L13
    L15:
        this.value = Long.valueOf(r3);
        return;
    L18:
        throw new IllegalArgumentException("negativer offset into an array offset:" + r6);
    L20:
        throw new NullPointerException("Byte array is null");
    }

    public void setMinimumSize(int r3) {
        if (r3 <= 0) goto L5;
        this.minLength = r3;
        return;
    }

    public String toString() {
        Object r3 = this.value;
        if (r3 != null) goto L7;
        return "";
    L7:
        return r3.toString();
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public byte[] writeByteArray() {
        int r3 = getSize();
        if (r3 == 0) goto L5;
        long r4 = ID3Tags.getWholeNumber(this.value);
        byte[] r5 = new byte[r3];
        int r6 = r3 - 1;
    L7:
        if (r6 < 0) goto L9;
        r5[r6] = (byte) (255 & r4);
        r4 = r4 >> 8;
        r6 = r6 - 1;
        goto L7
    L9:
        return r5;
    L5:
        return new byte[0];
    }

    public NumberVariableLength(NumberVariableLength r3) {
        super(r3);
        this.minLength = 1;
        this.minLength = r3.minLength;
    }
}
