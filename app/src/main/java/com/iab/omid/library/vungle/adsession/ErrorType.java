package com.iab.omid.library.vungle.adsession;

import com.rocks.smartplaylist.data.SmartPlaylistEntity;

/* JADX INFO: loaded from: classes5.dex */
public final enum ErrorType extends Enum<ErrorType> {
    private static final /* synthetic */ ErrorType[] $VALUES = null;
    public static final ErrorType GENERIC = null;
    public static final ErrorType MEDIA = null;

    @Deprecated
    public static final ErrorType VIDEO = null;
    private final String errorType;

    private static /* synthetic */ ErrorType[] $values() {
        return new ErrorType[]{GENERIC, VIDEO, MEDIA};
    }

    static {
        GENERIC = new ErrorType("GENERIC", 0, "generic");
        VIDEO = new ErrorType(SmartPlaylistEntity.FIXED_TYPE_VIDEO, 1, "video");
        MEDIA = new ErrorType("MEDIA", 2, "media");
        $VALUES = $values();
    }

    private ErrorType(String r3, int r4, String r5) {
        super(r3, r4);
        this.errorType = r5;
    }

    public static ErrorType valueOf(String r3) {
        return (ErrorType) Enum.valueOf(ErrorType.class, r3);
    }

    public static ErrorType[] values() {
        return (ErrorType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.errorType;
    }
}
