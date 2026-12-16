package com.example.common_player;

import android.util.Log;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import tv.danmaku.ijk.media.player.misc.IjkTrackInfo;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/example/common_player/IjkTrackSelector;", "", "<init>", "()V", "Ltv/danmaku/ijk/media/player/IjkMediaPlayer;", "player", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ltv/danmaku/ijk/media/player/IjkMediaPlayer;)I", "stream", "", "c", "(Ltv/danmaku/ijk/media/player/IjkMediaPlayer;I)Z", "a", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class IjkTrackSelector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final IjkTrackSelector f28072a = null;

    static {
        f28072a = new IjkTrackSelector();
    }

    private IjkTrackSelector() {
    }

    public static final boolean a(IjkMediaPlayer r3, int r4) {
        if (r3 == null) goto L15;
        if (r4 < 0) goto L15;
    L13:
        th = move-exception;
        Log.w("IjkTrackSelector", "deselectAudio failed", th);
        goto L15
    L8:
        if (r3.getSelectedTrack(2) == r4) goto L10;
        return false;
    L10:
        r3.deselectTrack(r4);     // Catch: Throwable -> L13
        return true;
    L15:
        return false;
    }

    public static final int b(IjkMediaPlayer r5) {
        IjkTrackInfo[] r3 = null;
        if (r5 == null) goto L6;
        r3 = r5.getTrackInfo();     // Catch: Throwable -> L17
    L6:
        if (r3 != null) goto L8;
        return -1;
    L8:
        int r4 = r3.length;
        int r6 = 0;
    L9:
        if (r6 >= r4) goto L24;
        IjkTrackInfo r7 = r3[r6];
        if (r7 == null) goto L15;
        if (r7.getTrackType() != 2) goto L15;
        return r6;
    L15:
        r6 = r6 + 1;
        goto L9
    L24:
        return -1;
    }

    public static final boolean c(IjkMediaPlayer r4, int r5) {
        if (r4 == null) goto L24;
        if (r5 < 0) goto L24;
        IjkTrackInfo[] r3 = r4.getTrackInfo();     // Catch: Throwable -> L19
        if (r3 != null) goto L9;
    L21:
        Log.w("IjkTrackSelector", "skip select: stream " + r5 + " is not an audio stream");     // Catch: Throwable -> L19
        return false;
    L9:
        if (r5 >= r3.length) goto L21;
        IjkTrackInfo r6 = r3[r5];     // Catch: Throwable -> L19
        if (r6 == null) goto L21;
        if (r6.getTrackType() != 2) goto L21;
        if (r4.getSelectedTrack(2) != r5) goto L17;
        return false;
    L17:
        r4.selectTrack(r5);     // Catch: Throwable -> L19
        return true;
    L19:
        th = move-exception;
        Log.w("IjkTrackSelector", "selectAudio failed", th);
    L24:
        return false;
    }
}
