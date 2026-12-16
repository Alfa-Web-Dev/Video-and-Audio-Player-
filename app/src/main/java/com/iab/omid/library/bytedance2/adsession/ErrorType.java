package com.iab.omid.library.bytedance2.adsession;

import com.rocks.smartplaylist.data.SmartPlaylistEntity;

/* JADX INFO: loaded from: classes5.dex */
public final enum ErrorType extends Enum<ErrorType> {
    private static final /* synthetic */ ErrorType[] $VALUES = null;
    public static final ErrorType GENERIC = null;
    public static final ErrorType VIDEO = null;
    private final String errorType;

    static {
        ErrorType r3 = new ErrorType("GENERIC", 0, "generic");
        GENERIC = r3;
        ErrorType r4 = new ErrorType(SmartPlaylistEntity.FIXED_TYPE_VIDEO, 1, "video");
        VIDEO = r4;
        $VALUES = new ErrorType[]{r3, r4};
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
