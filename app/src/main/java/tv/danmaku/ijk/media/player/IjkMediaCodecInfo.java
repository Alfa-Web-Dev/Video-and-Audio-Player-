package tv.danmaku.ijk.media.player;

import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.text.TextUtils;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import androidx.room.RoomMasterTable;
import com.facebook.internal.AnalyticsEvents;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes8.dex */
public class IjkMediaCodecInfo {
    public static final int RANK_ACCEPTABLE = 700;
    public static final int RANK_LAST_CHANCE = 600;
    public static final int RANK_MAX = 1000;
    public static final int RANK_NON_STANDARD = 100;
    public static final int RANK_NO_SENSE = 0;
    public static final int RANK_SECURE = 300;
    public static final int RANK_SOFTWARE = 200;
    public static final int RANK_TESTED = 800;
    private static final String TAG = "IjkMediaCodecInfo";
    private static Map<String, Integer> sKnownCodecList;
    public MediaCodecInfo mCodecInfo;
    public String mMimeType;
    public int mRank;

    public IjkMediaCodecInfo() {
        this.mRank = 0;
    }

    private static synchronized Map<String, Integer> getKnownCodecList() {
        monitor-enter(IjkMediaCodecInfo.class);
        Map<String, Integer> r4 = sKnownCodecList;     // Catch: Throwable -> L11
        if (r4 == null) goto L8;
        monitor-exit(IjkMediaCodecInfo.class);
        return r4;
    L8:
        TreeMap r5 = new TreeMap(String.CASE_INSENSITIVE_ORDER);     // Catch: Throwable -> L11
        sKnownCodecList = r5;     // Catch: Throwable -> L11
        r5.put("OMX.Nvidia.h264.decode", 800);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.Nvidia.h264.decode.secure", 300);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.Intel.hw_vd.h264", Integer.valueOf(IMediaPlayer.MEDIA_INFO_NOT_SEEKABLE));     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.Intel.VideoDecoder.AVC", 800);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.qcom.video.decoder.avc", 800);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.ittiam.video.decoder.avc", 0);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.SEC.avc.dec", 800);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.SEC.AVC.Decoder", 799);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.SEC.avcdec", 798);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.SEC.avc.sw.dec", 200);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.Exynos.avc.dec", 800);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.Exynos.AVC.Decoder", 799);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.k3.video.decoder.avc", 800);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.IMG.MSVDX.Decoder.AVC", 800);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.TI.DUCATI1.VIDEO.DECODER", 800);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.rk.video_decoder.avc", 800);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.amlogic.avc.decoder.awesome", 800);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.MARVELL.VIDEO.HW.CODA7542DECODER", 800);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.MARVELL.VIDEO.H264DECODER", 200);     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.Action.Video.Decoder");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.allwinner.video.decoder.avc");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.BRCM.vc4.decoder.avc");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.brcm.video.h264.hw.decoder");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.brcm.video.h264.decoder");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.cosmo.video.decoder.avc");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.duos.h264.decoder");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.hantro.81x0.video.decoder");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.hantro.G1.video.decoder");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.hisi.video.decoder");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.LG.decoder.video.avc");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.MS.AVC.Decoder");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.RENESAS.VIDEO.DECODER.H264");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.RTK.video.decoder");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.sprd.h264.decoder");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.ST.VFM.H264Dec");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.vpu.video_decoder.avc");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.WMT.decoder.avc");     // Catch: Throwable -> L11
        sKnownCodecList.remove("OMX.bluestacks.hw.decoder");     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.google.h264.decoder", 200);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.google.h264.lc.decoder", 200);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.k3.ffmpeg.decoder", 200);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.ffmpeg.video.decoder", 200);     // Catch: Throwable -> L11
        sKnownCodecList.put("OMX.sprd.soft.h264.decoder", 200);     // Catch: Throwable -> L11
        Map<String, Integer> r3 = sKnownCodecList;     // Catch: Throwable -> L11
        monitor-exit(IjkMediaCodecInfo.class);
        return r3;
    L11:
        th = move-exception;
        throw th;
    }

    public static String getLevelName(int r3) {
        if (r3 != 1) goto L5;
        return "1";
    L5:
        if (r3 == 2) goto L39;
        switch(r3) {
            case 4: goto L37;
            case 8: goto L35;
            case 16: goto L33;
            case 32: goto L31;
            case 64: goto L29;
            case 128: goto L27;
            case 256: goto L25;
            case 512: goto L23;
            case 1024: goto L21;
            case 2048: goto L19;
            case 4096: goto L17;
            case 8192: goto L15;
            case 16384: goto L13;
            case 32768: goto L11;
            case 65536: goto L9;
            default: goto L7;
        };
    L7:
        return "0";
    L9:
        return "52";
    L11:
        return "51";
    L13:
        return CampaignEx.CLICKMODE_ON;
    L15:
        return RoomMasterTable.DEFAULT_ID;
    L17:
        return "41";
    L19:
        return "4";
    L21:
        return "32";
    L23:
        return "31";
    L25:
        return ExifInterface.GPS_MEASUREMENT_3D;
    L27:
        return "22";
    L29:
        return "21";
    L31:
        return "2";
    L33:
        return "13";
    L35:
        return "12";
    L37:
        return "11";
    L39:
        return "1b";
    }

    public static String getProfileLevelName(int r3, int r4) {
        return String.format(Locale.US, " %s Profile Level %s (%d,%d)", new Object[]{getProfileName(r3), getLevelName(r4), Integer.valueOf(r3), Integer.valueOf(r4)});
    }

    public static String getProfileName(int r3) {
        if (r3 != 1) goto L5;
        return "Baseline";
    L5:
        if (r3 != 2) goto L7;
        return "Main";
    L7:
        if (r3 != 4) goto L9;
        return "Extends";
    L9:
        if (r3 != 8) goto L11;
        return "High";
    L11:
        if (r3 != 16) goto L13;
        return "High10";
    L13:
        if (r3 != 32) goto L15;
        return "High422";
    L15:
        if (r3 == 64) goto L18;
        return AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    L18:
        return "High444";
    }

    @TargetApi(16)
    public static IjkMediaCodecInfo setupCandidate(MediaCodecInfo r3, String r4) {
        if (r3 == null) goto L40;
        String r5 = r3.getName();
        if (TextUtils.isEmpty(r5) == false) goto L7;
        return null;
    L7:
        String r6 = r5.toLowerCase(Locale.US);
        if (r6.startsWith("omx.") == true) goto L11;
        int r7 = 100;
    L38:
        IjkMediaCodecInfo r8 = new IjkMediaCodecInfo();
        r8.mCodecInfo = r3;
        r8.mRank = r7;
        r8.mMimeType = r4;
        return r8;
    L11:
        if (r6.startsWith("omx.pv") == false) goto L14;
    L12:
        r7 = 200;
        goto L38
    L14:
        if (r6.startsWith("omx.google.") == true) goto L12;
        if (r6.startsWith("omx.ffmpeg.") == true) goto L12;
        if (r6.startsWith("omx.k3.ffmpeg.") == true) goto L12;
        if (r6.startsWith("omx.avcodec.") == true) goto L12;
        if (r6.startsWith("omx.ittiam.") == false) goto L29;
        r7 = 0;
        goto L38
    L29:
        if (r6.startsWith("omx.mtk.") == false) goto L31;
        r7 = 800;
        goto L38
    L31:
        Integer r9 = getKnownCodecList().get(r6);
        if (r9 == null) goto L34;
        r7 = r9.intValue();
        goto L38
    L34:
        r7 = 600;
        if (r3.getCapabilitiesForType(r4) == null) goto L38;
        r7 = 700;
        goto L38
    L40:
        return null;
    }

    @TargetApi(16)
    public void dumpProfileLevels(String r8) {
        MediaCodecInfo.CodecCapabilities r9 = this.mCodecInfo.getCapabilitiesForType(r8);     // Catch: Throwable -> L18
        int r3 = 0;
        if (r9 == null) goto L15;
        MediaCodecInfo.CodecProfileLevel[] r10 = r9.profileLevels;     // Catch: Throwable -> L18
        if (r10 == null) goto L15;
        int r4 = r10.length;     // Catch: Throwable -> L18
        int r5 = 0;
        int r6 = 0;
    L8:
        if (r3 >= r4) goto L14;
        MediaCodecInfo.CodecProfileLevel r7 = r10[r3];     // Catch: Throwable -> L18
        if (r7 == null) goto L13;
        r5 = Math.max(r5, r7.profile);     // Catch: Throwable -> L18
        r6 = Math.max(r6, r7.level);     // Catch: Throwable -> L18
    L13:
        r3 = r3 + 1;     // Catch: Throwable -> L18
        goto L8
    L14:
        r3 = r5;
    L16:
        Log.i(TAG, String.format(Locale.US, "%s", new Object[]{getProfileLevelName(r3, r6)}));     // Catch: Throwable -> L18
        return;
    L15:
        r6 = 0;
    L18:
        Log.i(TAG, "profile-level: exception");
    }
}
