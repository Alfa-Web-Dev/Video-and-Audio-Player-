package com.mbridge.msdk.foundation.download;

/* JADX INFO: loaded from: classes5.dex */
public final enum DownloadPriority extends Enum<DownloadPriority> {
    private static final /* synthetic */ DownloadPriority[] $VALUES = null;
    public static final DownloadPriority HIGH = null;
    public static final DownloadPriority IMMEDIATE = null;
    public static final DownloadPriority LOW = null;
    public static final DownloadPriority MEDIUM = null;

    private static /* synthetic */ DownloadPriority[] $values() {
        return new DownloadPriority[]{LOW, MEDIUM, HIGH, IMMEDIATE};
    }

    static {
        LOW = new DownloadPriority("LOW", 0);
        MEDIUM = new DownloadPriority("MEDIUM", 1);
        HIGH = new DownloadPriority("HIGH", 2);
        IMMEDIATE = new DownloadPriority("IMMEDIATE", 3);
        $VALUES = $values();
    }

    private DownloadPriority(String r3, int r4) {
        super(r3, r4);
    }

    public static DownloadPriority valueOf(String r3) {
        return (DownloadPriority) Enum.valueOf(DownloadPriority.class, r3);
    }

    public static DownloadPriority[] values() {
        return (DownloadPriority[]) $VALUES.clone();
    }
}
