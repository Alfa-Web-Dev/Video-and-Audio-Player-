package org.jaudiotagger.tag.datatype;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.datatype.AbstractDataType;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractDataTypeList<T extends AbstractDataType> extends AbstractDataType {
    public AbstractDataTypeList(String r3, AbstractTagFrameBody r4) {
        super(r3, r4);
        setValue(new ArrayList());
    }

    protected abstract T createListElement();

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public int getSize() {
        Iterator<T> r3 = getValue().iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        r4 = r4 + r3.next().getSize();
        goto L4
    L6:
        return r4;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public /* bridge */ /* synthetic */ Object getValue() {
        return getValue();
    }

    public int hashCode() {
        if (getValue() != null) goto L5;
        return 0;
    L5:
        return getValue().hashCode();
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r4, int r5) throws InvalidDataTypeException {
        if (r4 == null) goto L15;
        if (r5 < 0) goto L13;
        if (r5 < r4.length) goto L9;
        getValue().clear();
        return;
    L9:
        if (r5 >= r4.length) goto L11;
        AbstractDataType r3 = createListElement();
        r3.readByteArray(r4, r5);
        r3.setBody(this.frameBody);
        getValue().add(r3);
        r5 = r5 + r3.getSize();
        goto L9
    L11:
        return;
    L13:
        throw new IndexOutOfBoundsException("Offset to byte array is out of bounds: offset = " + r5 + ", array.length = " + r4.length);
    L15:
        throw new NullPointerException("Byte array is null");
    }

    public void setValue(List<T> r3) {
        if (r3 != null) goto L4;
        ArrayList r4 = new ArrayList();
    L5:
        super.setValue(r4);
        return;
    L4:
        r4 = new ArrayList(r3);
        goto L5
    }

    public String toString() {
        if (getValue() != null) goto L5;
        return "{}";
    L5:
        return getValue().toString();
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public byte[] writeByteArray() {
        AbstractDataType.logger.config("Writing DataTypeList " + getIdentifier());
        byte[] r3 = new byte[getSize()];
        Iterator<T> r4 = getValue().iterator();
        int r5 = 0;
    L4:
        if (r4.hasNext() == false) goto L6;
        byte[] r6 = r4.next().writeByteArray();
        System.arraycopy(r6, 0, r3, r5, r6.length);
        r5 = r5 + r6.length;
        goto L4
    L6:
        return r3;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public List<T> getValue() {
        return (List) super.getValue();
    }

    protected AbstractDataTypeList(AbstractDataTypeList<T> r3) {
        super(r3);
    }
}
