package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import org.jaudiotagger.audio.asf.util.Utils;
import org.jaudiotagger.logging.ErrorMessage;

/* JADX INFO: loaded from: classes7.dex */
public final enum ContainerType extends Enum<ContainerType> {
    private static final /* synthetic */ ContainerType[] $VALUES = null;
    public static final ContainerType CONTENT_BRANDING = null;
    public static final ContainerType CONTENT_DESCRIPTION = null;
    public static final ContainerType EXTENDED_CONTENT = null;
    public static final ContainerType METADATA_LIBRARY_OBJECT = null;
    public static final ContainerType METADATA_OBJECT = null;
    private final GUID containerGUID;
    private final boolean guidEnabled;
    private final boolean languageEnabled;
    private final BigInteger maximumDataLength;
    private final boolean multiValued;
    private final long perfMaxDataLen;
    private final boolean streamEnabled;

    static {
        ContainerType r3 = new ContainerType("CONTENT_BRANDING", 0, GUID.GUID_CONTENT_BRANDING, 32, false, false, false, false);
        CONTENT_BRANDING = r3;
        ContainerType r4 = new ContainerType("CONTENT_DESCRIPTION", 1, GUID.GUID_CONTENTDESCRIPTION, 16, false, false, false, false);
        CONTENT_DESCRIPTION = r4;
        ContainerType r5 = new ContainerType("EXTENDED_CONTENT", 2, GUID.GUID_EXTENDED_CONTENT_DESCRIPTION, 16, false, false, false, false);
        EXTENDED_CONTENT = r5;
        ContainerType r6 = new ContainerType("METADATA_LIBRARY_OBJECT", 3, GUID.GUID_METADATA_LIBRARY, 32, true, true, true, true);
        METADATA_LIBRARY_OBJECT = r6;
        ContainerType r7 = new ContainerType("METADATA_OBJECT", 4, GUID.GUID_METADATA, 16, false, true, false, true);
        METADATA_OBJECT = r7;
        $VALUES = new ContainerType[]{r3, r4, r5, r6, r7};
    }

    private ContainerType(String r3, int r4, GUID r5, int r6, boolean r7, boolean r8, boolean r9, boolean r10) {
        super(r3, r4);
        this.containerGUID = r5;
        BigInteger r11 = BigInteger.valueOf(2).pow(r6).subtract(BigInteger.ONE);
        this.maximumDataLength = r11;
        if (r11.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) goto L5;
        this.perfMaxDataLen = r11.longValue();
    L6:
        this.guidEnabled = r7;
        this.streamEnabled = r8;
        this.languageEnabled = r9;
        this.multiValued = r10;
        return;
    L5:
        this.perfMaxDataLen = -1;
        goto L6
    }

    public static boolean areInCorrectOrder(ContainerType r3, ContainerType r4) {
        List r5 = Arrays.asList(getOrdered());
        if (r5.indexOf(r3) > r5.indexOf(r4)) goto L6;
        return true;
    L6:
        return false;
    }

    public static ContainerType[] getOrdered() {
        return new ContainerType[]{CONTENT_DESCRIPTION, CONTENT_BRANDING, EXTENDED_CONTENT, METADATA_OBJECT, METADATA_LIBRARY_OBJECT};
    }

    public static ContainerType valueOf(String r3) {
        return (ContainerType) Enum.valueOf(ContainerType.class, r3);
    }

    public static ContainerType[] values() {
        return (ContainerType[]) $VALUES.clone();
    }

    public void assertConstraints(String r3, byte[] r4, int r5, int r6, int r7) {
        RuntimeException r8 = checkConstraints(r3, r4, r5, r6, r7);
        if (r8 != null) goto L5;
        return;
    L5:
        throw r8;
    }

    public RuntimeException checkConstraints(String r5, byte[] r6, int r7, int r8, int r9) {
        if (r5 == null) goto L9;
        if (r6 == null) goto L9;
        if (Utils.isStringLengthValidNullSafe(r5) == true) goto L8;
        IllegalArgumentException r3 = new IllegalArgumentException(ErrorMessage.WMA_LENGTH_OF_STRING_IS_TOO_LARGE.getMsg(new Object[]{Integer.valueOf(r5.length())}));
    L10:
        if (r3 == null) goto L12;
    L14:
        String r10 = "0";
        if (r3 != null) goto L26;
        if (r8 < 0) goto L22;
        if (r8 > 127) goto L22;
        if (isStreamNumberEnabled() == true) goto L26;
        if (r8 == 0) goto L26;
    L22:
        if (isStreamNumberEnabled() == false) goto L24;
        String r4 = "0 to 127";
    L25:
        r3 = new IllegalArgumentException(ErrorMessage.WMA_INVALID_STREAM_REFERNCE.getMsg(new Object[]{Integer.valueOf(r8), r4, getContainerGUID().getDescription()}));
        goto L26
    L24:
        r4 = "0";
    L26:
        if (r3 == null) goto L28;
    L32:
        if (r3 != null) goto L42;
        if (r9 != 0) goto L35;
    L36:
        if (r9 < 0) goto L39;
        if (r9 < 127) goto L42;
    L39:
        if (isStreamNumberEnabled() == false) goto L41;
        r10 = "0 to 126";
    L41:
        r3 = new IllegalArgumentException(ErrorMessage.WMA_INVALID_LANGUAGE_USE.getMsg(new Object[]{Integer.valueOf(r9), getContainerGUID().getDescription(), r10}));
        goto L42
    L35:
        if (isLanguageEnabled() == false) goto L39;
    L42:
        if (r3 == null) goto L44;
    L48:
        return r3;
    L44:
        if (this != CONTENT_DESCRIPTION) goto L48;
        if (r7 == 0) goto L48;
        return new IllegalArgumentException(ErrorMessage.WMA_ONLY_STRING_IN_CD.getMsg());
    L28:
        if (r7 != 6) goto L32;
        if (isGuidEnabled() == true) goto L32;
        r3 = new IllegalArgumentException(ErrorMessage.WMA_INVALID_GUID_USE.getMsg(new Object[]{getContainerGUID().getDescription()}));
        goto L32
    L12:
        if (isWithinValueRange(r6.length) == true) goto L14;
        r3 = new IllegalArgumentException(ErrorMessage.WMA_LENGTH_OF_DATA_IS_TOO_LARGE.getMsg(new Object[]{Integer.valueOf(r6.length), getMaximumDataLength(), getContainerGUID().getDescription()}));
        goto L14
    L8:
        r3 = null;
    L9:
        r3 = new IllegalArgumentException("Arguments must not be null.");
        goto L10
    }

    public GUID getContainerGUID() {
        return this.containerGUID;
    }

    public BigInteger getMaximumDataLength() {
        return this.maximumDataLength;
    }

    public boolean isGuidEnabled() {
        return this.guidEnabled;
    }

    public boolean isLanguageEnabled() {
        return this.languageEnabled;
    }

    public boolean isMultiValued() {
        return this.multiValued;
    }

    public boolean isStreamNumberEnabled() {
        return this.streamEnabled;
    }

    public boolean isWithinValueRange(long r5) {
        long r3 = this.perfMaxDataLen;
        if (r3 == (-1)) goto L7;
        if (r3 >= r5) goto L7;
        return false;
    L7:
        if (r5 < 0) goto L12;
        return true;
    L12:
        return false;
    }
}
