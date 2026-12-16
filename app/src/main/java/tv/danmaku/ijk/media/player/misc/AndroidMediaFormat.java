package tv.danmaku.ijk.media.player.misc;

import android.annotation.TargetApi;
import android.media.MediaFormat;

/* JADX INFO: loaded from: classes8.dex */
public class AndroidMediaFormat implements IMediaFormat {
    private final MediaFormat mMediaFormat;

    public AndroidMediaFormat(MediaFormat r3) {
        this.mMediaFormat = r3;
    }

    @Override // tv.danmaku.ijk.media.player.misc.IMediaFormat
    @TargetApi(16)
    public int getInteger(String r3) {
        MediaFormat r4 = this.mMediaFormat;
        if (r4 != null) goto L7;
        return 0;
    L7:
        return r4.getInteger(r3);
    }

    @Override // tv.danmaku.ijk.media.player.misc.IMediaFormat
    @TargetApi(16)
    public String getString(String r3) {
        MediaFormat r4 = this.mMediaFormat;
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.getString(r3);
    }

    @TargetApi(16)
    public String toString() {
        StringBuilder r3 = new StringBuilder(128);
        r3.append(getClass().getName());
        r3.append('{');
        MediaFormat r4 = this.mMediaFormat;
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
