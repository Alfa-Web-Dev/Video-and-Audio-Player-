package org.jaudiotagger.tag.datatype;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.valuepair.TextEncoding;

/* JADX INFO: loaded from: classes4.dex */
public class TextEncodedStringNullTerminated extends AbstractString {
    public TextEncodedStringNullTerminated(String r3, AbstractTagFrameBody r4) {
        super(r3, r4);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r3) {
        if ((r3 instanceof TextEncodedStringNullTerminated) == true) goto L5;
        return false;
    L5:
        if (super.equals(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractString
    protected Charset getTextEncodingCharSet() {
        byte r3 = getBody().getTextEncoding();
        Charset r4 = TextEncoding.getInstanceOf().getCharsetForId(r3);
        AbstractDataType.logger.finest("text encoding:" + r3 + " charset:" + r4.name());
        return r4;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r8, int r9) throws InvalidDataTypeException {
        if (r9 >= r8.length) goto L45;
        AbstractDataType.logger.finer("Reading from array starting from offset:" + r9);
        Charset r3 = getTextEncodingCharSet();
        ByteBuffer r4 = ByteBuffer.wrap(r8, r9, r8.length - r9);
        boolean r5 = false;
        if (StandardCharsets.ISO_8859_1 != r3) goto L7;
    L10:
        boolean r6 = true;
    L12:
        if (r4.hasRemaining() == false) goto L28;
        if (r4.get() == 0) goto L15;
        if (r6 == true) goto L12;
        if (r4.hasRemaining() == false) goto L12;
        r4.get();
        goto L12
    L15:
        if (r6 == true) goto L16;
        if (r4.hasRemaining() == false) goto L23;
        if (r4.get() != 0) goto L12;
        r4.mark();
        r4.reset();
        int r7 = r4.position() - 2;
        AbstractDataType.logger.finest("UTF16:Null terminator found starting  at:" + r7);
    L17:
        int r10 = r7;
        r5 = true;
    L29:
        if (r5 == false) goto L43;
        AbstractDataType.logger.finest("End Position is:" + r10 + "Offset:" + r9);
        int r11 = r10 - r9;
        int r12 = r11 + 1;
        if (r6 == true) goto L33;
        r12 = r11 + 2;
    L33:
        setSize(r12);
        AbstractDataType.logger.finest("Text size is:" + r11);
        if (r11 != 0) goto L36;
        this.value = "";
    L40:
        AbstractDataType.logger.config("Read NullTerminatedString:" + this.value + " size inc terminator:" + r12);
        return;
    L36:
        ByteBuffer r13 = ByteBuffer.wrap(r8, r9, r11).slice();
        CharBuffer r14 = CharBuffer.allocate(r11);
        CharsetDecoder r15 = getCorrectDecoder(r13);
        CoderResult r16 = r15.decode(r13, r14, true);
        if (r16.isError() == false) goto L39;
        AbstractDataType.logger.warning("Problem decoding text encoded null terminated string:" + r16.toString());
    L39:
        r15.flush(r14);
        r14.flip();
        this.value = r14.toString();
        goto L40
    L43:
        throw new InvalidDataTypeException("Unable to find null terminated string");
    L23:
        r4.mark();
        r4.reset();
        r7 = r4.position() - 1;
        AbstractDataType.logger.warning("UTF16:Should be two null terminator marks but only found one starting at:" + r7);
        goto L17
    L16:
        r4.mark();
        r4.reset();
        r7 = r4.position() - 1;
        AbstractDataType.logger.finest("Null terminator found starting at:" + r7);
        goto L17
    L28:
        r10 = 0;
        goto L29
    L7:
        if (StandardCharsets.UTF_8 == r3) goto L10;
        r6 = false;
        goto L12
    L45:
        throw new InvalidDataTypeException("Unable to find null terminated string");
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public byte[] writeByteArray() {
        AbstractDataType.logger.config("Writing NullTerminatedString." + this.value);
        Charset r3 = getTextEncodingCharSet();
    L8:
        e = move-exception;
        AbstractDataType.logger.severe(e.getMessage() + ":" + r3.name() + ":" + this.value);
        throw new RuntimeException(e);
    L4:
        if (StandardCharsets.UTF_16.equals(r3) == true) goto L6;
        CharsetEncoder r4 = r3.newEncoder();     // Catch: CharacterCodingException -> L8
        CodingErrorAction r5 = CodingErrorAction.IGNORE;     // Catch: CharacterCodingException -> L8
        r4.onMalformedInput(r5);     // Catch: CharacterCodingException -> L8
        r4.onUnmappableCharacter(r5);     // Catch: CharacterCodingException -> L8
        ByteBuffer r6 = r4.encode(CharBuffer.wrap(((String) this.value) + 0));     // Catch: CharacterCodingException -> L8
        byte[] r7 = new byte[r6.limit()];     // Catch: CharacterCodingException -> L8
        r6.get(r7, 0, r6.limit());     // Catch: CharacterCodingException -> L8
    L12:
        setSize(r7.length);
        return r7;
    L6:
        if (TagOptionSingleton.getInstance().isEncodeUTF16BomAsLittleEndian() == false) goto L10;
        CharsetEncoder r8 = StandardCharsets.UTF_16LE.newEncoder();     // Catch: CharacterCodingException -> L8
        CodingErrorAction r9 = CodingErrorAction.IGNORE;     // Catch: CharacterCodingException -> L8
        r8.onMalformedInput(r9);     // Catch: CharacterCodingException -> L8
        r8.onUnmappableCharacter(r9);     // Catch: CharacterCodingException -> L8
        ByteBuffer r10 = r8.encode(CharBuffer.wrap(65279 + ((String) this.value) + 0));     // Catch: CharacterCodingException -> L8
        r7 = new byte[r10.limit()];     // Catch: CharacterCodingException -> L8
        r10.get(r7, 0, r10.limit());     // Catch: CharacterCodingException -> L8
        goto L12
    L10:
        CharsetEncoder r11 = StandardCharsets.UTF_16BE.newEncoder();     // Catch: CharacterCodingException -> L8
        CodingErrorAction r12 = CodingErrorAction.IGNORE;     // Catch: CharacterCodingException -> L8
        r11.onMalformedInput(r12);     // Catch: CharacterCodingException -> L8
        r11.onUnmappableCharacter(r12);     // Catch: CharacterCodingException -> L8
        ByteBuffer r13 = r11.encode(CharBuffer.wrap(65279 + ((String) this.value) + 0));     // Catch: CharacterCodingException -> L8
        r7 = new byte[r13.limit()];     // Catch: CharacterCodingException -> L8
        r13.get(r7, 0, r13.limit());     // Catch: CharacterCodingException -> L8
        goto L12
    }

    public TextEncodedStringNullTerminated(String r3, AbstractTagFrameBody r4, String r5) {
        super(r3, r4, r5);
    }

    public TextEncodedStringNullTerminated(TextEncodedStringNullTerminated r3) {
        super(r3);
    }
}
