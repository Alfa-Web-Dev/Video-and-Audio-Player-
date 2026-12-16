package com.facebook.ads.redexgen.X;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.common.C;
import androidx.media3.common.PlaybackException;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.muxer.MuxerUtil;
import androidx.media3.muxer.WebmConstants;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import es.dmoral.toasty.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.chromium.net.NetError;
import org.jaudiotagger.audio.mp3.MPEGFrameHeader;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class N1 {
    public static byte[] A00;
    public static String[] A01;
    public static final int A02 = 0;
    public static final String A03 = null;
    public static final String A04 = null;
    public static final String A05 = null;
    public static final String A06 = null;
    public static final byte[] A07 = null;
    public static final Pattern A08 = null;
    public static final Pattern A09 = null;
    public static final Pattern A0A = null;
    public static final Pattern A0B = null;
    public static final int[] A0C = null;
    public static final int[] A0D = null;

    public static String A0i(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_WINSOCK_UNEXPECTED_WRITTEN_BYTES);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0v() {
        A00 = new byte[]{-66, -58, -22, 7, 12, 19, 22, -39, -33, 12, 2, 16, 13, 7, 2, -66, -49, -46, 5, -21, -41, -16, 11, -41, 16, -38, -41, -29, 7, 37, -36, 39, -45, -59, -36, -41, -53, -57, -7, -53, -58, -36, 6, 16, 10, 9, -36, -59, -36, -41, -52, -59, 10, -2, 11, 6, 3, 2, 16, 17, -59, -53, -57, -58, -58, -36, -58, -36, 9, 61, 69, 61, 69, 61, 69, 61, 69, 10, 61, 14, 9, 61, 69, 61, 69, 10, 61, 14, 9, 61, 69, 61, 69, 10, 60, 53, 85, 62, 9, 61, 69, 61, 69, 10, 27, 9, 61, 69, 61, 69, 10, 27, 9, 61, 69, 61, 69, 10, 9, 60, 61, 15, 13, 62, 9, 61, 69, 12, 10, 10, 32, 9, 60, 59, 91, 62, 93, 9, 9, 61, 12, 93, 61, 14, 10, 9, 61, 69, 32, 61, 69, 10, 27, 32, 9, 61, 69, 61, 69, 10, 10, 10, 32, -52, -61, -65, -17, -29, -57, -67, 25, 41, 24, 45, 32, 24, 54, 105, 96, 65, 93, 82, 106, 86, 99, 61, 90, 83, 32, 35, 31, 41, 31, 34, 17, 44, 52, 55, 48, 47, -21, 63, 58, -21, 61, 48, 44, 47, -21, 62, 68, 62, 63, 48, 56, -21, 59, 61, 58, 59, 48, 61, 63, 68, -21, 31, 68, 76, 55, 66, 63, 58, -10, 58, 63, 73, 70, 66, 55, 79, -10, 73, 63, 80, 59, 16, -10, 67, 68, 2, 3, 19, -7, 12, -9, -7, -7, -8, 7, 19, -9, -11, 4, -11, -10, -3, 0, -3, 8, -3, -7, 7, -26, -25, -9, -19, -26, -21, -19, -24, -24, -25, -22, -20, -35, -36, -9, -36, -22, -27, -32, -31, -15, -25, -32, -27, -25, -30, -30, -31, -28, -26, -41, -42, -15, -26, -21, -30, -41, 46, 74, 73, 84, 59, 90, 79, 82, 53, 33, 47, 29, -25, -20, -24, -2, 15, -25, -25, 26, -17, -20, -8, 28, -23, -24, 24, -24, -2, -25, -25, 26, -17, -20, -8, 28, -23, -24, 12, -24, -2, -25, -25, 26, -17, -20, -8, 28, -23, -24, 3, -24, -2, -25, 19, -25, -25, 26, -17, -20, -8, 28, -23, -24, 7, -24, -2, -25, -25, 26, -17, -20, -8, 28, -23, -24, 12, -24, -2, -25, -25, 26, -17, -20, -8, -19, 28, -23, -24, 18, -24, -2, -24, -2, -29, 89, 102, 92, 106, 103, 97, 92, 38, 96, 89, 106, 92, 111, 89, 106, 93, 38, 108, 113, 104, 93, 38, 89, 109, 108, 103, 101, 103, 108, 97, 110, 93, 7, 20, 10, 24, 21, 15, 10, -44, 21, 25, -44, -7, 31, 25, 26, 11, 19, -10, 24, 21, 22, 11, 24, 26, 15, 11, 25, 84, 99, 99, 95, 92, 86, 84, 103, 92, 98, 97, 34, 87, 84, 102, 91, 30, 107, 96, 95, 65, 80, 80, 76, 73, 67, 65, 84, 73, 79, 78, 15, 86, 78, 68, 14, 77, 83, 13, 83, 83, 84, 82, 11, 88, 77, 76, 52, 67, 67, 63, 60, 54, 52, 71, 60, 66, 65, 2, 75, 0, 64, 67, 56, 58, 40, 37, 31, 31, 46, 46, 42, 39, 33, 31, 50, 39, 45, 44, -19, 54, -21, 48, 50, 49, 46, 44, 56, 54, -9, 60, 56, 55, 66, -9, 45, 61, 63, -9, 49, 42, 59, 45, 64, 42, 59, 46, -9, 57, 42, 55, 46, 53, -9, 58, 47, 49, 45, 77, 82, 92, 89, 85, 74, 98, -4, -1, 2, -5, 77, 86, 89, 84, 72, 91, 36, 84, 26, 92, 31, 20, 72, 72, 87, 83, -16, -7, -4, -9, -21, -2, -57, -9, -6, -18, -73, -2, -13, -9, -17, -73, -19, -3, -16, 64, 62, 77, 62, 72, 66, 66, 76, 70, 69, -3, -61, 5, -56, 37, 40, 28, -12, -10, -11, -14, -11, -13, -18, -21, -10, -25, -31, -17, -29, -11, -10, -25, -12, -12, -6, -12, -81, -27, -22, -12, -15, -19, -30, -6, -82, -12, -22, -5, -26, 109, 91, 101, 88, 103, 90, 102, 94, 25, 54, 25, 56, 66, 54, 58, 60, 49, 50, 9, -8, 1, -9, 2, 5, -63, -9, -4, 6, 3, -1, -12, 12, -64, 6, -4, 13, -8, 69, 55, 60, 50, 61, 69, 10};
    }

    static {
        A01 = new String[]{"ftnJo", "BynIpPAUAWNC9vNvoGThiUa", "hBNCZiQ8pPYwFmFGGwUpo3kbD1DIJkte", "CFFBIyqcTfOPsOJkY34yk7xBRpee2llJ", "WyKvmg", "0OoP7F8ypt8wKb3f2EMp4cxc0Uhq7YEe", "cQVi1nKw8fYdEukIjOECqxoouxAZ5vMw", "WbqCp6jhj9T332ydBe"};
        A0v();
        A02 = Build.VERSION.SDK_INT;
        A03 = Build.DEVICE;
        A05 = Build.MANUFACTURER;
        A06 = Build.MODEL;
        StringBuilder r3 = new StringBuilder().append(A03);
        String r4 = A0i(WebmConstants.MkvEbmlElement.BLOCK_MORE, 2, 71);
        A04 = r3.append(r4).append(A06).append(r4).append(A05).append(r4).append(A02).toString();
        A07 = new byte[0];
        A0A = Pattern.compile(A0i(68, 95, 101));
        A0B = Pattern.compile(A0i(320, 84, 67));
        A08 = Pattern.compile(A0i(16, 17, 46));
        A09 = Pattern.compile(A0i(33, 35, 33), 2);
        A0C = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        A0D = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, WebmConstants.MkvEbmlElement.TIMESTAMP, WebmConstants.MkvEbmlElement.BLOCK_ADD_ID, 233, MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3, WebmConstants.MkvEbmlElement.REFERENCE_BLOCK, 242, 245, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 196, 195, 202, 205, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 151, 158, 153, 140, 139, 130, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 168, 175, WebmConstants.MkvEbmlElement.BLOCK_MORE, WebmConstants.MkvEbmlElement.BLOCK, 180, WebmConstants.MkvEbmlElement.CUE_TIME, WebmConstants.MkvEbmlElement.PIXEL_HEIGHT, 189, 199, 192, 201, 206, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, 255, 248, WebmConstants.MkvEbmlElement.CUE_CLUSTER_POSITION, 246, Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 228, 237, 234, WebmConstants.MkvEbmlElement.CUE_TRACK_POSITIONS, WebmConstants.MkvEbmlElement.PIXEL_WIDTH, WebmConstants.MkvEbmlElement.FLAG_ENABLED, FacebookRequestErrorClassification.EC_INVALID_TOKEN, WebmConstants.MkvEbmlElement.PREV_SIZE, TsExtractor.TS_STREAM_TYPE_AC4, WebmConstants.MkvEbmlElement.BLOCK_ADDITIONAL, 162, 143, 136, 129, 134, 147, 148, 157, WebmConstants.MkvEbmlElement.FLAG_INTERLACED, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 116, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 122, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 170, WebmConstants.MkvEbmlElement.SIMPLE_BLOCK, 164, 249, 254, WebmConstants.MkvEbmlElement.CUE_TRACK, 240, 229, Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 235, WebmConstants.MkvEbmlElement.VOID, 193, 198, 207, 200, Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE, Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, 211, Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE, 105, 110, 103, 96, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, WebmConstants.MkvEbmlElement.TRACK_ENTRY, 169, 160, 167, 178, WebmConstants.MkvEbmlElement.SAMPLING_FREQUENCY, TsExtractor.TS_PACKET_SIZE, WebmConstants.MkvEbmlElement.CUE_POINT, BuildConfig.VERSION_CODE, 145, 152, WebmConstants.MkvEbmlElement.CHANNELS, 138, 141, 132, 131, Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 243};
    }

    public static float A00(float r3, float r4, float r5) {
        return Math.max(r4, Math.min(r3, r5));
    }

    public static int A01(int r4) {
        switch(r4) {
            case 1: goto L28;
            case 2: goto L26;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L18;
            case 7: goto L16;
            case 8: goto L10;
            case 9: goto L4;
            case 10: goto L4;
            case 11: goto L4;
            case 12: goto L6;
            default: goto L4;
        };
    L4:
        return 0;
    L16:
        return 1276;
    L18:
        return MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3;
    L20:
        return Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE;
    L22:
        return 204;
    L24:
        return 28;
    L26:
        return 12;
    L28:
        return 4;
    L6:
        if (A02 < 32) goto L30;
        return 743676;
    L30:
        return 0;
    L10:
        if (A02 < 23) goto L13;
        return 6396;
    L13:
        if (A02 < 21) goto L15;
        return 6396;
    L15:
        return 0;
    }

    public static int A02(int r3) {
        switch(r3) {
            case 2: goto L15;
            case 3: goto L3;
            case 4: goto L15;
            case 5: goto L3;
            case 6: goto L3;
            case 7: goto L15;
            case 8: goto L13;
            case 9: goto L3;
            case 10: goto L8;
            case 11: goto L3;
            case 12: goto L3;
            case 13: goto L3;
            case 14: goto L3;
            case 15: goto L13;
            case 16: goto L15;
            case 17: goto L8;
            case 18: goto L15;
            case 19: goto L8;
            case 20: goto L8;
            case 21: goto L8;
            case 22: goto L8;
            case 23: goto L3;
            case 24: goto L5;
            case 25: goto L5;
            case 26: goto L5;
            case 27: goto L5;
            case 28: goto L5;
            default: goto L3;
        };
    L3:
        return PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR;
    L5:
        return 6002;
    L13:
        return 6003;
    L15:
        return PlaybackException.ERROR_CODE_DRM_DISALLOWED_OPERATION;
    L8:
        if (A01[0].length() != 5) goto L10;
        String[] r4 = A01;
        r4[6] = "AduuIcDI3CffM3budxLbGOKrOabw9jZM";
        r4[2] = "yrMjrPGNcPCwwzmlUu1PQIlrttgbg4ML";
        return PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED;
    L10:
        throw new RuntimeException();
    }

    public static int A03(int r3) {
        switch(r3) {
            case 8: goto L15;
            case 16: goto L13;
            case 24: goto L11;
            case 32: goto L9;
            default: goto L4;
        };
    L9:
        return 805306368;
    L11:
        return C.BUFFER_FLAG_LAST_SAMPLE;
    L13:
        return 2;
    L15:
        return 3;
    L4:
        if (A01[1].length() != 23) goto L6;
        String[] r4 = A01;
        r4[6] = "Mh3VTlDikinCdh86IfpmIik7a4I52LRL";
        r4[2] = "8PSwQythrgPqMLvamE7YklspZb2tPoE0";
        return 0;
    L6:
        throw new RuntimeException();
    }

    public static int A04(int r3) {
        switch(r3) {
            case 1: goto L21;
            case 2: goto L19;
            case 3: goto L17;
            case 4: goto L15;
            case 5: goto L13;
            case 6: goto L11;
            case 7: goto L13;
            case 8: goto L13;
            case 9: goto L13;
            case 10: goto L13;
            case 11: goto L4;
            case 12: goto L21;
            case 13: goto L5;
            case 14: goto L21;
            default: goto L4;
        };
    L4:
        return 3;
    L5:
        String[] r4 = A01;
        String r5 = r4[5];
        String r6 = r4[3];
        if (r5.charAt(22) != r6.charAt(22)) goto L8;
        A01[1] = "Q1JFhLiK0gDjVnYZIaoXwHI";
        return 1;
    L8:
        throw new RuntimeException();
    L11:
        return 2;
    L13:
        return 5;
    L15:
        return 4;
    L17:
        return 8;
    L19:
        return 0;
    L21:
        return 3;
    }

    public static int A05(int r3, int r4) {
        return ((r3 + r4) - 1) / r4;
    }

    public static int A06(int r3, int r4) {
        switch(r3) {
            case 2: goto L11;
            case 3: goto L9;
            case 4: goto L8;
            case 268435456: goto L11;
            case 536870912: goto L6;
            case 805306368: goto L8;
            default: goto L4;
        };
    L9:
        return r4;
    L4:
        throw new IllegalArgumentException();
    L6:
        return r4 * 3;
    L8:
        return r4 * 4;
    L11:
        return r4 * 2;
    }

    public static int A07(int r3, int r4, int r5) {
        return Math.max(r4, Math.min(r3, r5));
    }

    public static int A08(long r3, long r4) {
        if (r3 >= r4) goto L7;
        return -1;
    L7:
        if (r3 != r4) goto L9;
        return 0;
    L9:
        return 1;
    }

    public static int A09(Context r3, String r4, boolean r5) {
        if (A02 >= 29) goto L5;
        return 1;
    L5:
        if (r3.getApplicationContext().getApplicationInfo().targetSdkVersion < 29) goto L10;
        return 5;
    L10:
        return 1;
    }

    public static int A0A(Uri r6) {
        String r3 = r6.getScheme();
        if (r3 == null) goto L8;
        String scheme = A0i(644, 4, 6);
        if (AbstractC1335Wu.A03(scheme, r3) == false) goto L8;
        return 3;
    L8:
        String lastPathSegment = r6.getLastPathSegment();
        if (lastPathSegment != null) goto L11;
        return 4;
    L11:
        int r4 = lastPathSegment.lastIndexOf(46);
        if (r4 < 0) goto L16;
        String scheme2 = lastPathSegment.substring(r4 + 1);
        int r5 = A0E(scheme2);
        if (r5 == 4) goto L16;
        return r5;
    L16:
        Pattern r7 = A09;
        String scheme3 = r6.getPath();
        Matcher r8 = r7.matcher((CharSequence) AbstractC1062Ln.A01(scheme3));
        if (r8.matches() == false) goto L33;
        String r9 = r8.group(2);
        if (r9 == null) goto L31;
        String[] r10 = A01;
        String lastPathSegment2 = r10[6];
        String r11 = r10[2];
        if (lastPathSegment2.charAt(24) == r11.charAt(24)) goto L30;
        String[] r12 = A01;
        r12[5] = "vt9nzqRqbYOZnTbDpNcNBsxU2qzn4ZXI";
        r12[3] = "kzzWq8blLLASsracN65mGfxWPTxDMvzO";
        String scheme4 = A0i(TypedValues.MotionType.TYPE_DRAW_PATH, 19, 14);
        if (r9.contains(scheme4) == false) goto L26;
        return 0;
    L26:
        String scheme5 = A0i(592, 16, 107);
        if (r9.contains(scheme5) == false) goto L34;
        return 2;
    L34:
        return 1;
    L30:
        throw new RuntimeException();
    L31:
        return 1;
    L33:
        return 4;
    }

    public static int A0B(Uri r6, String r7) {
        if (r7 == null) goto L4;
        int r3 = r7.hashCode();
        if (A01[1].length() != 23) goto L8;
        A01[1] = "iQgCl2ZJ955S3US5WhZgCR8";
        switch(r3) {
            case -979127466: goto L25;
            case -156749520: goto L22;
            case 64194685: goto L19;
            case 1154777587: goto L16;
            default: goto L11;
        };
    L11:
        byte r4 = -1;
    L12:
        switch(r4) {
            case 0: goto L30;
            case 1: goto L29;
            case 2: goto L28;
            case 3: goto L27;
            default: goto L13;
        };
    L13:
        return 4;
    L27:
        return 3;
    L28:
        return 1;
    L29:
        return 2;
    L30:
        return 0;
    L16:
        if (r7.equals(A0i(531, 18, 66)) == false) goto L11;
        r4 = 3;
        goto L12
    L19:
        if (r7.equals(A0i(463, 20, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE)) == false) goto L11;
        r4 = 0;
        goto L12
    L22:
        if (r7.equals(A0i(483, 27, 100)) == false) goto L11;
        r4 = 2;
        goto L12
    L25:
        if (r7.equals(A0i(TypedValues.PositionType.TYPE_POSITION_TYPE, 21, 87)) == false) goto L11;
        r4 = 1;
        goto L12
    L8:
        throw new RuntimeException();
    L4:
        return A0A(r6);
    }

    public static int A0C(MW r6, long r7, boolean r9, boolean r10) {
        int r5 = 0;
        int lowIndex = r6.A02();
        int r3 = lowIndex - 1;
    L3:
        if (r5 > r3) goto L8;
        int lowIndex2 = r5 + r3;
        int r4 = lowIndex2 >>> 1;
        if (r6.A03(r4) < r7) goto L6;
        r3 = r4 - 1;
        goto L3
    L6:
        r5 = r4 + 1;
        goto L3
    L8:
        if (r9 == false) goto L15;
        int highIndex = r3 + 1;
        int lowIndex3 = r6.A02();
        if (highIndex >= lowIndex3) goto L15;
        int lowIndex4 = r3 + 1;
        if (r6.A03(lowIndex4) != r7) goto L15;
        return r3 + 1;
    L15:
        if (r10 == true) goto L17;
        return r3;
    L17:
        if (r3 != (-1)) goto L26;
        return 0;
    L26:
        return r3;
    }

    public static int A0D(String r4) {
        int r3 = r4.length();
        if (r3 > 4) goto L9;
        boolean r5 = true;
    L5:
        AbstractC1062Ln.A07(r5);
        String[] r6 = A01;
        String r7 = r6[5];
        String r8 = r6[3];
        int r9 = r7.charAt(22);
        int length = r8.charAt(22);
        if (r9 != length) goto L8;
        String[] r10 = A01;
        r10[4] = "RF7FEp";
        r10[7] = "xMxJLhKfzCETVVVRn8";
        int i3 = 0;
        int length2 = 0;
    L11:
        if (length2 >= r3) goto L13;
        int result = r4.charAt(length2);
        i3 = (i3 << 8) | result;
        length2 = length2 + 1;
        goto L11
    L13:
        return i3;
    L8:
        throw new RuntimeException();
    L9:
        r5 = false;
        goto L5
    }

    public static int A0E(String r8) {
        String r3 = AbstractC1335Wu.A01(r8);
        switch(r3.hashCode()) {
            case 104579: goto L20;
            case 108321: goto L17;
            case 3242057: goto L14;
            case 3299913: goto L8;
            default: goto L4;
        };
    L4:
        byte r4 = -1;
    L5:
        switch(r4) {
            case 0: goto L24;
            case 1: goto L23;
            case 2: goto L22;
            case 3: goto L22;
            default: goto L6;
        };
    L6:
        return 4;
    L22:
        return 1;
    L23:
        return 2;
    L24:
        return 0;
    L8:
        String[] r5 = A01;
        String r6 = r5[6];
        String r7 = r5[2];
        if (r6.charAt(24) == r7.charAt(24)) goto L26;
        String[] r9 = A01;
        r9[4] = "hoNUFz";
        r9[7] = "qYE4hZbDowsiAmeDMQ";
        if (r3.equals(A0i(637, 4, 20)) == false) goto L4;
        r4 = 1;
        goto L5
    L26:
        throw new RuntimeException();
    L14:
        if (r3.equals(A0i(633, 4, 93)) == false) goto L4;
        r4 = 3;
        goto L5
    L17:
        if (r3.equals(A0i(641, 3, 60)) == false) goto L4;
        r4 = 0;
        goto L5
    L20:
        if (r3.equals(A0i(630, 3, 89)) == false) goto L4;
        r4 = 2;
        goto L5
    }

    public static int A0F(ByteBuffer r3, int r4) {
        int r5 = r3.getInt(r4);
        if (r3.order() != ByteOrder.BIG_ENDIAN) goto L6;
        return r5;
    L6:
        return Integer.reverseBytes(r5);
    }

    public static <T extends Comparable<? super T>> int A0G(List<? extends Comparable<? super T>> list, T value, boolean r5, boolean r6) {
        int r3 = Collections.binarySearch(list, value);
        if (r3 >= 0) goto L8;
        r3 = ~r3;
    L5:
        if (r6 == false) goto L19;
        int index = list.size();
        return Math.min(index - 1, r3);
    L19:
        return r3;
    L8:
        int listSize = list.size();
    L9:
        r3 = r3 + 1;
        if (r3 >= listSize) goto L14;
        int index2 = list.get(r3).compareTo(value);
        if (index2 == 0) goto L9;
    L14:
        if (r5 == false) goto L5;
        r3 = r3 - 1;
        goto L5
    }

    public static <T extends Comparable<? super T>> int A0H(List<? extends Comparable<? super T>> list, T value, boolean r4, boolean r5) {
        int r3 = Collections.binarySearch(list, value);
        if (r3 >= 0) goto L8;
        int index = r3 + 2;
        r3 = -index;
    L5:
        if (r5 == true) goto L7;
        return r3;
    L7:
        return Math.max(0, r3);
    L8:
        r3 = r3 - 1;
        if (r3 < 0) goto L13;
        int index2 = list.get(r3).compareTo(value);
        if (index2 == 0) goto L8;
    L13:
        if (r4 == false) goto L5;
        r3 = r3 + 1;
        goto L5
    }

    public static int A0I(byte[] r4, int r5, int r6, int r7) {
    L2:
        if (r5 >= r6) goto L4;
        int[] r3 = A0C;
        int i3 = r4[r5];
        int i4 = ((r7 >>> 24) ^ (i3 & 255)) & 255;
        r7 = (r7 << 8) ^ r3[i4];
        r5 = r5 + 1;
        goto L2
    L4:
        return r7;
    }

    public static int A0J(byte[] r3, int r4, int r5, int r6) {
    L2:
        if (r4 >= r5) goto L4;
        int[] r7 = A0D;
        int i3 = r3[r4];
        r6 = r7[(i3 & 255) ^ r6];
        r4 = r4 + 1;
        goto L2
    L4:
        return r6;
    }

    public static int A0K(long[] r4, long r5, boolean r7, boolean r8) {
        int r3 = Arrays.binarySearch(r4, r5);
        if (r3 >= 0) goto L8;
        r3 = ~r3;
    L5:
        if (r8 == false) goto L18;
        int index = r4.length;
        return Math.min(index - 1, r3);
    L18:
        return r3;
    L8:
        r3 = r3 + 1;
        int index2 = r4.length;
        if (r3 >= index2) goto L13;
        if (r4[r3] == r5) goto L8;
    L13:
        if (r7 == false) goto L5;
        r3 = r3 - 1;
        goto L5
    }

    public static int A0L(long[] r4, long r5, boolean r7, boolean r8) {
        int r3 = Arrays.binarySearch(r4, r5);
        if (r3 >= 0) goto L8;
        int index = r3 + 2;
        r3 = -index;
    L5:
        if (r8 == true) goto L7;
        return r3;
    L7:
        return Math.max(0, r3);
    L8:
        r3 = r3 - 1;
        if (r3 < 0) goto L13;
        if (r4[r3] == r5) goto L8;
    L13:
        if (r7 == false) goto L5;
        r3 = r3 + 1;
        goto L5
    }

    public static long A0M(int r3) {
        return ((long) r3) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
    }

    public static long A0N(int r3, int r4) {
        return (A0M(r3) << 32) | A0M(r4);
    }

    public static long A0O(long r3) {
        if (r3 != (-9223372036854775807L)) goto L5;
        return r3;
    L5:
        if (r3 != Long.MIN_VALUE) goto L9;
        return r3;
    L9:
        return r3 * 1000;
    }

    public static long A0P(long r3) {
        if (r3 != (-9223372036854775807L)) goto L5;
        return r3;
    L5:
        if (r3 != Long.MIN_VALUE) goto L9;
        return r3;
    L9:
        return r3 / 1000;
    }

    public static long A0Q(long r4, float r6) {
        if (r6 != 1.0f) goto L6;
        return r4;
    L6:
        return Math.round(r4 * ((double) r6));
    }

    public static long A0R(long r4, float r6) {
        if (r6 != 1.0f) goto L6;
        return r4;
    L6:
        return Math.round(r4 / ((double) r6));
    }

    public static long A0S(long r5, long r7, long r9) {
        long r3 = r5 + r7;
        if (((r5 ^ r3) & (r7 ^ r3)) >= 0) goto L5;
        return r9;
    L5:
        return r3;
    }

    public static long A0T(long r3, long r4, long r5) {
        return Math.max(r4, Math.min(r3, r5));
    }

    public static long A0U(long r7, long r9, long r11) {
        if (r11 < r9) goto L11;
        if ((r11 % r9) != 0) goto L11;
        long r8 = r7 / (r11 / r9);
        String[] r3 = A01;
        if (r3[6].charAt(24) == r3[2].charAt(24)) goto L15;
        String[] r4 = A01;
        r4[6] = "Wwcydx2ywO5Js0hVIgMPrydxQI2GT274";
        r4[2] = "9S7HLHaddpKKZPVX7I2pUDzoDLzUbMCJ";
        return r8;
    L15:
        throw new RuntimeException();
    L11:
        if (r11 >= r9) goto L21;
        long r5 = r9 % r11;
        String[] r6 = A01;
        if (r6[5].charAt(22) != r6[3].charAt(22)) goto L15;
        String[] r10 = A01;
        r10[4] = "IPy2Ly";
        r10[7] = "5vEgcpH0iVVJMjzbRN";
        if (r5 != 0) goto L21;
        return r7 * (r9 / r11);
    L21:
        return (long) (r7 * (r9 / r11));
    }

    public static long A0V(long r7, long r9, long r11) {
        long r5 = r7 - r9;
        if (((r7 ^ r9) & (r7 ^ r5)) >= 0) goto L5;
        return r11;
    L5:
        return r5;
    }

    public static Point A0W(Context r4) {
        Display r3 = null;
        if (A02 < 17) goto L7;
        DisplayManager displayManager = (DisplayManager) r4.getSystemService(A0i(581, 7, 109));
        if (displayManager == null) goto L7;
        r3 = displayManager.getDisplay(0);
    L7:
        if (r3 != null) goto L10;
        r3 = ((WindowManager) AbstractC1062Ln.A01((WindowManager) r4.getSystemService(A0i(714, 6, 82)))).getDefaultDisplay();
    L10:
        return A0X(r4, r3);
    }

    public static Point A0X(Context r5, Display r6) {
        if (r6.getDisplayId() != 0) goto L36;
        boolean r3 = A18(r5);
        if (A01[0].length() != 5) goto L7;
        String[] r4 = A01;
        r4[4] = "px5jAz";
        r4[7] = "O0CwjRdnjEnBdgYzvR";
        if (r3 == false) goto L36;
        if (A02 >= 28) goto L16;
        String r7 = A0m(A0i(661, 16, 5));
    L14:
        if (TextUtils.isEmpty(r7) == false) goto L45;
    L24:
        String[] displaySizeParts = A01;
        String displaySize = displaySizeParts[1];
        if (displaySize.length() != 23) goto L7;
        A01[1] = "bVxCxLMs2EjeECtIJYJlSgA";
        String r8 = A0i(309, 4, 95);
        String displaySize2 = A05;
        if (r8.equals(displaySize2) == false) goto L36;
        String r9 = A06;
        String displaySize3 = A0i(170, 6, 91);
        if (r9.startsWith(displaySize3) == false) goto L36;
        PackageManager r10 = r5.getPackageManager();
        String displaySize4 = A0i(549, 32, 77);
        if (r10.hasSystemFeature(displaySize4) == false) goto L36;
        return new Point(3840, 2160);
    L45:
        String r11 = r7.trim();     // Catch: NumberFormatException -> L44
        String displaySize5 = A0i(720, 1, 22);     // Catch: NumberFormatException -> L44
        String[] r12 = A1O(r11, displaySize5);     // Catch: NumberFormatException -> L44
        if (r12.length != 2) goto L23;
        String displaySize6 = r12[0];     // Catch: NumberFormatException -> L44
        int width = Integer.parseInt(displaySize6);     // Catch: NumberFormatException -> L44
        String displaySize7 = r12[1];     // Catch: NumberFormatException -> L44
        int r13 = Integer.parseInt(displaySize7);     // Catch: NumberFormatException -> L44
        if (width <= 0) goto L23;
        if (r13 <= 0) goto L23;
        return new Point(width, r13);
    L23:
        StringBuilder r14 = new StringBuilder();
        String displaySize8 = A0i(225, 22, 90);
        String r15 = r14.append(displaySize8).append(r7).toString();
        String displaySize9 = A0i(313, 4, 106);
        MV.A05(displaySize9, r15);
        goto L24
    L16:
        String displaySize10 = A0i(695, 19, 23);
        r7 = A0m(displaySize10);
    L7:
        throw new RuntimeException();
    L36:
        Point r16 = new Point();
        if (A02 < 23) goto L41;
        A0z(r6, r16);
    L39:
        return r16;
    L41:
        if (A02 < 17) goto L43;
        A0y(r6, r16);
        goto L39
    L43:
        A0x(r6, r16);
        goto L39
    }

    public static Handler A0Y() {
        return A0a(null);
    }

    public static Handler A0Z() {
        return A0b(null);
    }

    public static Handler A0a(Handler.Callback r3) {
        return A0c((Looper) AbstractC1062Ln.A02(Looper.myLooper()), r3);
    }

    public static Handler A0b(Handler.Callback r3) {
        return A0c(A0d(), r3);
    }

    public static Handler A0c(Looper r3, Handler.Callback r4) {
        return new Handler(r3, r4);
    }

    public static Looper A0d() {
        Looper myLooper = Looper.myLooper();
        if (myLooper == null) goto L6;
        return myLooper;
    L6:
        return Looper.getMainLooper();
    }

    public static CharSequence A0e(CharSequence r3, int r4) {
        if (r3.length() > r4) goto L6;
        return r3;
    L6:
        return r3.subSequence(0, r4);
    }

    @EnsuresNonNull
    public static <T> T A0f(T value) {
        return value;
    }

    public static String A0g(int r5) {
        switch(r5) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L5;
            default: goto L4;
        };
    L5:
        String[] r3 = A01;
        String r4 = r3[5];
        String r6 = r3[3];
        if (r4.charAt(22) != r6.charAt(22)) goto L8;
        String[] r7 = A01;
        r7[6] = "ep5pajUplpIVLurMLF4BXTyv20cDg2lO";
        r7[2] = "ol0CAjh987qCy1dpImZAa3qdLNtdPp25";
        return A0i(317, 3, 96);
    L8:
        throw new RuntimeException();
    L4:
        throw new IllegalStateException();
    L12:
        return A0i(249, 23, 56);
    L14:
        return A0i(272, 18, 28);
    L16:
        return A0i(290, 19, 22);
    L18:
        return A0i(WebmConstants.MkvEbmlElement.CUE_TRACK, 2, Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
    }

    public static String A0h(int r3) {
        return Integer.toString(r3, 36);
    }

    public static String A0j(Context r4, String r5) {
        String r3 = r4.getPackageName();     // Catch: PackageManager.NameNotFoundException -> L3
        String r6 = r4.getPackageManager().getPackageInfo(r3, 0).versionName;     // Catch: PackageManager.NameNotFoundException -> L3
    L6:
        StringBuilder r7 = new StringBuilder().append(r5);
        String versionName = A0i(168, 1, 28);
        StringBuilder r8 = r7.append(versionName).append(r6);
        String versionName2 = A0i(0, 16, 34);
        StringBuilder r9 = r8.append(versionName2);
        String versionName3 = Build.VERSION.RELEASE;
        StringBuilder r10 = r9.append(versionName3);
        String versionName4 = A0i(WebmConstants.MkvEbmlElement.SIMPLE_BLOCK, 2, 39);
        StringBuilder r11 = r10.append(versionName4);
        String versionName5 = A0i(WebmConstants.MkvEbmlElement.PIXEL_WIDTH, 18, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
        return r11.append(versionName5).toString();
    L3:
        r6 = A0i(169, 1, 2);
        String[] r12 = A01;
        String r13 = r12[4];
        String r14 = r12[7];
        if (r13.length() == r14.length()) goto L9;
        String[] r15 = A01;
        r15[5] = "NUhyDZ9UNiZ13p46IvOLOrx9GJvtk3o6";
        r15[3] = "konvKpsKfFam0PpuQIwWbLxjYiOygmuk";
        goto L6
    L9:
        throw new RuntimeException();
    }

    public static String A0k(String r3) {
        if (r3 != null) goto L8;
        return null;
    L8:
        return new Locale(r3).getISO3Language();
    L7:
        return AbstractC1335Wu.A01(r3);
    }

    public static String A0l(String r8) {
        int r6 = r8.length();
        int r7 = 0;
        int i3 = 0;
    L3:
        if (i3 >= r6) goto L8;
        int percentCharacterCount = r8.charAt(i3);
        if (percentCharacterCount != 37) goto L7;
        r7 = r7 + 1;
    L7:
        i3 = i3 + 1;
        goto L3
    L8:
        if (r7 != 0) goto L10;
        return r8;
    L10:
        int length = r7 * 2;
        int startOfNotEscaped = r6 - length;
        StringBuilder r4 = new StringBuilder(startOfNotEscaped);
        Matcher r3 = A08.matcher(r8);
        int expectedLength = 0;
    L11:
        if (r7 <= 0) goto L15;
        if (r3.find() == false) goto L15;
        int length2 = Integer.parseInt((String) AbstractC1062Ln.A01(r3.group(1)), 16);
        char r5 = (char) length2;
        int length3 = r3.start();
        r4.append(r8, expectedLength, length3).append(r5);
        expectedLength = r3.end();
        r7 = r7 - 1;
    L15:
        if (expectedLength >= r6) goto L17;
        r4.append(r8, expectedLength, r6);
    L17:
        int length4 = r4.length();
        if (length4 == startOfNotEscaped) goto L22;
        return null;
    L22:
        return r4.toString();
    }

    public static String A0m(String r6) {
        Class<?> r5 = Class.forName(A0i(436, 27, 42));     // Catch: Exception -> L4
        Method getMethod = r5.getMethod(A0i(627, 3, 93), new Class[]{String.class});     // Catch: Exception -> L4
        return (String) getMethod.invoke(r5, new Object[]{r6});
    L4:
        e = move-exception;
        MV.A08(A0i(313, 4, 106), A0i(194, 31, 79) + r6, e);
        return null;
    }

    public static String A0n(String r3, Object... r4) {
        return String.format(Locale.US, r3, r4);
    }

    public static String A0o(Locale r3) {
        if (A02 < 21) goto L7;
        return A0p(r3);
    L7:
        return r3.toString();
    }

    public static String A0p(Locale r3) {
        return r3.toLanguageTag();
    }

    public static String A0q(byte[] r3) {
        return new String(r3, AbstractC1334Wt.A05);
    }

    public static String A0r(byte[] r3, int r4, int r5) {
        return new String(r3, r4, r5, AbstractC1334Wt.A05);
    }

    public static String A0s(Object[] r7) {
        StringBuilder r4 = new StringBuilder();
        int r3 = 0;
    L4:
        if (r3 >= r7.length) goto L16;
        Object r5 = r7[r3];
        String[] r6 = A01;
        String r8 = r6[4];
        String r9 = r6[7];
        int i3 = r8.length();
        if (i3 == r9.length()) goto L14;
        A01[1] = "M86ztIepEmUlarNQjmuOeOo";
        r4.append(r5.getClass().getSimpleName());
        if (r3 >= (r7.length - 1)) goto L12;
        String[] r10 = A01;
        String r11 = r10[6];
        String r12 = r10[2];
        int i4 = r11.charAt(24);
        if (i4 == r12.charAt(24)) goto L14;
        A01[0] = "UxfwE";
        r4.append(A0i(WebmConstants.MkvEbmlElement.BLOCK_MORE, 2, 71));
    L12:
        r3 = r3 + 1;
    L14:
        throw new RuntimeException();
    L16:
        return r4.toString();
    }

    public static /* synthetic */ Thread A0t(String r3, Runnable r4) {
        return new Thread(r4, r3);
    }

    public static ExecutorService A0u(final String r3) {
        return Executors.newSingleThreadExecutor(new ThreadFactoryC1099Mz(r3));
    }

    public static void A0w(Parcel r3, boolean r4) {
        r3.writeInt(r4 ? 1 : 0);
    }

    public static void A0x(Display r3, Point r4) {
        r3.getSize(r4);
    }

    public static void A0y(Display r3, Point r4) {
        r3.getRealSize(r4);
    }

    public static void A0z(Display r3, Point r4) {
        Display.Mode r5 = r3.getMode();
        r4.x = r5.getPhysicalWidth();
        r4.y = r5.getPhysicalHeight();
    }

    public static void A10(Closeable r3) {
        if (r3 == null) goto L8;
        r3.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    public static void A11(Throwable r3) {
        A12(r3);
        throw null;
    }

    public static <T extends Throwable> void A12(Throwable r3) throws Throwable {
        throw r3;
    }

    public static void A13(long[] r7, long r8, long r10) {
        if (r10 < r8) goto L11;
        if ((r10 % r8) != 0) goto L11;
        long r11 = r10 / r8;
        int i3 = 0;
    L8:
        if (i3 >= r7.length) goto L26;
        long divisionFactor = r7[i3];
        r7[i3] = divisionFactor / r11;
        i3 = i3 + 1;
        goto L8
    L26:
        return;
    L11:
        if (A01[1].length() != 23) goto L13;
        A01[0] = "wws9L";
        if (r10 < r8) goto L17;
    L22:
        double r4 = r8 / r10;
        int r6 = 0;
    L24:
        if (r6 >= r7.length) goto L31;
        double multiplicationFactor = (long) (r7[r6] * r4);
        r7[r6] = multiplicationFactor;
        r6 = r6 + 1;
        goto L24
    L31:
        return;
    L17:
        if ((r8 % r10) != 0) goto L22;
        long r9 = r8 / r10;
        int i4 = 0;
    L20:
        if (i4 >= r7.length) goto L30;
        long multiplicationFactor2 = r7[i4];
        r7[i4] = multiplicationFactor2 * r9;
        i4 = i4 + 1;
        goto L20
    L30:
        return;
    L13:
        throw new RuntimeException();
    }

    public static boolean A14(int r3) {
        if (r3 != 536870912) goto L5;
    L8:
        return true;
    L5:
        if (r3 == 805306368) goto L8;
        if (r3 == 4) goto L8;
        return false;
    }

    public static boolean A15(int r4) {
        if (r4 != 3) goto L5;
    L16:
        return true;
    L5:
        if (r4 == 2) goto L16;
        if (r4 == 268435456) goto L16;
        String[] r3 = A01;
        String r5 = r3[4];
        String r6 = r3[7];
        if (r5.length() == r6.length()) goto L20;
        A01[0] = "Wp8bK";
        if (r4 == 536870912) goto L16;
        if (r4 == 805306368) goto L16;
        if (r4 == 4) goto L16;
        return false;
    L20:
        throw new RuntimeException();
    }

    public static boolean A16(int r3) {
        if (r3 != 10) goto L5;
    L6:
        return true;
    L5:
        if (r3 == 13) goto L6;
        return false;
    }

    public static boolean A17(Context r3) {
        if (A02 >= 23) goto L5;
    L8:
        return false;
    L5:
        if (r3.getPackageManager().hasSystemFeature(A0i(404, 32, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE)) == false) goto L8;
        return true;
    }

    public static boolean A18(Context r3) {
        UiModeManager uiModeManager = (UiModeManager) r3.getApplicationContext().getSystemService(A0i(689, 6, 81));
        if (uiModeManager != null) goto L5;
    L8:
        return false;
    L5:
        if (uiModeManager.getCurrentModeType() != 4) goto L8;
        return true;
    }

    public static boolean A19(SQLiteDatabase r5, String r6) {
        String r3 = A0i(648, 13, 6);
        String r4 = A0i(677, 12, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
        if (DatabaseUtils.queryNumEntries(r5, r3, r4, new String[]{r6}) <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A1A(Uri r3) {
        String r4 = r3.getScheme();
        if (TextUtils.isEmpty(r4) == true) goto L6;
        String scheme = A0i(588, 4, 26);
        if (scheme.equals(r4) == true) goto L6;
        return false;
    L6:
        return true;
    }

    public static boolean A1B(Handler r3, Runnable r4) {
        Looper looper = r3.getLooper();
        if (looper.getThread().isAlive() == true) goto L6;
        return false;
    L6:
        Looper r5 = r3.getLooper();
        Looper looper2 = Looper.myLooper();
        if (r5 != looper2) goto L11;
        r4.run();
        return true;
    L11:
        return r3.post(r4);
    }

    public static boolean A1C(Parcel r3) {
        if (r3.readInt() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A1D(C1084Mk r4, C1084Mk r5, Inflater r6) {
        if (r4.A07() > 0) goto L6;
        return false;
    L6:
        if (r5.A08() >= r4.A07()) goto L8;
        r5.A0c(r4.A07() * 2);
    L8:
        if (r6 != null) goto L10;
        r6 = new Inflater();
    L10:
        r6.setInput(r4.A0l(), r4.A09(), r4.A07());
        int r3 = 0;
    L31:
        r3 = r3 + r6.inflate(r5.A0l(), r3, r5.A08() - r3);     // Catch: Throwable -> L26 DataFormatException -> L29
        if (r6.finished() == true) goto L13;
        if (r6.needsDictionary() == true) goto L24;
        if (r6.needsInput() == true) goto L24;
        if (r3 != r5.A08()) goto L31;
        r5.A0c(r5.A08() * 2);     // Catch: Throwable -> L26 DataFormatException -> L29
    L24:
        r6.reset();
        return false;
    L13:
        r5.A0e(r3);     // Catch: Throwable -> L26 DataFormatException -> L29
        r6.reset();
        return true;
    L29:
        r6.reset();
        return false;
    L26:
        th = move-exception;
        r6.reset();
        throw th;
    }

    public static boolean A1E(Object r3, Object r4) {
        if (r3 != null) goto L9;
        if (r4 != null) goto L6;
        return true;
    L6:
        return false;
    L9:
        return r3.equals(r4);
    }

    public static byte[] A1F(InputStream r4) throws IOException {
        byte[] r3 = new byte[4096];
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();
    L3:
        int r6 = r4.read(r3);
        if (r6 == (-1)) goto L6;
        r5.write(r3, 0, r6);
        goto L3
    L6:
        byte[] buffer = r5.toByteArray();
        return buffer;
    }

    public static byte[] A1G(String r3) {
        return r3.getBytes(AbstractC1334Wt.A05);
    }

    @EnsuresNonNull
    public static <T> T[] A1H(T[] value) {
        return value;
    }

    public static <T> T[] A1I(T[] r3, int r4) {
        if (r4 > r3.length) goto L7;
        boolean r5 = true;
    L5:
        AbstractC1062Ln.A07(r5);
        return (T[]) Arrays.copyOf(r3, r4);
    L7:
        r5 = false;
        goto L5
    }

    public static <T> T[] A1J(T[] r3, int r4, int r5) {
        boolean r6 = true;
        if (r4 < 0) goto L12;
        boolean r7 = true;
    L5:
        AbstractC1062Ln.A07(r7);
        if (r5 > r3.length) goto L11;
    L7:
        AbstractC1062Ln.A07(r6);
        T[] r8 = (T[]) Arrays.copyOfRange(r3, r4, r5);
        String[] r9 = A01;
        String r10 = r9[5];
        String r11 = r9[3];
        if (r10.charAt(22) != r11.charAt(22)) goto L10;
        String[] r12 = A01;
        r12[5] = "wiytlp6LfgQL3IKGabRQEcxL4wsnKGzQ";
        r12[3] = "HmwAuiujpnpnFZToUkO1QMxNuOmiVyxI";
        return r8;
    L10:
        throw new RuntimeException();
    L11:
        r6 = false;
        goto L7
    L12:
        r7 = false;
        goto L5
    }

    public static <T> T[] A1K(T[] r4, T[] r5) {
        T[] r3 = (T[]) Arrays.copyOf(r4, r4.length + r5.length);
        System.arraycopy(r5, 0, r3, r4.length, r5.length);
        return r3;
    }

    public static String[] A1L() {
        String[] r3 = A1M();
        int i3 = 0;
    L4:
        if (i3 >= r3.length) goto L6;
        r3[i3] = A0k(r3[i3]);
        i3 = i3 + 1;
        goto L4
    L6:
        return r3;
    }

    public static String[] A1M() {
        Configuration r3 = Resources.getSystem().getConfiguration();
        if (A02 < 24) goto L7;
        return A1N(r3);
    L7:
        return new String[]{A0o(r3.locale)};
    }

    public static String[] A1N(Configuration r3) {
        return A1O(r3.getLocales().toLanguageTags(), A0i(WebmConstants.MkvEbmlElement.BLOCK_ADDITIONAL, 1, 23));
    }

    public static String[] A1O(String r3, String r4) {
        return r3.split(r4, -1);
    }

    public static String[] A1P(String r3, String r4) {
        return r3.split(r4, 2);
    }
}
