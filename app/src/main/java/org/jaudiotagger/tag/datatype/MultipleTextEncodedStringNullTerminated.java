package org.jaudiotagger.tag.datatype;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.logging.Level;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

/* JADX INFO: loaded from: classes4.dex */
public class MultipleTextEncodedStringNullTerminated extends AbstractDataType {

    public static class Values {
        private List<String> valueList;

        public Values() {
            this.valueList = new ArrayList();
        }

        public void add(String r3) {
            this.valueList.add(r3);
        }

        public List<String> getList() {
            return this.valueList;
        }

        public int getNumberOfValues() {
            return this.valueList.size();
        }

        public String toString() {
            StringBuffer r3 = new StringBuffer();
            ListIterator<String> r4 = this.valueList.listIterator();
        L4:
            if (r4.hasNext() == false) goto L9;
            r3.append(r4.next());
            if (r4.hasNext() == false) goto L4;
            r3.append(",");
            goto L4
        L9:
            return r3.toString();
        }
    }

    public MultipleTextEncodedStringNullTerminated(String r3, AbstractTagFrameBody r4) {
        super(r3, r4);
        this.value = new Values();
    }

    public boolean canBeEncoded() {
        ListIterator<String> r3 = ((Values) this.value).getList().listIterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (new TextEncodedStringNullTerminated(this.identifier, this.frameBody, r3.next()).canBeEncoded() == true) goto L4;
        return false;
    L9:
        return true;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r3) {
        if ((r3 instanceof MultipleTextEncodedStringNullTerminated) == true) goto L5;
        return false;
    L5:
        if (super.equals(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public int getSize() {
        return this.size;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r4, int r5) throws InvalidDataTypeException {
        AbstractDataType.logger.finer("Reading MultipleTextEncodedStringNullTerminated from array from offset:" + r5);
    L15:
        TextEncodedStringNullTerminated r3 = new TextEncodedStringNullTerminated(this.identifier, this.frameBody);     // Catch: InvalidDataTypeException -> L14
        r3.readByteArray(r4, r5);     // Catch: InvalidDataTypeException -> L14
        if (r3.getSize() == 0) goto L12;
        ((Values) this.value).add((String) r3.getValue());     // Catch: InvalidDataTypeException -> L14
        this.size += r3.getSize();     // Catch: InvalidDataTypeException -> L14
        r5 = r5 + r3.getSize();
        if (this.size != 0) goto L15;
        AbstractDataType.logger.warning("No null terminated Strings found");
        throw new InvalidDataTypeException("No null terminated Strings found");
    L12:
        AbstractDataType.logger.finer("Read  MultipleTextEncodedStringNullTerminated:" + this.value + " size:" + this.size);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public byte[] writeByteArray() {
        AbstractDataType.logger.finer("Writing MultipleTextEncodedStringNullTerminated");
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        ListIterator<String> r4 = ((Values) this.value).getList().listIterator();     // Catch: IOException -> L8
        int r5 = 0;
    L5:
        if (r4.hasNext() == false) goto L10;
        TextEncodedStringNullTerminated r6 = new TextEncodedStringNullTerminated(this.identifier, this.frameBody, r4.next());     // Catch: IOException -> L8
        r3.write(r6.writeByteArray());     // Catch: IOException -> L8
        r5 = r5 + r6.getSize();
        goto L5
    L10:
        this.size = r5;
        AbstractDataType.logger.finer("Written MultipleTextEncodedStringNullTerminated");
        return r3.toByteArray();
    L8:
        e = move-exception;
        AbstractDataType.logger.log(Level.SEVERE, "IOException in MultipleTextEncodedStringNullTerminated when writing byte array", e);
        throw new RuntimeException(e);
    }

    public MultipleTextEncodedStringNullTerminated(TextEncodedStringSizeTerminated r3) {
        super(r3);
        this.value = new Values();
    }

    public MultipleTextEncodedStringNullTerminated(MultipleTextEncodedStringNullTerminated r3) {
        super(r3);
    }
}
