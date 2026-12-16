package tv.danmaku.ijk.media.player.misc;

import android.text.TextUtils;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes8.dex */
public class IjkTrackInfo implements ITrackInfo {
    private IjkMediaMeta.IjkStreamMeta mStreamMeta;
    private int mTrackType;

    public IjkTrackInfo(IjkMediaMeta.IjkStreamMeta r3) {
        this.mTrackType = 0;
        this.mStreamMeta = r3;
    }

    @Override // tv.danmaku.ijk.media.player.misc.ITrackInfo
    public IMediaFormat getFormat() {
        return new IjkMediaFormat(this.mStreamMeta);
    }

    @Override // tv.danmaku.ijk.media.player.misc.ITrackInfo
    public String getInfoInline() {
        StringBuilder r3 = new StringBuilder(128);
        int r4 = this.mTrackType;
        if (r4 != 1) goto L5;
        r3.append(SmartPlaylistEntity.FIXED_TYPE_VIDEO);
        r3.append(", ");
        r3.append(this.mStreamMeta.getCodecShortNameInline());
        r3.append(", ");
        r3.append(this.mStreamMeta.getBitrateInline());
        r3.append(", ");
        r3.append(this.mStreamMeta.getResolutionInline());
    L16:
        return r3.toString();
    L5:
        if (r4 != 2) goto L7;
        r3.append("AUDIO");
        r3.append(", ");
        r3.append(this.mStreamMeta.getCodecShortNameInline());
        r3.append(", ");
        r3.append(this.mStreamMeta.getBitrateInline());
        r3.append(", ");
        r3.append(this.mStreamMeta.getSampleRateInline());
        goto L16
    L7:
        if (r4 != 3) goto L9;
        r3.append("TIMEDTEXT");
        r3.append(", ");
        r3.append(this.mStreamMeta.mLanguage);
        goto L16
    L9:
        if (r4 == 4) goto L11;
        r3.append("UNKNOWN");
        goto L16
    L11:
        r3.append("SUBTITLE");
        goto L16
    }

    @Override // tv.danmaku.ijk.media.player.misc.ITrackInfo
    public String getLanguage() {
        IjkMediaMeta.IjkStreamMeta r3 = this.mStreamMeta;
        if (r3 != null) goto L5;
        return "und";
    L5:
        if (TextUtils.isEmpty(r3.mLanguage) == false) goto L8;
        return "und";
    L8:
        return this.mStreamMeta.mLanguage;
    }

    @Override // tv.danmaku.ijk.media.player.misc.ITrackInfo
    public int getTrackType() {
        return this.mTrackType;
    }

    public void setMediaMeta(IjkMediaMeta.IjkStreamMeta r3) {
        this.mStreamMeta = r3;
    }

    public void setTrackType(int r3) {
        this.mTrackType = r3;
    }

    public String toString() {
        return getClass().getSimpleName() + '{' + getInfoInline() + "}";
    }
}
