package com.mbridge.msdk.foundation.download.core;

import com.mbridge.msdk.foundation.download.DownloadPriority;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadFutureTask extends FutureTask<Downloader> implements Comparable<DownloadFutureTask> {
    private final Downloader downloader;

    DownloadFutureTask(Downloader r3) {
        super(r3, null);
        this.downloader = r3;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(DownloadFutureTask r3) {
        return compareTo2(r3);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(DownloadFutureTask r4) {
        Downloader r3 = this.downloader;
        DownloadPriority r5 = r3.downloadPriority;
        Downloader r6 = r4.downloader;
        DownloadPriority r7 = r6.downloadPriority;
        if (r5 != r7) goto L7;
        return r3.sequence - r6.sequence;
    L7:
        return r7.ordinal() - r5.ordinal();
    }
}
