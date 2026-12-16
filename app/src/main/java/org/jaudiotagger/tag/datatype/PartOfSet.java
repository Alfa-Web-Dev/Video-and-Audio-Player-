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
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.valuepair.TextEncoding;
import org.jaudiotagger.tag.options.PadNumberOption;
import org.jaudiotagger.utils.EqualsUtil;

/* JADX INFO: loaded from: classes4.dex */
public class PartOfSet extends AbstractString {

    public static class PartOfSetValue {
        private static final String SEPARATOR = "/";
        private static final Pattern trackNoPattern = null;
        private static final Pattern trackNoPatternWithTotalCount = null;
        private Integer count;
        private String extra;
        private String rawCount;
        private String rawText;
        private String rawTotal;
        private Integer total;

        static {
            trackNoPatternWithTotalCount = Pattern.compile("([0-9]+)/([0-9]+)(.*)", 2);
            trackNoPattern = Pattern.compile("([0-9]+)(.*)", 2);
        }

        public PartOfSetValue() {
            this.rawText = "";
        }

        private void initFromValue(String r5) {
            Matcher r3 = trackNoPatternWithTotalCount.matcher(r5);     // Catch: NumberFormatException -> L10
            if (r3.matches() == false) goto L6;
            this.extra = r3.group(3);     // Catch: NumberFormatException -> L10
            this.count = Integer.valueOf(Integer.parseInt(r3.group(1)));     // Catch: NumberFormatException -> L10
            this.rawCount = r3.group(1);     // Catch: NumberFormatException -> L10
            this.total = Integer.valueOf(Integer.parseInt(r3.group(2)));     // Catch: NumberFormatException -> L10
            this.rawTotal = r3.group(2);     // Catch: NumberFormatException -> L10
            return;
        L6:
            Matcher r6 = trackNoPattern.matcher(r5);     // Catch: NumberFormatException -> L10
            if (r6.matches() == false) goto L13;
            this.extra = r6.group(2);     // Catch: NumberFormatException -> L10
            this.count = Integer.valueOf(Integer.parseInt(r6.group(1)));     // Catch: NumberFormatException -> L10
            this.rawCount = r6.group(1);     // Catch: NumberFormatException -> L10
            return;
        L13:
            return;
        L10:
            this.count = 0;
        }

        private void padNumber(StringBuffer r7, Integer r8, PadNumberOption r9) {
            if (r8 != null) goto L4;
            return;
        L4:
            if (r9 != PadNumberOption.PAD_ONE_ZERO) goto L14;
            if (r8.intValue() > 0) goto L8;
        L11:
            r7.append(r8.intValue());
            return;
        L8:
            if (r8.intValue() >= 10) goto L11;
            r7.append("0");
            r7.append(r8);
            return;
        L14:
            if (r9 != PadNumberOption.PAD_TWO_ZERO) goto L30;
            if (r8.intValue() <= 0) goto L22;
            if (r8.intValue() >= 10) goto L22;
            r7.append("00");
            r7.append(r8);
            return;
        L22:
            if (r8.intValue() > 9) goto L24;
        L27:
            r7.append(r8.intValue());
            return;
        L24:
            if (r8.intValue() >= 100) goto L27;
            r7.append("0");
            r7.append(r8);
            return;
        L30:
            if (r9 == PadNumberOption.PAD_THREE_ZERO) goto L32;
            return;
        L32:
            if (r8.intValue() <= 0) goto L38;
            if (r8.intValue() >= 10) goto L38;
            r7.append("000");
            r7.append(r8);
            return;
        L38:
            if (r8.intValue() <= 9) goto L44;
            if (r8.intValue() >= 100) goto L44;
            r7.append("00");
            r7.append(r8);
            return;
        L44:
            if (r8.intValue() > 99) goto L46;
        L49:
            r7.append(r8.intValue());
            return;
        L46:
            if (r8.intValue() >= 1000) goto L49;
            r7.append("0");
            r7.append(r8);
        }

        private void resetValueFromCounts() {
            StringBuffer r3 = new StringBuffer();
            String r4 = this.rawCount;
            if (r4 == null) goto L5;
            r3.append(r4);
        L7:
            if (this.rawTotal == null) goto L9;
            r3.append(SEPARATOR + this.rawTotal);
        L9:
            String r5 = this.extra;
            if (r5 == null) goto L12;
            r3.append(r5);
        L12:
            this.rawText = r3.toString();
            return;
        L5:
            r3.append("0");
            goto L7
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof PartOfSetValue) == true) goto L8;
            return false;
        L8:
            PartOfSetValue r6 = (PartOfSetValue) r5;
            if (EqualsUtil.areEqual(getCount(), r6.getCount()) == true) goto L11;
        L13:
            return false;
        L11:
            if (EqualsUtil.areEqual(getTotal(), r6.getTotal()) == false) goto L13;
            return true;
        }

        public Integer getCount() {
            return this.count;
        }

        public String getCountAsText() {
            StringBuffer r3 = new StringBuffer();
            if (TagOptionSingleton.getInstance().isPadNumbers() == false) goto L5;
            padNumber(r3, this.count, TagOptionSingleton.getInstance().getPadNumberTotalLength());
            return r3.toString();
        L5:
            return this.rawCount;
        }

        public String getRawValue() {
            return this.rawText;
        }

        public Integer getTotal() {
            return this.total;
        }

        public String getTotalAsText() {
            StringBuffer r3 = new StringBuffer();
            if (TagOptionSingleton.getInstance().isPadNumbers() == false) goto L5;
            padNumber(r3, this.total, TagOptionSingleton.getInstance().getPadNumberTotalLength());
            return r3.toString();
        L5:
            return this.rawTotal;
        }

        public void setCount(Integer r3) {
            this.count = r3;
            this.rawCount = r3.toString();
            resetValueFromCounts();
        }

        public void setRawValue(String r3) {
            this.rawText = r3;
            initFromValue(r3);
        }

        public void setTotal(Integer r3) {
            this.total = r3;
            this.rawTotal = r3.toString();
            resetValueFromCounts();
        }

        public String toString() {
            StringBuffer r3 = new StringBuffer();
            if (TagOptionSingleton.getInstance().isPadNumbers() == false) goto L5;
            Integer r4 = this.count;
            if (r4 == null) goto L10;
            padNumber(r3, r4, TagOptionSingleton.getInstance().getPadNumberTotalLength());
        L13:
            if (this.total == null) goto L15;
            r3.append(SEPARATOR);
            padNumber(r3, this.total, TagOptionSingleton.getInstance().getPadNumberTotalLength());
        L15:
            String r5 = this.extra;
            if (r5 == null) goto L19;
            r3.append(r5);
        L19:
            return r3.toString();
        L10:
            if (this.total == null) goto L13;
            padNumber(r3, 0, TagOptionSingleton.getInstance().getPadNumberTotalLength());
            goto L13
        L5:
            return this.rawText;
        }

        public PartOfSetValue(String r3) {
            this.rawText = r3;
            initFromValue(r3);
        }

        public void setCount(String r3) {
            this.count = Integer.valueOf(Integer.parseInt(r3));     // Catch: NumberFormatException -> L4
            this.rawCount = r3;     // Catch: NumberFormatException -> L4
            resetValueFromCounts();     // Catch: NumberFormatException -> L4
            return;
        }

        public void setTotal(String r3) {
            this.total = Integer.valueOf(Integer.parseInt(r3));     // Catch: NumberFormatException -> L4
            this.rawTotal = r3;     // Catch: NumberFormatException -> L4
            resetValueFromCounts();     // Catch: NumberFormatException -> L4
            return;
        }

        public PartOfSetValue(Integer r3, Integer r4) {
            this.count = r3;
            this.rawCount = r3.toString();
            this.total = r4;
            this.rawTotal = r4.toString();
            resetValueFromCounts();
        }
    }

    public PartOfSet(String r3, AbstractTagFrameBody r4) {
        super(r3, r4);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof PartOfSet) == true) goto L10;
        return false;
    L10:
        return EqualsUtil.areEqual(this.value, ((PartOfSet) r3).value);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractString
    protected Charset getTextEncodingCharSet() {
        byte r3 = getBody().getTextEncoding();
        Charset r4 = TextEncoding.getInstanceOf().getCharsetForId(r3);
        AbstractDataType.logger.finest("text encoding:" + r3 + " charset:" + r4.name());
        return r4;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public /* bridge */ /* synthetic */ Object getValue() {
        return getValue();
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r7, int r8) throws InvalidDataTypeException {
        AbstractDataType.logger.finest("Reading from array from offset:" + r8);
        CharsetDecoder r3 = getTextEncodingCharSet().newDecoder();
        ByteBuffer r4 = ByteBuffer.wrap(r7, r8, r7.length - r8).slice();
        CharBuffer r5 = CharBuffer.allocate(r7.length - r8);
        r3.reset();
        CoderResult r6 = r3.decode(r4, r5, true);
        if (r6.isError() == false) goto L5;
        AbstractDataType.logger.warning("Decoding error:" + r6.toString());
    L5:
        r3.flush(r5);
        r5.flip();
        this.value = new PartOfSetValue(r5.toString());
        setSize(r7.length - r8);
        AbstractDataType.logger.config("Read SizeTerminatedString:" + this.value + " size:" + this.size);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractString
    public String toString() {
        return this.value.toString();
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public byte[] writeByteArray() {
        String r3 = getValue().toString();
    L10:
        e = move-exception;
        AbstractDataType.logger.severe(e.getMessage());
        throw new RuntimeException(e);
    L4:
        if (TagOptionSingleton.getInstance().isRemoveTrailingTerminatorOnWrite() == true) goto L6;
    L12:
        Charset r4 = getTextEncodingCharSet();     // Catch: CharacterCodingException -> L10
        if (StandardCharsets.UTF_16.equals(r4) == false) goto L15;
        CharsetEncoder r5 = StandardCharsets.UTF_16LE.newEncoder();     // Catch: CharacterCodingException -> L10
        r3 = 65279 + r3;     // Catch: CharacterCodingException -> L10
    L16:
        CodingErrorAction r6 = CodingErrorAction.IGNORE;     // Catch: CharacterCodingException -> L10
        r5.onMalformedInput(r6);     // Catch: CharacterCodingException -> L10
        r5.onUnmappableCharacter(r6);     // Catch: CharacterCodingException -> L10
        ByteBuffer r7 = r5.encode(CharBuffer.wrap(r3));     // Catch: CharacterCodingException -> L10
        int r8 = r7.limit();     // Catch: CharacterCodingException -> L10
        byte[] r9 = new byte[r8];     // Catch: CharacterCodingException -> L10
        r7.get(r9, 0, r7.limit());     // Catch: CharacterCodingException -> L10
        setSize(r8);
        return r9;
    L15:
        r5 = r4.newEncoder();     // Catch: CharacterCodingException -> L10
        goto L16
    L6:
        if (r3.length() <= 0) goto L12;
        if (r3.charAt(r3.length() - 1) != 0) goto L12;
        r3 = r3.substring(0, r3.length() - 1);     // Catch: CharacterCodingException -> L10
        goto L12
    }

    public PartOfSet(PartOfSet r3) {
        super(r3);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public PartOfSetValue getValue() {
        return (PartOfSetValue) this.value;
    }
}
