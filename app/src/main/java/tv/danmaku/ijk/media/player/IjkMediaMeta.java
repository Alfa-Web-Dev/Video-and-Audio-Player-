package tv.danmaku.ijk.media.player;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public class IjkMediaMeta {
    public static final long AV_CH_BACK_CENTER = 256;
    public static final long AV_CH_BACK_LEFT = 16;
    public static final long AV_CH_BACK_RIGHT = 32;
    public static final long AV_CH_FRONT_CENTER = 4;
    public static final long AV_CH_FRONT_LEFT = 1;
    public static final long AV_CH_FRONT_LEFT_OF_CENTER = 64;
    public static final long AV_CH_FRONT_RIGHT = 2;
    public static final long AV_CH_FRONT_RIGHT_OF_CENTER = 128;
    public static final long AV_CH_LAYOUT_2POINT1 = 11;
    public static final long AV_CH_LAYOUT_2_1 = 259;
    public static final long AV_CH_LAYOUT_2_2 = 1539;
    public static final long AV_CH_LAYOUT_3POINT1 = 15;
    public static final long AV_CH_LAYOUT_4POINT0 = 263;
    public static final long AV_CH_LAYOUT_4POINT1 = 271;
    public static final long AV_CH_LAYOUT_5POINT0 = 1543;
    public static final long AV_CH_LAYOUT_5POINT0_BACK = 55;
    public static final long AV_CH_LAYOUT_5POINT1 = 1551;
    public static final long AV_CH_LAYOUT_5POINT1_BACK = 63;
    public static final long AV_CH_LAYOUT_6POINT0 = 1799;
    public static final long AV_CH_LAYOUT_6POINT0_FRONT = 1731;
    public static final long AV_CH_LAYOUT_6POINT1 = 1807;
    public static final long AV_CH_LAYOUT_6POINT1_BACK = 319;
    public static final long AV_CH_LAYOUT_6POINT1_FRONT = 1739;
    public static final long AV_CH_LAYOUT_7POINT0 = 1591;
    public static final long AV_CH_LAYOUT_7POINT0_FRONT = 1735;
    public static final long AV_CH_LAYOUT_7POINT1 = 1599;
    public static final long AV_CH_LAYOUT_7POINT1_WIDE = 1743;
    public static final long AV_CH_LAYOUT_7POINT1_WIDE_BACK = 255;
    public static final long AV_CH_LAYOUT_HEXAGONAL = 311;
    public static final long AV_CH_LAYOUT_MONO = 4;
    public static final long AV_CH_LAYOUT_OCTAGONAL = 1847;
    public static final long AV_CH_LAYOUT_QUAD = 51;
    public static final long AV_CH_LAYOUT_STEREO = 3;
    public static final long AV_CH_LAYOUT_STEREO_DOWNMIX = 1610612736;
    public static final long AV_CH_LAYOUT_SURROUND = 7;
    public static final long AV_CH_LOW_FREQUENCY = 8;
    public static final long AV_CH_LOW_FREQUENCY_2 = 34359738368L;
    public static final long AV_CH_SIDE_LEFT = 512;
    public static final long AV_CH_SIDE_RIGHT = 1024;
    public static final long AV_CH_STEREO_LEFT = 536870912;
    public static final long AV_CH_STEREO_RIGHT = 1073741824;
    public static final long AV_CH_SURROUND_DIRECT_LEFT = 8589934592L;
    public static final long AV_CH_SURROUND_DIRECT_RIGHT = 17179869184L;
    public static final long AV_CH_TOP_BACK_CENTER = 65536;
    public static final long AV_CH_TOP_BACK_LEFT = 32768;
    public static final long AV_CH_TOP_BACK_RIGHT = 131072;
    public static final long AV_CH_TOP_CENTER = 2048;
    public static final long AV_CH_TOP_FRONT_CENTER = 8192;
    public static final long AV_CH_TOP_FRONT_LEFT = 4096;
    public static final long AV_CH_TOP_FRONT_RIGHT = 16384;
    public static final long AV_CH_WIDE_LEFT = 2147483648L;
    public static final long AV_CH_WIDE_RIGHT = 4294967296L;
    public static final int FF_PROFILE_H264_BASELINE = 66;
    public static final int FF_PROFILE_H264_CAVLC_444 = 44;
    public static final int FF_PROFILE_H264_CONSTRAINED = 512;
    public static final int FF_PROFILE_H264_CONSTRAINED_BASELINE = 578;
    public static final int FF_PROFILE_H264_EXTENDED = 88;
    public static final int FF_PROFILE_H264_HIGH = 100;
    public static final int FF_PROFILE_H264_HIGH_10 = 110;
    public static final int FF_PROFILE_H264_HIGH_10_INTRA = 2158;
    public static final int FF_PROFILE_H264_HIGH_422 = 122;
    public static final int FF_PROFILE_H264_HIGH_422_INTRA = 2170;
    public static final int FF_PROFILE_H264_HIGH_444 = 144;
    public static final int FF_PROFILE_H264_HIGH_444_INTRA = 2292;
    public static final int FF_PROFILE_H264_HIGH_444_PREDICTIVE = 244;
    public static final int FF_PROFILE_H264_INTRA = 2048;
    public static final int FF_PROFILE_H264_MAIN = 77;
    public static final String IJKM_KEY_AUDIO_STREAM = "audio";
    public static final String IJKM_KEY_BITRATE = "bitrate";
    public static final String IJKM_KEY_CHANNEL_LAYOUT = "channel_layout";
    public static final String IJKM_KEY_CODEC_LEVEL = "codec_level";
    public static final String IJKM_KEY_CODEC_LONG_NAME = "codec_long_name";
    public static final String IJKM_KEY_CODEC_NAME = "codec_name";
    public static final String IJKM_KEY_CODEC_PIXEL_FORMAT = "codec_pixel_format";
    public static final String IJKM_KEY_CODEC_PROFILE = "codec_profile";
    public static final String IJKM_KEY_CODEC_PROFILE_ID = "codec_profile_id";
    public static final String IJKM_KEY_DURATION_US = "duration_us";
    public static final String IJKM_KEY_FORMAT = "format";
    public static final String IJKM_KEY_FPS_DEN = "fps_den";
    public static final String IJKM_KEY_FPS_NUM = "fps_num";
    public static final String IJKM_KEY_HEIGHT = "height";
    public static final String IJKM_KEY_LANGUAGE = "language";
    public static final String IJKM_KEY_SAMPLE_RATE = "sample_rate";
    public static final String IJKM_KEY_SAR_DEN = "sar_den";
    public static final String IJKM_KEY_SAR_NUM = "sar_num";
    public static final String IJKM_KEY_START_US = "start_us";
    public static final String IJKM_KEY_STREAMS = "streams";
    public static final String IJKM_KEY_TBR_DEN = "tbr_den";
    public static final String IJKM_KEY_TBR_NUM = "tbr_num";
    public static final String IJKM_KEY_TIMEDTEXT_STREAM = "timedtext";
    public static final String IJKM_KEY_TYPE = "type";
    public static final String IJKM_KEY_VIDEO_STREAM = "video";
    public static final String IJKM_KEY_WIDTH = "width";
    public static final String IJKM_VAL_TYPE__AUDIO = "audio";
    public static final String IJKM_VAL_TYPE__TIMEDTEXT = "timedtext";
    public static final String IJKM_VAL_TYPE__UNKNOWN = "unknown";
    public static final String IJKM_VAL_TYPE__VIDEO = "video";
    public IjkStreamMeta mAudioStream;
    public long mBitrate;
    public long mDurationUS;
    public String mFormat;
    public Bundle mMediaMeta;
    public long mStartUS;
    public final ArrayList<IjkStreamMeta> mStreams;
    public IjkStreamMeta mVideoStream;

    public static class IjkStreamMeta {
        public long mBitrate;
        public long mChannelLayout;
        public String mCodecLongName;
        public String mCodecName;
        public String mCodecProfile;
        public int mFpsDen;
        public int mFpsNum;
        public int mHeight;
        public final int mIndex;
        public String mLanguage;
        public Bundle mMeta;
        public int mSampleRate;
        public int mSarDen;
        public int mSarNum;
        public int mTbrDen;
        public int mTbrNum;
        public String mType;
        public int mWidth;

        public IjkStreamMeta(int r3) {
            this.mIndex = r3;
        }

        public String getBitrateInline() {
            long r3 = this.mBitrate;
            if (r3 > 0) goto L7;
            return "N/A";
        L7:
            if (r3 >= 1000) goto L11;
            return String.format(Locale.US, "%d bit/s", new Object[]{Long.valueOf(r3)});
        L11:
            return String.format(Locale.US, "%d kb/s", new Object[]{Long.valueOf(r3 / 1000)});
        }

        public String getChannelLayoutInline() {
            long r3 = this.mChannelLayout;
            if (r3 > 0) goto L7;
            return "N/A";
        L7:
            if (r3 != 4) goto L11;
            return "mono";
        L11:
            if (r3 != 3) goto L15;
            return "stereo";
        L15:
            return String.format(Locale.US, "%x", new Object[]{Long.valueOf(r3)});
        }

        public String getCodecLongNameInline() {
            if (TextUtils.isEmpty(this.mCodecLongName) == true) goto L7;
            return this.mCodecLongName;
        L7:
            if (TextUtils.isEmpty(this.mCodecName) == false) goto L9;
            return "N/A";
        L9:
            return this.mCodecName;
        }

        public String getCodecShortNameInline() {
            if (TextUtils.isEmpty(this.mCodecName) == false) goto L5;
            return "N/A";
        L5:
            return this.mCodecName;
        }

        public String getFpsInline() {
            int r3 = this.mFpsNum;
            if (r3 <= 0) goto L9;
            int r4 = this.mFpsDen;
            if (r4 > 0) goto L8;
            return "N/A";
        L8:
            return String.valueOf(r3 / r4);
        L9:
            return "N/A";
        }

        public int getInt(String r3) {
            return getInt(r3, 0);
        }

        public long getLong(String r3) {
            return getLong(r3, 0);
        }

        public String getResolutionInline() {
            int r3 = this.mWidth;
            if (r3 > 0) goto L5;
            return "N/A";
        L5:
            if (this.mHeight > 0) goto L8;
            return "N/A";
        L8:
            if (this.mSarNum <= 0) goto L15;
            if (this.mSarDen <= 0) goto L15;
            return String.format(Locale.US, "%d x %d [SAR %d:%d]", new Object[]{Integer.valueOf(r3), Integer.valueOf(this.mHeight), Integer.valueOf(this.mSarNum), Integer.valueOf(this.mSarDen)});
        L15:
            return String.format(Locale.US, "%d x %d", new Object[]{Integer.valueOf(r3), Integer.valueOf(this.mHeight)});
        }

        public String getSampleRateInline() {
            int r3 = this.mSampleRate;
            if (r3 > 0) goto L7;
            return "N/A";
        L7:
            return String.format(Locale.US, "%d Hz", new Object[]{Integer.valueOf(r3)});
        }

        public String getString(String r3) {
            return this.mMeta.getString(r3);
        }

        public int getInt(String r3, int r4) {
            String r5 = getString(r3);
            if (TextUtils.isEmpty(r5) == false) goto L8;
            return r4;
        L8:
            return Integer.parseInt(r5);
        L7:
            return r4;
        }

        public long getLong(String r3, long r4) {
            String r5 = getString(r3);
            if (TextUtils.isEmpty(r5) == false) goto L8;
            return r4;
        L8:
            return Long.parseLong(r5);
        L7:
            return r4;
        }
    }

    public IjkMediaMeta() {
        this.mStreams = new ArrayList();
    }

    public static IjkMediaMeta parse(Bundle r11) {
        if (r11 != null) goto L5;
        return null;
    L5:
        IjkMediaMeta r3 = new IjkMediaMeta();
        r3.mMediaMeta = r11;
        r3.mFormat = r3.getString(IJKM_KEY_FORMAT);
        r3.mDurationUS = r3.getLong(IJKM_KEY_DURATION_US);
        r3.mStartUS = r3.getLong(IJKM_KEY_START_US);
        r3.mBitrate = r3.getLong(IJKM_KEY_BITRATE);
        int r4 = -1;
        int r5 = r3.getInt("video", -1);
        int r6 = r3.getInt("audio", -1);
        r3.getInt("timedtext", -1);
        ArrayList<Bundle> r7 = r3.getParcelableArrayList(IJKM_KEY_STREAMS);
        if (r7 == null) goto L28;
        Iterator<Bundle> r8 = r7.iterator();
    L10:
        if (r8.hasNext() == false) goto L28;
        Bundle r9 = r8.next();
        r4 = r4 + 1;
        if (r9 == null) goto L10;
        IjkStreamMeta r10 = new IjkStreamMeta(r4);
        r10.mMeta = r9;
        r10.mType = r10.getString("type");
        r10.mLanguage = r10.getString(IJKM_KEY_LANGUAGE);
        if (TextUtils.isEmpty(r10.mType) == true) goto L10;
        r10.mCodecName = r10.getString(IJKM_KEY_CODEC_NAME);
        r10.mCodecProfile = r10.getString(IJKM_KEY_CODEC_PROFILE);
        r10.mCodecLongName = r10.getString(IJKM_KEY_CODEC_LONG_NAME);
        r10.mBitrate = r10.getInt(IJKM_KEY_BITRATE);
        if (r10.mType.equalsIgnoreCase("video") == false) goto L23;
        r10.mWidth = r10.getInt("width");
        r10.mHeight = r10.getInt("height");
        r10.mFpsNum = r10.getInt(IJKM_KEY_FPS_NUM);
        r10.mFpsDen = r10.getInt(IJKM_KEY_FPS_DEN);
        r10.mTbrNum = r10.getInt(IJKM_KEY_TBR_NUM);
        r10.mTbrDen = r10.getInt(IJKM_KEY_TBR_DEN);
        r10.mSarNum = r10.getInt(IJKM_KEY_SAR_NUM);
        r10.mSarDen = r10.getInt(IJKM_KEY_SAR_DEN);
        if (r5 != r4) goto L27;
        r3.mVideoStream = r10;
    L27:
        r3.mStreams.add(r10);
        goto L10
    L23:
        if (r10.mType.equalsIgnoreCase("audio") == false) goto L27;
        r10.mSampleRate = r10.getInt(IJKM_KEY_SAMPLE_RATE);
        r10.mChannelLayout = r10.getLong(IJKM_KEY_CHANNEL_LAYOUT);
        if (r6 != r4) goto L27;
        r3.mAudioStream = r10;
    L28:
        return r3;
    }

    public String getDurationInline() {
        long r3 = (this.mDurationUS + 5000) / 1000000;
        long r4 = r3 / 60;
        long r6 = r4 / 60;
        return String.format(Locale.US, "%02d:%02d:%02d", new Object[]{Long.valueOf(r6), Long.valueOf(r4 % 60), Long.valueOf(r3 % 60)});
    }

    public int getInt(String r3) {
        return getInt(r3, 0);
    }

    public long getLong(String r3) {
        return getLong(r3, 0);
    }

    public ArrayList<Bundle> getParcelableArrayList(String r3) {
        return this.mMediaMeta.getParcelableArrayList(r3);
    }

    public String getString(String r3) {
        return this.mMediaMeta.getString(r3);
    }

    public int getInt(String r3, int r4) {
        String r5 = getString(r3);
        if (TextUtils.isEmpty(r5) == false) goto L8;
        return r4;
    L8:
        return Integer.parseInt(r5);
    L7:
        return r4;
    }

    public long getLong(String r3, long r4) {
        String r5 = getString(r3);
        if (TextUtils.isEmpty(r5) == false) goto L8;
        return r4;
    L8:
        return Long.parseLong(r5);
    L7:
        return r4;
    }
}
