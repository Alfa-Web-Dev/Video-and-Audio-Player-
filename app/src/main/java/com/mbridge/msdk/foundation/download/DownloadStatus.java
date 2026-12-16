package com.mbridge.msdk.foundation.download;

/* JADX INFO: loaded from: classes5.dex */
public final enum DownloadStatus extends Enum<DownloadStatus> {
    private static final /* synthetic */ DownloadStatus[] $VALUES = null;
    public static final DownloadStatus CANCELLED = null;
    public static final DownloadStatus COMPLETED = null;
    public static final DownloadStatus DELAY = null;
    public static final DownloadStatus FAILED = null;
    public static final DownloadStatus PAUSED = null;
    public static final DownloadStatus QUEUED = null;
    public static final DownloadStatus RETRY = null;
    public static final DownloadStatus RUNNING = null;
    public static final DownloadStatus UNKNOWN = null;

    private static /* synthetic */ DownloadStatus[] $values() {
        return new DownloadStatus[]{QUEUED, RUNNING, PAUSED, COMPLETED, CANCELLED, FAILED, DELAY, RETRY, UNKNOWN};
    }

    static {
        QUEUED = new DownloadStatus("QUEUED", 0);
        RUNNING = new DownloadStatus("RUNNING", 1);
        PAUSED = new DownloadStatus("PAUSED", 2);
        COMPLETED = new DownloadStatus("COMPLETED", 3);
        CANCELLED = new DownloadStatus("CANCELLED", 4);
        FAILED = new DownloadStatus("FAILED", 5);
        DELAY = new DownloadStatus("DELAY", 6);
        RETRY = new DownloadStatus("RETRY", 7);
        UNKNOWN = new DownloadStatus("UNKNOWN", 8);
        $VALUES = $values();
    }

    private DownloadStatus(String r3, int r4) {
        super(r3, r4);
    }

    public static DownloadStatus valueOf(String r3) {
        return (DownloadStatus) Enum.valueOf(DownloadStatus.class, r3);
    }

    public static DownloadStatus[] values() {
        return (DownloadStatus[]) $VALUES.clone();
    }
}
