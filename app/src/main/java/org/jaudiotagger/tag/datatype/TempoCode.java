package org.jaudiotagger.tag.datatype;

import com.inmobi.media.core.config.models.AdConfig;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.ID3Tags;

/* JADX INFO: loaded from: classes4.dex */
public class TempoCode extends AbstractDataType {
    private static final int MAXIMUM_NO_OF_DIGITS = 2;
    private static final int MINIMUM_NO_OF_DIGITS = 1;

    public TempoCode(TempoCode r3) {
        super(r3);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r3) {
        if ((r3 instanceof TempoCode) == true) goto L5;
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
        if (r3 != null) goto L7;
        return 0;
    L7:
        if (ID3Tags.getWholeNumber(r3) >= 255) goto L10;
        return 1;
    L10:
        return 2;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r5, int r6) throws InvalidDataTypeException {
        if (r5 == null) goto L16;
        if (r6 < 0) goto L14;
        if (r6 >= r5.length) goto L12;
        long r3 = r5[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r3 != 255) goto L9;
        r3 = r3 + ((long) (r5[r6 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    L9:
        this.value = Long.valueOf(r3);
        return;
    L12:
        throw new InvalidDataTypeException("Offset to byte array is out of bounds: offset = " + r6 + ", array.length = " + r5.length);
    L14:
        throw new IllegalArgumentException("negative offset into an array offset:" + r6);
    L16:
        throw new NullPointerException("Byte array is null");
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
        byte[] r3 = new byte[getSize()];
        long r4 = ID3Tags.getWholeNumber(this.value);
        char r6 = 0;
        if (r4 < 255) goto L5;
        r3[0] = -1;
        r4 = r4 - 255;
        r6 = 1;
    L5:
        r3[r6] = (byte) (r4 & 255);
        return r3;
    }

    public TempoCode(String r3, AbstractTagFrameBody r4) {
        super(r3, r4, 0);
    }

    public TempoCode(String r3, AbstractTagFrameBody r4, Object r5) {
        super(r3, r4, r5);
    }
}
