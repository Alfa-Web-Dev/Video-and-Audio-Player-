package org.jaudiotagger.tag.datatype;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.utils.EqualsUtil;

/* JADX INFO: loaded from: classes4.dex */
public class PairedTextEncodedStringNullTerminated extends AbstractDataType {

    public static class ValuePairs {
        private List<Pair> mapping;

        public ValuePairs() {
            this.mapping = new ArrayList();
        }

        static /* synthetic */ List access$000(ValuePairs r3) {
            return r3.mapping;
        }

        public void add(Pair r3) {
            this.mapping.add(r3);
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof ValuePairs) == true) goto L10;
            return false;
        L10:
            return EqualsUtil.areEqual(getNumberOfValues(), ((ValuePairs) r5).getNumberOfValues());
        }

        public List<Pair> getMapping() {
            return this.mapping;
        }

        public int getNumberOfPairs() {
            return this.mapping.size();
        }

        public int getNumberOfValues() {
            return this.mapping.size();
        }

        public String toString() {
            StringBuffer r3 = new StringBuffer();
            Iterator<Pair> r4 = this.mapping.iterator();
        L4:
            if (r4.hasNext() == false) goto L7;
            Pair r5 = r4.next();
            r3.append(r5.getKey() + ':' + r5.getValue() + ',');
            goto L4
        L7:
            if (r3.length() <= 0) goto L10;
            r3.setLength(r3.length() - 1);
        L10:
            return r3.toString();
        }

        public void add(String r3, String r4) {
            this.mapping.add(new Pair(r3, r4));
        }
    }

    public PairedTextEncodedStringNullTerminated(String r3, AbstractTagFrameBody r4) {
        super(r3, r4);
        this.value = new ValuePairs();
    }

    public boolean canBeEncoded() {
        Iterator r3 = ValuePairs.access$000((ValuePairs) this.value).iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        Pair r4 = (Pair) r3.next();
        if (new TextEncodedStringNullTerminated(this.identifier, this.frameBody, r4.getValue()).canBeEncoded() == true) goto L4;
        return false;
    L9:
        return true;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof PairedTextEncodedStringNullTerminated) == true) goto L10;
        return false;
    L10:
        return EqualsUtil.areEqual(this.value, ((PairedTextEncodedStringNullTerminated) r3).value);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public int getSize() {
        return this.size;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public /* bridge */ /* synthetic */ Object getValue() {
        return getValue();
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r5, int r6) throws InvalidDataTypeException {
        AbstractDataType.logger.finer("Reading PairTextEncodedStringNullTerminated from array from offset:" + r6);
    L27:
        TextEncodedStringNullTerminated r3 = new TextEncodedStringNullTerminated(this.identifier, this.frameBody);     // Catch: InvalidDataTypeException -> L24
        r3.readByteArray(r5, r6);     // Catch: InvalidDataTypeException -> L24
        this.size += r3.getSize();     // Catch: InvalidDataTypeException -> L24
        r6 = r6 + r3.getSize();     // Catch: InvalidDataTypeException -> L24
        if (r3.getSize() == 0) goto L22;
        TextEncodedStringNullTerminated r4 = new TextEncodedStringNullTerminated(this.identifier, this.frameBody);     // Catch: InvalidDataTypeException -> L15
        r4.readByteArray(r5, r6);     // Catch: InvalidDataTypeException -> L15
        this.size += r4.getSize();     // Catch: InvalidDataTypeException -> L15
        r6 = r6 + r4.getSize();     // Catch: InvalidDataTypeException -> L15
        if (r4.getSize() == 0) goto L22;
        ((ValuePairs) this.value).add((String) r3.getValue(), (String) r4.getValue());     // Catch: InvalidDataTypeException -> L15
    L11:
        if (this.size != 0) goto L27;
        AbstractDataType.logger.warning("No null terminated Strings found");
        throw new InvalidDataTypeException("No null terminated Strings found");
    L16:
        if (r6 >= r5.length) goto L22;
        TextEncodedStringSizeTerminated r7 = new TextEncodedStringSizeTerminated(this.identifier, this.frameBody);     // Catch: InvalidDataTypeException -> L24
        r7.readByteArray(r5, r6);     // Catch: InvalidDataTypeException -> L24
        this.size += r7.getSize();     // Catch: InvalidDataTypeException -> L24
        r7.getSize();     // Catch: InvalidDataTypeException -> L24
        if (r7.getSize() == 0) goto L22;
        ((ValuePairs) this.value).add((String) r3.getValue(), (String) r7.getValue());     // Catch: InvalidDataTypeException -> L24
    L22:
        AbstractDataType.logger.finer("Read  PairTextEncodedStringNullTerminated:" + this.value + " size:" + this.size);
    }

    public String toString() {
        return this.value.toString();
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public byte[] writeByteArray() {
        AbstractDataType.logger.finer("Writing PairTextEncodedStringNullTerminated");
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        Iterator r4 = ValuePairs.access$000((ValuePairs) this.value).iterator();     // Catch: IOException -> L8
        int r5 = 0;
    L5:
        if (r4.hasNext() == false) goto L10;
        Pair r6 = (Pair) r4.next();     // Catch: IOException -> L8
        TextEncodedStringNullTerminated r7 = new TextEncodedStringNullTerminated(this.identifier, this.frameBody, r6.getKey());     // Catch: IOException -> L8
        r3.write(r7.writeByteArray());     // Catch: IOException -> L8
        int r8 = r5 + r7.getSize();     // Catch: IOException -> L8
        TextEncodedStringNullTerminated r9 = new TextEncodedStringNullTerminated(this.identifier, this.frameBody, r6.getValue());     // Catch: IOException -> L8
        r3.write(r9.writeByteArray());     // Catch: IOException -> L8
        r5 = r8 + r9.getSize();
        goto L5
    L10:
        this.size = r5;
        AbstractDataType.logger.finer("Written PairTextEncodedStringNullTerminated");
        return r3.toByteArray();
    L8:
        e = move-exception;
        AbstractDataType.logger.log(Level.SEVERE, "IOException in MultipleTextEncodedStringNullTerminated when writing byte array", e);
        throw new RuntimeException(e);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public ValuePairs getValue() {
        return (ValuePairs) this.value;
    }

    public PairedTextEncodedStringNullTerminated(TextEncodedStringSizeTerminated r3) {
        super(r3);
        this.value = new ValuePairs();
    }

    public PairedTextEncodedStringNullTerminated(PairedTextEncodedStringNullTerminated r3) {
        super(r3);
    }
}
