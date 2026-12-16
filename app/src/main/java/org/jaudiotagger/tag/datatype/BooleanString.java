package org.jaudiotagger.tag.datatype;

import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

/* JADX INFO: loaded from: classes4.dex */
public class BooleanString extends AbstractDataType {
    public BooleanString(String r3, AbstractTagFrameBody r4) {
        super(r3, r4);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r3) {
        if ((r3 instanceof BooleanString) == true) goto L5;
        return false;
    L5:
        if (super.equals(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public int getSize() {
        return 1;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r3, int r4) throws InvalidDataTypeException {
        if (r3[r4] == 48) goto L5;
        boolean r5 = true;
    L6:
        this.value = Boolean.valueOf(r5);
        return;
    L5:
        r5 = false;
        goto L6
    }

    public String toString() {
        return "" + this.value;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public byte[] writeByteArray() {
        byte[] r3 = new byte[1];
        Object r4 = this.value;
        if (r4 != null) goto L7;
        r3[0] = 48;
        return r3;
    L7:
        if (((Boolean) r4).booleanValue() == false) goto L10;
        r3[0] = 48;
        return r3;
    L10:
        r3[0] = 49;
        return r3;
    }

    public BooleanString(BooleanString r3) {
        super(r3);
    }
}
