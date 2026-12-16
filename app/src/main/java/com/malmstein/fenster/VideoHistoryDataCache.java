package com.malmstein.fenster;

import com.malmstein.fenster.model.VideoFileInfo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR,\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/malmstein/fenster/VideoHistoryDataCache;", "", "<init>", "()V", "Lcom/malmstein/fenster/model/VideoFileInfo;", "videoFileInfo", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/malmstein/fenster/model/VideoFileInfo;)V", "", "Ljava/util/List;", "a", "()Ljava/util/List;", "c", "(Ljava/util/List;)V", "list", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VideoHistoryDataCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final VideoHistoryDataCache f50346a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List f50347b;

    static {
        f50346a = new VideoHistoryDataCache();
    }

    private VideoHistoryDataCache() {
    }

    public final List a() {
        return f50347b;
    }

    public final void b(VideoFileInfo r9) {
        List r3 = f50347b;     // Catch: Throwable -> L25
        if (r3 == null) goto L32;
        Intrinsics.e(r3);     // Catch: Throwable -> L25
        int r4 = r3.size();     // Catch: Throwable -> L25
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L16;
        if (r9 == null) goto L15;
        List r6 = f50347b;     // Catch: Throwable -> L25
        Intrinsics.e(r6);     // Catch: Throwable -> L25
        VideoFileInfo r7 = (VideoFileInfo) r6.get(r5);     // Catch: Throwable -> L25
        if (r7 == null) goto L11;
        String r8 = r7.file_path;     // Catch: Throwable -> L25
    L13:
        if (Intrinsics.c(r8, r9.file_path) == false) goto L15;
        List r10 = f50347b;     // Catch: Throwable -> L25
        Intrinsics.e(r10);     // Catch: Throwable -> L25
        r10.remove(r5);     // Catch: Throwable -> L25
        goto L16
    L11:
        r8 = null;
    L15:
        r5 = r5 + 1;     // Catch: Throwable -> L25
    L16:
        if (r9 == null) goto L33;
        Long r11 = r9.lastPlayedDuration;     // Catch: Throwable -> L25
        if (r11 != null) goto L21;
        r9.lastPlayedDuration = 0L;     // Catch: Throwable -> L25
    L23:
        r9.playingTime = System.currentTimeMillis();     // Catch: Throwable -> L25
        List r12 = f50347b;     // Catch: Throwable -> L25
        Intrinsics.e(r12);     // Catch: Throwable -> L25
        r12.add(0, r9);     // Catch: Throwable -> L25
        return;
    L21:
        if (r11.longValue() >= 0) goto L23;
        r9.lastPlayedDuration = 0L;     // Catch: Throwable -> L25
        goto L23
    L33:
        return;
    L32:
        return;
    }

    public final void c(List r3) {
        f50347b = r3;
    }
}
