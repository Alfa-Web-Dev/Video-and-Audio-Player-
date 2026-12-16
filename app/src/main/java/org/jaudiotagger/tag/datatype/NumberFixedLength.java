package org.jaudiotagger.tag.datatype;

import com.inmobi.media.core.config.models.AdConfig;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.ID3Tags;

/* JADX INFO: loaded from: classes4.dex */
public class NumberFixedLength extends AbstractDataType {
    public NumberFixedLength(String r3, AbstractTagFrameBody r4, int r5) {
        super(r3, r4);
        if (r5 < 0) goto L7;
        this.size = r5;
        return;
    L7:
        throw new IllegalArgumentException("Length is less than zero: " + r5);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r4) {
        if ((r4 instanceof NumberFixedLength) == true) goto L6;
        return false;
    L6:
        if (this.size == ((NumberFixedLength) r4).size) goto L8;
    L11:
        return false;
    L8:
        if (super.equals(r4) == false) goto L11;
        return true;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public int getSize() {
        return this.size;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r6, int r7) throws InvalidDataTypeException {
        if (r6 == null) goto L19;
        if (r7 < 0) goto L17;
        if (r7 >= r6.length) goto L17;
        if ((this.size + r7) > r6.length) goto L15;
        long r3 = 0;
        int r4 = r7;
    L10:
        if (r4 >= (this.size + r7)) goto L12;
        r3 = (r3 << 8) + ((long) (r6[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        r4 = r4 + 1;
        goto L10
    L12:
        this.value = Long.valueOf(r3);
        AbstractDataType.logger.config("Read NumberFixedlength:" + this.value);
        return;
    L15:
        throw new InvalidDataTypeException("Offset plus size to byte array is out of bounds: offset = " + r7 + ", size = " + this.size + " + arr.length " + r6.length);
    L17:
        throw new InvalidDataTypeException("Offset to byte array is out of bounds: offset = " + r7 + ", array.length = " + r6.length);
    L19:
        throw new NullPointerException("Byte array is null");
    }

    public void setSize(int r3) {
        if (r3 <= 0) goto L5;
        this.size = r3;
        return;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void setValue(Object r4) {
        if ((r4 instanceof Number) == false) goto L7;
        super.setValue(r4);
        return;
    L7:
        throw new IllegalArgumentException("Invalid value type for NumberFixedLength:" + r4.getClass());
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
        byte[] r3 = new byte[this.size];
        Object r4 = this.value;
        if (r4 == null) goto L7;
        long r5 = ID3Tags.getWholeNumber(r4);
        int r6 = this.size - 1;
    L5:
        if (r6 < 0) goto L7;
        r3[r6] = (byte) (255 & r5);
        r5 = r5 >> 8;
        r6 = r6 - 1;
    L7:
        return r3;
    }

    public NumberFixedLength(NumberFixedLength r3) {
        super(r3);
        this.size = r3.size;
    }
}
