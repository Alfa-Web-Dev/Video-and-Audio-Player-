package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource;

/* JADX INFO: loaded from: classes5.dex */
public final class ChunkedTrackBlacklistUtil {
    public static final long DEFAULT_TRACK_BLACKLIST_MS = 60000;
    private static final String TAG = "ChunkedTrackBlacklist";

    private ChunkedTrackBlacklistUtil() {
    }

    public static boolean maybeBlacklistTrack(TrackSelection r3, int r4, Exception r5) {
        return maybeBlacklistTrack(r3, r4, r5, 60000);
    }

    public static boolean shouldBlacklist(Exception r3) {
        if ((r3 instanceof HttpDataSource.InvalidResponseCodeException) == false) goto L12;
        int r4 = ((HttpDataSource.InvalidResponseCodeException) r3).responseCode;
        if (r4 != 404) goto L7;
        return true;
    L7:
        if (r4 == 410) goto L13;
        return false;
    L13:
        return true;
    L12:
        return false;
    }

    public static boolean maybeBlacklistTrack(TrackSelection r5, int r6, Exception r7, long r8) {
        if (shouldBlacklist(r7) == false) goto L10;
        boolean r3 = r5.blacklist(r6, r8);
        int r9 = ((HttpDataSource.InvalidResponseCodeException) r7).responseCode;
        if (r3 == false) goto L8;
        Log.w(TAG, "Blacklisted: duration=" + r8 + ", responseCode=" + r9 + ", format=" + r5.getFormat(r6));
        return r3;
    L8:
        Log.w(TAG, "Blacklisting failed (cannot blacklist last enabled track): responseCode=" + r9 + ", format=" + r5.getFormat(r6));
        return r3;
    L10:
        return false;
    }
}
