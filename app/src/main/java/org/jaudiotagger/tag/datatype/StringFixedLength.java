package org.jaudiotagger.tag.datatype;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.valuepair.TextEncoding;

/* JADX INFO: loaded from: classes4.dex */
public class StringFixedLength extends AbstractString {
    public StringFixedLength(String r3, AbstractTagFrameBody r4, int r5) {
        super(r3, r4);
        if (r5 < 0) goto L7;
        setSize(r5);
        return;
    L7:
        throw new IllegalArgumentException("size is less than zero: " + r5);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r4) {
        if ((r4 instanceof StringFixedLength) == true) goto L6;
        return false;
    L6:
        if (this.size == ((StringFixedLength) r4).size) goto L8;
    L11:
        return false;
    L8:
        if (super.equals(r4) == false) goto L11;
        return true;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractString
    protected Charset getTextEncodingCharSet() {
        byte r3 = getBody().getTextEncoding();
        Charset r4 = TextEncoding.getInstanceOf().getCharsetForId(r3);
        AbstractDataType.logger.finest("text encoding:" + r3 + " charset:" + r4.name());
        return r4;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r5, int r6) throws InvalidDataTypeException {
        AbstractDataType.logger.config("Reading from array from offset:" + r6);
        CharsetDecoder r3 = getTextEncodingCharSet().newDecoder();     // Catch: CharacterCodingException -> L8
        AbstractDataType.logger.finest("Array length is:" + r5.length + "offset is:" + r6 + "Size is:" + this.size);     // Catch: CharacterCodingException -> L8
        int r4 = r5.length - r6;     // Catch: CharacterCodingException -> L8
        int r7 = this.size;     // Catch: CharacterCodingException -> L8
        if (r4 < r7) goto L13;
        String r8 = r3.decode(ByteBuffer.wrap(r5, r6, r7)).toString();     // Catch: CharacterCodingException -> L8
        if (r8 == null) goto L11;
        this.value = r8;     // Catch: CharacterCodingException -> L8
    L15:
        AbstractDataType.logger.config("Read StringFixedLength:" + this.value);
        return;
    L11:
        throw new NullPointerException("String is null");     // Catch: CharacterCodingException -> L8
    L13:
        throw new InvalidDataTypeException("byte array is to small to retrieve string of declared length:" + this.size);     // Catch: CharacterCodingException -> L8
    L8:
        e = move-exception;
        AbstractDataType.logger.severe(e.getMessage());
        this.value = "";
        goto L15
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public byte[] writeByteArray() {
        int r5 = 0;
        if (this.value != null) goto L39;
        AbstractDataType.logger.warning("Value of StringFixedlength Field is null using default value instead");
        byte[] r3 = new byte[this.size];
    L6:
        if (r5 >= this.size) goto L8;
        r3[r5] = 32;
        r5 = r5 + 1;
        goto L6
    L8:
        return r3;
    L39:
        Charset r4 = getTextEncodingCharSet();     // Catch: CharacterCodingException -> L12
        if (StandardCharsets.UTF_16.equals(r4) == false) goto L14;
        ByteBuffer r6 = StandardCharsets.UTF_16LE.newEncoder().encode(CharBuffer.wrap(65279 + ((String) this.value)));     // Catch: CharacterCodingException -> L12
    L15:
        if (r6 != null) goto L17;
        AbstractDataType.logger.warning("There was a serious problem writing the following StringFixedlength Field:" + this.value + ":using default value instead");
        byte[] r7 = new byte[this.size];
    L31:
        if (r5 >= this.size) goto L33;
        r7[r5] = 32;
        r5 = r5 + 1;
        goto L31
    L33:
        return r7;
    L17:
        if (r6.limit() != this.size) goto L21;
        byte[] r8 = new byte[r6.limit()];
        r6.get(r8, 0, r6.limit());
        return r8;
    L21:
        if (r6.limit() <= this.size) goto L24;
        AbstractDataType.logger.warning("There was a problem writing the following StringFixedlength Field:" + this.value + " when converted to bytes has length of:" + r6.limit() + " but field was defined with length of:" + this.size + " too long so stripping extra length");
        int r9 = this.size;
        byte[] r10 = new byte[r9];
        r6.get(r10, 0, r9);
        return r10;
    L24:
        AbstractDataType.logger.warning("There was a problem writing the following StringFixedlength Field:" + this.value + " when converted to bytes has length of:" + r6.limit() + " but field was defined with length of:" + this.size + " too short so padding with spaces to make up extra length");
        byte[] r11 = new byte[this.size];
        r6.get(r11, 0, r6.limit());
        int r12 = r6.limit();
    L26:
        if (r12 >= this.size) goto L28;
        r11[r12] = 32;
        r12 = r12 + 1;
        goto L26
    L28:
        return r11;
    L14:
        r6 = r4.newEncoder().encode(CharBuffer.wrap((String) this.value));     // Catch: CharacterCodingException -> L12
    L12:
        e = move-exception;
        AbstractDataType.logger.warning("There was a problem writing the following StringFixedlength Field:" + this.value + ":" + e.getMessage() + "using default value instead");
        byte[] r13 = new byte[this.size];
    L36:
        if (r5 >= this.size) goto L38;
        r13[r5] = 32;
        r5 = r5 + 1;
        goto L36
    L38:
        return r13;
    }

    public StringFixedLength(StringFixedLength r3) {
        super(r3);
        this.size = r3.size;
    }
}
