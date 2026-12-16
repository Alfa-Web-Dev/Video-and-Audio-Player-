package tv.danmaku.ijk.media.player.misc;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes8.dex */
public class AndroidTrackInfo implements ITrackInfo {
    private final MediaPlayer.TrackInfo mTrackInfo;

    private AndroidTrackInfo(MediaPlayer.TrackInfo r3) {
        this.mTrackInfo = r3;
    }

    public static AndroidTrackInfo[] fromMediaPlayer(MediaPlayer r3) {
        return fromTrackInfo(r3.getTrackInfo());
    }

    private static AndroidTrackInfo[] fromTrackInfo(MediaPlayer.TrackInfo[] r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        AndroidTrackInfo[] r3 = new AndroidTrackInfo[r4.length];
        int r5 = 0;
    L7:
        if (r5 >= r4.length) goto L9;
        r3[r5] = new AndroidTrackInfo(r4[r5]);
        r5 = r5 + 1;
        goto L7
    L9:
        return r3;
    }

    @Override // tv.danmaku.ijk.media.player.misc.ITrackInfo
    @TargetApi(19)
    public IMediaFormat getFormat() {
        MediaPlayer.TrackInfo r3 = this.mTrackInfo;
        if (r3 != null) goto L5;
        return null;
    L5:
        MediaFormat r4 = r3.getFormat();
        if (r4 != null) goto L9;
        return null;
    L9:
        return new AndroidMediaFormat(r4);
    }

    @Override // tv.danmaku.ijk.media.player.misc.ITrackInfo
    @TargetApi(16)
    public String getInfoInline() {
        MediaPlayer.TrackInfo r3 = this.mTrackInfo;
        if (r3 != null) goto L5;
        return "null";
    L5:
        return r3.toString();
    }

    @Override // tv.danmaku.ijk.media.player.misc.ITrackInfo
    @TargetApi(16)
    public String getLanguage() {
        MediaPlayer.TrackInfo r3 = this.mTrackInfo;
        if (r3 != null) goto L7;
        return "und";
    L7:
        return r3.getLanguage();
    }

    @Override // tv.danmaku.ijk.media.player.misc.ITrackInfo
    @TargetApi(16)
    public int getTrackType() {
        MediaPlayer.TrackInfo r3 = this.mTrackInfo;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.getTrackType();
    }

    @TargetApi(16)
    public String toString() {
        StringBuilder r3 = new StringBuilder(128);
        r3.append(getClass().getSimpleName());
        r3.append('{');
        MediaPlayer.TrackInfo r4 = this.mTrackInfo;
        if (r4 == null) goto L5;
        r3.append(r4.toString());
    L6:
        r3.append('}');
        return r3.toString();
    L5:
        r3.append("null");
        goto L6
    }
}
