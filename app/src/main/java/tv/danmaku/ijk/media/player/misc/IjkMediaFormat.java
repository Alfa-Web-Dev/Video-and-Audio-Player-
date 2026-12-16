package tv.danmaku.ijk.media.player.misc;

import android.annotation.TargetApi;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes8.dex */
public class IjkMediaFormat implements IMediaFormat {
    public static final String CODEC_NAME_H264 = "h264";
    public static final String KEY_IJK_BIT_RATE_UI = "ijk-bit-rate-ui";
    public static final String KEY_IJK_CHANNEL_UI = "ijk-channel-ui";
    public static final String KEY_IJK_CODEC_LONG_NAME_UI = "ijk-codec-long-name-ui";
    public static final String KEY_IJK_CODEC_NAME_UI = "ijk-codec-name-ui";
    public static final String KEY_IJK_CODEC_PIXEL_FORMAT_UI = "ijk-pixel-format-ui";
    public static final String KEY_IJK_CODEC_PROFILE_LEVEL_UI = "ijk-profile-level-ui";
    public static final String KEY_IJK_FRAME_RATE_UI = "ijk-frame-rate-ui";
    public static final String KEY_IJK_RESOLUTION_UI = "ijk-resolution-ui";
    public static final String KEY_IJK_SAMPLE_RATE_UI = "ijk-sample-rate-ui";
    private static final Map<String, Formatter> sFormatterMap = null;
    public final IjkMediaMeta.IjkStreamMeta mMediaFormat;

    private static abstract class Formatter {
        private Formatter() {
        }

        protected abstract String doFormat(IjkMediaFormat r3);

        public String format(IjkMediaFormat r3) {
            String r4 = doFormat(r3);
            if (TextUtils.isEmpty(r4) == true) goto L5;
            return r4;
        L5:
            return getDefaultString();
        }

        protected String getDefaultString() {
            return "N/A";
        }

        /* synthetic */ Formatter(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        sFormatterMap = new HashMap();
    }

    public IjkMediaFormat(IjkMediaMeta.IjkStreamMeta r4) {
        Map<String, Formatter> r3 = sFormatterMap;
        r3.put(KEY_IJK_CODEC_LONG_NAME_UI, new AnonymousClass1(this));
        r3.put(KEY_IJK_CODEC_NAME_UI, new AnonymousClass2(this));
        r3.put(KEY_IJK_BIT_RATE_UI, new AnonymousClass3(this));
        r3.put(KEY_IJK_CODEC_PROFILE_LEVEL_UI, new AnonymousClass4(this));
        r3.put(KEY_IJK_CODEC_PIXEL_FORMAT_UI, new AnonymousClass5(this));
        r3.put(KEY_IJK_RESOLUTION_UI, new AnonymousClass6(this));
        r3.put(KEY_IJK_FRAME_RATE_UI, new AnonymousClass7(this));
        r3.put(KEY_IJK_SAMPLE_RATE_UI, new AnonymousClass8(this));
        r3.put(KEY_IJK_CHANNEL_UI, new AnonymousClass9(this));
        this.mMediaFormat = r4;
    }

    @Override // tv.danmaku.ijk.media.player.misc.IMediaFormat
    @TargetApi(16)
    public int getInteger(String r3) {
        IjkMediaMeta.IjkStreamMeta r4 = this.mMediaFormat;
        if (r4 != null) goto L7;
        return 0;
    L7:
        return r4.getInt(r3);
    }

    @Override // tv.danmaku.ijk.media.player.misc.IMediaFormat
    public String getString(String r3) {
        if (this.mMediaFormat != null) goto L6;
        return null;
    L6:
        Map<String, Formatter> r4 = sFormatterMap;
        if (r4.containsKey(r3) == false) goto L11;
        return r4.get(r3).format(this);
    L11:
        return this.mMediaFormat.getString(r3);
    }
}
