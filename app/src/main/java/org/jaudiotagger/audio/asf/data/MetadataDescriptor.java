package org.jaudiotagger.audio.asf.data;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.logging.Logger;
import org.jaudiotagger.audio.asf.util.Utils;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.TagOptionSingleton;

/* JADX INFO: loaded from: classes7.dex */
public class MetadataDescriptor implements Comparable<MetadataDescriptor>, Cloneable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final long DWORD_MAXVALUE = 0;
    private static final Logger LOGGER = null;
    public static final int MAX_LANG_INDEX = 127;
    public static final int MAX_STREAM_NUMBER = 127;
    public static final BigInteger QWORD_MAXVALUE = null;
    public static final int TYPE_BINARY = 1;
    public static final int TYPE_BOOLEAN = 2;
    public static final int TYPE_DWORD = 3;
    public static final int TYPE_GUID = 6;
    public static final int TYPE_QWORD = 4;
    public static final int TYPE_STRING = 0;
    public static final int TYPE_WORD = 5;
    public static final int WORD_MAXVALUE = 65535;
    private final ContainerType containerType;
    private byte[] content;
    private int descriptorType;
    private int languageIndex;
    private final String name;
    private int streamNumber;

    static {
        DWORD_MAXVALUE = new BigInteger("FFFFFFFF", 16).longValue();
        LOGGER = Logger.getLogger("org.jaudiotagger.audio.asf.data");
        QWORD_MAXVALUE = new BigInteger("FFFFFFFFFFFFFFFF", 16);
    }

    public MetadataDescriptor(ContainerType r7, String r8, int r9) {
        this(r7, r8, r9, 0, 0);
    }

    public BigInteger asNumber() {
        switch(this.descriptorType) {
            case 0: goto L13;
            case 1: goto L9;
            case 2: goto L9;
            case 3: goto L9;
            case 4: goto L9;
            case 5: goto L9;
            case 6: goto L7;
            default: goto L5;
        };
    L13:
        BigInteger r3 = new BigInteger(getString(), 10);
    L14:
        if (r3 != null) goto L21;
        int r4 = this.content.length;
        byte[] r5 = new byte[r4];
        int r6 = 0;
    L16:
        if (r6 >= r4) goto L19;
        byte[] r7 = this.content;
        int r8 = r6 + 1;
        r5[r6] = r7[r7.length - r8];
        r6 = r8;
        goto L16
    L19:
        return new BigInteger(1, r5);
    L21:
        return r3;
    L5:
        throw new IllegalStateException();
    L7:
        throw new NumberFormatException("GUID cannot be converted to a number.");
    L9:
        if (this.content.length > 8) goto L12;
        r3 = null;
        goto L14
    L12:
        throw new NumberFormatException("Binary data would exceed QWORD");
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(MetadataDescriptor r3) {
        return compareTo2(r3);
    }

    public MetadataDescriptor createCopy() {
        MetadataDescriptor r3 = new MetadataDescriptor(this.containerType, this.name, this.descriptorType, this.streamNumber, this.languageIndex);
        r3.content = getRawData();
        return r3;
    }

    public boolean equals(Object r5) {
        if ((r5 instanceof MetadataDescriptor) == true) goto L5;
    L18:
        return false;
    L5:
        if (r5 != this) goto L7;
        return true;
    L7:
        MetadataDescriptor r6 = (MetadataDescriptor) r5;
        if (r6.getName().equals(getName()) == false) goto L18;
        if (r6.descriptorType != this.descriptorType) goto L18;
        if (r6.languageIndex != this.languageIndex) goto L18;
        if (r6.streamNumber != this.streamNumber) goto L18;
        if (Arrays.equals(this.content, r6.content) == false) goto L18;
        return true;
    }

    public boolean getBoolean() {
        byte[] r3 = this.content;
        if (r3.length > 0) goto L5;
    L8:
        return false;
    L5:
        if (r3[0] == 0) goto L8;
        return true;
    }

    @Deprecated
    public byte[] getBytes() {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        writeInto(r3, this.containerType);     // Catch: IOException -> L5
    L8:
        return r3.toByteArray();
    L5:
        e = move-exception;
        LOGGER.warning(e.getMessage());
        goto L8
    }

    public ContainerType getContainerType() {
        return this.containerType;
    }

    public int getCurrentAsfSize(ContainerType r5) {
        ContainerType r3 = ContainerType.EXTENDED_CONTENT;
        if (r5 == r3) goto L5;
        int r4 = 14;
    L6:
        int r6 = r4 + (getName().length() * 2);
        if (getType() != 2) goto L13;
        int r7 = r6 + 2;
        if (r5 == r3) goto L11;
        return r7;
    L11:
        return r6 + 4;
    L13:
        int r8 = r6 + this.content.length;
        if (getType() == 0) goto L16;
        return r8;
    L16:
        return r8 + 2;
    L5:
        r4 = 8;
        goto L6
    }

    public GUID getGuid() {
        if (getType() == 6) goto L5;
        return null;
    L5:
        if (this.content.length == 16) goto L7;
        return null;
    L7:
        return new GUID(this.content);
    }

    public int getLanguageIndex() {
        return this.languageIndex;
    }

    public String getName() {
        return this.name;
    }

    public long getNumber() {
        int r3 = getType();
        int r4 = 2;
        if (r3 != 2) goto L5;
        r4 = 1;
    L16:
        if (r4 > this.content.length) goto L22;
        long r5 = 0;
        int r6 = 0;
    L18:
        if (r6 >= r4) goto L20;
        r5 = r5 | ((((long) this.content[r6]) & 255) << (r6 * 8));
        r6 = r6 + 1;
        goto L18
    L20:
        return r5;
    L22:
        throw new IllegalStateException("The stored data cannot represent the type of current object.");
    L5:
        if (r3 == 3) goto L13;
        if (r3 != 4) goto L8;
        r4 = 8;
        goto L16
    L8:
        if (r3 == 5) goto L16;
        throw new UnsupportedOperationException("The current type doesn't allow an interpretation as a number. (" + getType() + ")");
    L13:
        r4 = 4;
        goto L16
    }

    public byte[] getRawData() {
        byte[] r3 = this.content;
        byte[] r4 = new byte[r3.length];
        System.arraycopy(r3, 0, r4, 0, r3.length);
        return r4;
    }

    public int getRawDataSize() {
        return this.content.length;
    }

    public int getStreamNumber() {
        return this.streamNumber;
    }

    public String getString() {
        switch(getType()) {
            case 0: goto L23;
            case 1: goto L16;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L13;
            case 5: goto L13;
            case 6: goto L7;
            default: goto L5;
        };
    L16:
        return "binary data";
    L23:
        return new String(this.content, "UTF-16LE");
    L20:
        e = move-exception;
        LOGGER.warning(e.getMessage());
        return null;
    L5:
        throw new IllegalStateException("Current type is not known.");
    L7:
        if (getGuid() != null) goto L11;
        return "Invalid GUID";
    L11:
        return getGuid().toString();
    L13:
        return String.valueOf(getNumber());
    L15:
        return String.valueOf(getBoolean());
    }

    public int getType() {
        return this.descriptorType;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public boolean isEmpty() {
        if (this.content.length != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void setBinaryValue(byte[] r7) throws IllegalArgumentException {
        this.containerType.assertConstraints(this.name, r7, this.descriptorType, this.streamNumber, this.languageIndex);
        this.content = (byte[]) r7.clone();
        this.descriptorType = 1;
    }

    public void setBooleanValue(boolean r3) {
        this.content = new byte[]{r3 ? 1 : 0};
        this.descriptorType = 2;
    }

    public void setDWordValue(long r3) {
        if (r3 < 0) goto L9;
        if (r3 > DWORD_MAXVALUE) goto L9;
        this.content = Utils.getBytes(r3, 4);
        this.descriptorType = 3;
        return;
    L9:
        throw new IllegalArgumentException("value out of range (0-" + DWORD_MAXVALUE + ")");
    }

    public void setGUIDValue(GUID r7) {
        this.containerType.assertConstraints(this.name, r7.getBytes(), 6, this.streamNumber, this.languageIndex);
        this.content = r7.getBytes();
        this.descriptorType = 6;
    }

    public void setLanguageIndex(int r7) {
        this.containerType.assertConstraints(this.name, this.content, this.descriptorType, this.streamNumber, r7);
        this.languageIndex = r7;
    }

    public void setQWordValue(BigInteger r5) throws IllegalArgumentException {
        if (r5 == null) goto L20;
        if (BigInteger.ZERO.compareTo(r5) > 0) goto L18;
        if (QWORD_MAXVALUE.compareTo(r5) < 0) goto L16;
        this.content = new byte[8];
        byte[] r6 = r5.toByteArray();
        if (r6.length > 8) goto L12;
        int r3 = r6.length - 1;
    L10:
        if (r3 < 0) goto L13;
        this.content[r6.length - (r3 + 1)] = r6[r3];
        r3 = r3 - 1;
    L13:
        this.descriptorType = 4;
        return;
    L12:
        Arrays.fill(this.content, (byte) -1);
        goto L13
    L16:
        throw new IllegalArgumentException("Value exceeds QWORD (64 bit unsigned)");
    L18:
        throw new IllegalArgumentException("Only unsigned values allowed (no negative)");
    L20:
        throw new NumberFormatException("null");
    }

    public void setStreamNumber(int r7) {
        this.containerType.assertConstraints(this.name, this.content, this.descriptorType, r7, this.languageIndex);
        this.streamNumber = r7;
    }

    public void setString(String r5) throws IllegalArgumentException {
    L6:
        e = move-exception;
        throw new IllegalArgumentException("Value cannot be parsed as Number or is out of range (\"" + r5 + "\")", e);
    L3:
        switch(getType()) {
            case 0: goto L20;
            case 1: goto L19;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            default: goto L5;
        };     // Catch: NumberFormatException -> L6
    L8:
        setGUIDValue(GUID.parseGUID(r5));     // Catch: NumberFormatException -> L6
        return;
    L10:
        setWordValue(Integer.parseInt(r5));     // Catch: NumberFormatException -> L6
        return;
    L12:
        setQWordValue(new BigInteger(r5, 10));     // Catch: NumberFormatException -> L6
        return;
    L14:
        setDWordValue(Long.parseLong(r5));     // Catch: NumberFormatException -> L6
        return;
    L16:
        setBooleanValue(Boolean.parseBoolean(r5));     // Catch: NumberFormatException -> L6
        return;
    L20:
        setStringValue(r5);     // Catch: NumberFormatException -> L6
        return;
    L5:
        throw new IllegalStateException();     // Catch: NumberFormatException -> L6
    L19:
        throw new IllegalArgumentException("Cannot interpret binary as string.");     // Catch: NumberFormatException -> L6
    }

    public void setStringValue(String r5) throws IllegalArgumentException {
        if (r5 != null) goto L5;
        this.content = new byte[0];
    L15:
        this.descriptorType = 0;
        return;
    L5:
        byte[] r6 = Utils.getBytes(r5, AsfHeader.ASF_CHARSET);
        if (getContainerType().isWithinValueRange(r6.length) == false) goto L9;
        this.content = r6;
        goto L15
    L9:
        if (TagOptionSingleton.getInstance().isTruncateTextWithoutErrors() == false) goto L18;
        int r3 = (int) getContainerType().getMaximumDataLength().longValue();
        if ((r3 % 2) == 0) goto L14;
        r3 = r3 - 1;
    L14:
        byte[] r4 = new byte[r3];
        this.content = r4;
        System.arraycopy(r6, 0, r4, 0, r4.length);
        goto L15
    L18:
        throw new IllegalArgumentException(ErrorMessage.WMA_LENGTH_OF_DATA_IS_TOO_LARGE.getMsg(new Object[]{Integer.valueOf(r6.length), getContainerType().getMaximumDataLength(), getContainerType().getContainerGUID().getDescription()}));
    }

    public void setWordValue(int r3) throws IllegalArgumentException {
        if (r3 < 0) goto L8;
        if (r3 > 65535) goto L8;
        this.content = Utils.getBytes(r3, 2);
        this.descriptorType = 5;
        return;
    L8:
        throw new IllegalArgumentException("value out of range (0-65535)");
    }

    public String toString() {
        return getName() + " : " + new String[]{"String: ", "Binary: ", "Boolean: ", "DWORD: ", "QWORD:", "WORD:", "GUID:"}[this.descriptorType] + getString() + " (language: " + this.languageIndex + " / stream: " + this.streamNumber + ")";
    }

    public int writeInto(OutputStream r7, ContainerType r8) throws IOException {
        int r3 = getCurrentAsfSize(r8);
        if (this.descriptorType == 2) goto L5;
        byte[] r4 = this.content;
    L10:
        ContainerType r5 = ContainerType.EXTENDED_CONTENT;
        if (r8 == r5) goto L13;
        Utils.writeUINT16(getLanguageIndex(), r7);
        Utils.writeUINT16(getStreamNumber(), r7);
    L13:
        Utils.writeUINT16((getName().length() * 2) + 2, r7);
        if (r8 != r5) goto L16;
        r7.write(Utils.getBytes(getName(), AsfHeader.ASF_CHARSET));
        r7.write(AsfHeader.ZERO_TERM);
    L16:
        int r6 = getType();
        Utils.writeUINT16(r6, r7);
        int r9 = r4.length;
        if (r6 != 0) goto L19;
        r9 = r9 + 2;
    L19:
        if (r8 != r5) goto L21;
        Utils.writeUINT16(r9, r7);
    L22:
        if (r8 == r5) goto L24;
        r7.write(Utils.getBytes(getName(), AsfHeader.ASF_CHARSET));
        r7.write(AsfHeader.ZERO_TERM);
    L24:
        r7.write(r4);
        if (r6 != 0) goto L27;
        r7.write(AsfHeader.ZERO_TERM);
    L27:
        return r3;
    L21:
        Utils.writeUINT32(r9, r7);
        goto L22
    L5:
        if (r8 != ContainerType.EXTENDED_CONTENT) goto L7;
        int r10 = 4;
    L8:
        r4 = new byte[r10];
        r4[0] = getBoolean() ? 1 : 0;
        goto L10
    L7:
        r10 = 2;
        goto L8
    }

    public MetadataDescriptor(ContainerType r9, String r10, int r11, int r12, int r13) {
        this.content = new byte[0];
        this.languageIndex = 0;
        this.streamNumber = 0;
        r9.assertConstraints(r10, new byte[0], r11, r12, r13);
        this.containerType = r9;
        this.name = r10;
        this.descriptorType = r11;
        this.streamNumber = r12;
        this.languageIndex = r13;
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(MetadataDescriptor r3) {
        return getName().compareTo(r3.getName());
    }

    public MetadataDescriptor(String r3) {
        this(r3, 0);
    }

    public MetadataDescriptor(String r7, int r8) {
        this(ContainerType.METADATA_LIBRARY_OBJECT, r7, r8, 0, 0);
    }

    public void setQWordValue(long r3) {
        if (r3 < 0) goto L7;
        this.content = Utils.getBytes(r3, 8);
        this.descriptorType = 4;
        return;
    L7:
        throw new IllegalArgumentException("value out of range (0-" + QWORD_MAXVALUE.toString() + ")");
    }
}
