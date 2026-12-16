package org.jaudiotagger.tag.datatype;

import com.loopj.android.http.AsyncHttpResponseHandler;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

/* JADX INFO: loaded from: classes4.dex */
public class TextEncodedStringSizeTerminated extends AbstractString {
    public TextEncodedStringSizeTerminated(String r3, AbstractTagFrameBody r4) {
        super(r3, r4);
    }

    public static List<String> splitByNullSeperator(String r3) {
        List<String> r4 = Arrays.asList(r3.split("\\u0000"));
        if (r4.size() != 0) goto L6;
        ArrayList r5 = new ArrayList(1);
        r5.add("");
        return r5;
    L6:
        return r4;
    }

    public void addValue(String r3) {
        setValue(this.value + WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR + r3);
    }

    protected void checkTrailingNull(List<String> r3, String r4) {
        if (TagOptionSingleton.getInstance().isRemoveTrailingTerminatorOnWrite() == false) goto L5;
        return;
    L5:
        if (r4.length() > 0) goto L7;
        return;
    L7:
        if (r4.charAt(r4.length() - 1) != 0) goto L12;
        r3.set(r3.size() - 1, r3.get(r3.size() - 1) + 0);
        return;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof TextEncodedStringSizeTerminated) == true) goto L8;
        return false;
    L8:
        if (super.equals(r3) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public int getNumberOfValues() {
        return splitByNullSeperator((String) this.value).size();
    }

    public String getValueAtIndex(int r3) {
        return splitByNullSeperator((String) this.value).get(r3);
    }

    public String getValueWithoutTrailingNull() {
        List<String> r3 = splitByNullSeperator((String) this.value);
        StringBuffer r4 = new StringBuffer();
        int r5 = 0;
    L4:
        if (r5 >= r3.size()) goto L9;
        if (r5 == 0) goto L7;
        r4.append(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR);
    L7:
        r4.append(r3.get(r5));
        r5 = r5 + 1;
        goto L4
    L9:
        return r4.toString();
    }

    public List<String> getValues() {
        return splitByNullSeperator((String) this.value);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r7, int r8) throws InvalidDataTypeException {
        AbstractDataType.logger.finest("Reading from array from offset:" + r8);
        if (TagOptionSingleton.getInstance().isAndroid() == false) goto L5;
        int r3 = r7.length - r8;
        byte[] r4 = new byte[r3];
        System.arraycopy(r7, r8, r4, 0, r3);
        ByteBuffer r5 = ByteBuffer.wrap(r4);
    L6:
        CharBuffer r6 = CharBuffer.allocate(r7.length - r8);
        CharsetDecoder r9 = getCorrectDecoder(r5);
        CoderResult r10 = r9.decode(r5, r6, true);
        if (r10.isError() == false) goto L9;
        AbstractDataType.logger.warning("Decoding error:" + r10.toString());
    L9:
        r9.flush(r6);
        r6.flip();
        if (StandardCharsets.UTF_16.equals(getTextEncodingCharSet()) == false) goto L12;
        this.value = r6.toString().replace(AsyncHttpResponseHandler.UTF8_BOM, "").replace("\ufffe", "");
    L13:
        setSize(r7.length - r8);
        AbstractDataType.logger.finest("Read SizeTerminatedString:" + this.value + " size:" + this.size);
        return;
    L12:
        this.value = r6.toString();
        goto L13
    L5:
        r5 = ByteBuffer.wrap(r7, r8, r7.length - r8).slice();
        goto L6
    }

    protected void stripTrailingNull() {
        if (TagOptionSingleton.getInstance().isRemoveTrailingTerminatorOnWrite() == false) goto L10;
        String r3 = (String) this.value;
        if (r3.length() > 0) goto L7;
        return;
    L7:
        if (r3.charAt(r3.length() - 1) != 0) goto L12;
        this.value = r3.substring(0, r3.length() - 1);
        return;
    L12:
        return;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public byte[] writeByteArray() {
        Charset r3 = getTextEncodingCharSet();
        stripTrailingNull();     // Catch: CharacterCodingException -> L8
        String r4 = (String) this.value;     // Catch: CharacterCodingException -> L8
        if (StandardCharsets.UTF_16.equals(r3) == true) goto L6;
        Charset r5 = null;
    L12:
        ByteBuffer r6 = ByteBuffer.allocate((r4.length() + 3) * 3);     // Catch: CharacterCodingException -> L8
        List<String> r7 = splitByNullSeperator(r4);     // Catch: CharacterCodingException -> L8
        checkTrailingNull(r7, r4);     // Catch: CharacterCodingException -> L8
        int r8 = 0;
    L14:
        if (r8 >= r7.size()) goto L23;
        String r9 = r7.get(r8);     // Catch: CharacterCodingException -> L8
        if (StandardCharsets.UTF_16LE.equals(r5) == false) goto L19;
        r6.put(writeStringUTF16LEBOM(r9, r8, r7.size()));     // Catch: CharacterCodingException -> L8
    L22:
        r8 = r8 + 1;     // Catch: CharacterCodingException -> L8
        goto L14
    L19:
        if (StandardCharsets.UTF_16BE.equals(r5) == false) goto L21;
        r6.put(writeStringUTF16BEBOM(r9, r8, r7.size()));     // Catch: CharacterCodingException -> L8
        goto L22
    L21:
        CharsetEncoder r10 = r3.newEncoder();     // Catch: CharacterCodingException -> L8
        CodingErrorAction r11 = CodingErrorAction.IGNORE;     // Catch: CharacterCodingException -> L8
        r10.onMalformedInput(r11);     // Catch: CharacterCodingException -> L8
        r10.onUnmappableCharacter(r11);     // Catch: CharacterCodingException -> L8
        r6.put(writeString(r10, r9, r8, r7.size()));     // Catch: CharacterCodingException -> L8
        goto L22
    L23:
        r6.flip();     // Catch: CharacterCodingException -> L8
        int r12 = r6.limit();     // Catch: CharacterCodingException -> L8
        byte[] r13 = new byte[r12];     // Catch: CharacterCodingException -> L8
        r6.rewind();     // Catch: CharacterCodingException -> L8
        r6.get(r13, 0, r6.limit());     // Catch: CharacterCodingException -> L8
        setSize(r12);     // Catch: CharacterCodingException -> L8
        return r13;
    L6:
        if (TagOptionSingleton.getInstance().isEncodeUTF16BomAsLittleEndian() == false) goto L10;
        r5 = StandardCharsets.UTF_16LE;     // Catch: CharacterCodingException -> L8
        goto L12
    L10:
        r5 = StandardCharsets.UTF_16BE;     // Catch: CharacterCodingException -> L8
    L8:
        e = move-exception;
        AbstractDataType.logger.severe(e.getMessage() + ":" + r3 + ":" + this.value);
        throw new RuntimeException(e);
    }

    protected ByteBuffer writeString(CharsetEncoder r3, String r4, int r5, int r6) throws CharacterCodingException {
        if ((r5 + 1) != r6) goto L5;
        ByteBuffer r7 = r3.encode(CharBuffer.wrap(r4));
    L6:
        r7.rewind();
        return r7;
    L5:
        r7 = r3.encode(CharBuffer.wrap(r4 + 0));
        goto L6
    }

    protected ByteBuffer writeStringUTF16BEBOM(String r3, int r4, int r5) throws CharacterCodingException {
        CharsetEncoder r6 = StandardCharsets.UTF_16BE.newEncoder();
        CodingErrorAction r7 = CodingErrorAction.IGNORE;
        r6.onMalformedInput(r7);
        r6.onUnmappableCharacter(r7);
        if ((r4 + 1) != r5) goto L5;
        ByteBuffer r8 = r6.encode(CharBuffer.wrap(65279 + r3));
    L6:
        r8.rewind();
        return r8;
    L5:
        r8 = r6.encode(CharBuffer.wrap(65279 + r3 + 0));
        goto L6
    }

    protected ByteBuffer writeStringUTF16LEBOM(String r3, int r4, int r5) throws CharacterCodingException {
        CharsetEncoder r6 = StandardCharsets.UTF_16LE.newEncoder();
        CodingErrorAction r7 = CodingErrorAction.IGNORE;
        r6.onMalformedInput(r7);
        r6.onUnmappableCharacter(r7);
        if ((r4 + 1) != r5) goto L5;
        ByteBuffer r8 = r6.encode(CharBuffer.wrap(65279 + r3));
    L6:
        r8.rewind();
        return r8;
    L5:
        r8 = r6.encode(CharBuffer.wrap(65279 + r3 + 0));
        goto L6
    }

    public TextEncodedStringSizeTerminated(TextEncodedStringSizeTerminated r3) {
        super(r3);
    }
}
