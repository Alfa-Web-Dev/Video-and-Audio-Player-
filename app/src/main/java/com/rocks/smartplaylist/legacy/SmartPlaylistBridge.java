package com.rocks.smartplaylist.legacy;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\u0005\u0010\t¨\u0006\f"}, d2 = {"Lcom/rocks/smartplaylist/legacy/SmartPlaylistBridge;", "", "<init>", "()V", "Lcom/rocks/smartplaylist/legacy/LegacyVideoPlaylistSource;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/rocks/smartplaylist/legacy/LegacyVideoPlaylistSource;", "a", "()Lcom/rocks/smartplaylist/legacy/LegacyVideoPlaylistSource;", "(Lcom/rocks/smartplaylist/legacy/LegacyVideoPlaylistSource;)V", "getLegacyVideoSource$annotations", "legacyVideoSource", "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartPlaylistBridge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SmartPlaylistBridge f73349a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static LegacyVideoPlaylistSource f73350b;

    static {
        f73349a = new SmartPlaylistBridge();
    }

    private SmartPlaylistBridge() {
    }

    public static final LegacyVideoPlaylistSource a() {
        return f73350b;
    }

    public static final void b(LegacyVideoPlaylistSource r3) {
        f73350b = r3;
    }
}
