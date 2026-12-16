package com.mbridge.msdk.config.component.common.express.operator;

import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.muxer.WebmConstants;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.tools.q0;
import com.vungle.ads.internal.protos.Sdk;
import es.dmoral.toasty.BuildConfig;
import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import org.jaudiotagger.audio.mp3.MPEGFrameHeader;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f51891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[][] f51892b;

    public g(com.mbridge.msdk.config.component.common.express.operator.parts.c r3) {
        this.f51891a = new int[]{99, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 242, 107, 111, 197, 48, 1, 103, 43, 254, 215, WebmConstants.MkvEbmlElement.PREV_SIZE, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 202, 130, 201, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 250, 89, 71, 240, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE, 162, 175, 156, 164, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 192, WebmConstants.MkvEbmlElement.CUE_TRACK_POSITIONS, 253, 147, 38, 54, 63, WebmConstants.MkvEbmlElement.CUE_TRACK, 204, 52, WebmConstants.MkvEbmlElement.BLOCK_ADDITIONAL, 229, WebmConstants.MkvEbmlElement.CUE_CLUSTER_POSITION, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 49, 21, 4, 199, 35, 195, 24, BuildConfig.VERSION_CODE, 5, WebmConstants.MkvEbmlElement.FLAG_INTERLACED, 7, 18, 128, Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 235, 39, 178, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 9, 131, 44, 26, 27, 110, 90, 160, 82, 59, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, WebmConstants.MkvEbmlElement.CUE_TIME, 41, Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 47, 132, 83, Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 0, 237, 32, MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3, 177, 91, 106, 203, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 57, 74, 76, 88, 207, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 239, 170, WebmConstants.MkvEbmlElement.REFERENCE_BLOCK, 67, 77, 51, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 69, 249, 2, 127, 80, 60, WebmConstants.MkvEbmlElement.CHANNELS, 168, 81, WebmConstants.MkvEbmlElement.SIMPLE_BLOCK, 64, 143, 146, 157, 56, 245, TsExtractor.TS_PACKET_SIZE, 182, Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, 33, 16, 255, 243, Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, 205, 12, 19, WebmConstants.MkvEbmlElement.VOID, 95, 151, 68, 23, 196, 167, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, 61, 100, 93, 25, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 96, 129, 79, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 34, 42, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 136, 70, WebmConstants.MkvEbmlElement.BLOCK_ADD_ID, 184, 20, Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, 94, 11, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 224, 50, 58, 10, 73, 6, 36, 92, 194, 211, TsExtractor.TS_STREAM_TYPE_AC4, 98, 145, 149, 228, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, WebmConstants.MkvEbmlElement.TIMESTAMP, 200, 55, 109, 141, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 78, 169, 108, 86, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 234, 101, 122, WebmConstants.MkvEbmlElement.TRACK_ENTRY, 8, WebmConstants.MkvEbmlElement.PIXEL_HEIGHT, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, 37, 46, 28, WebmConstants.MkvEbmlElement.BLOCK_MORE, 180, 198, 232, Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE, 116, 31, 75, 189, 139, 138, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, 62, WebmConstants.MkvEbmlElement.SAMPLING_FREQUENCY, 102, 72, 3, 246, 14, 97, 53, 87, WebmConstants.MkvEbmlElement.FLAG_ENABLED, 134, 193, 29, 158, 225, 248, 152, 17, 105, Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, 142, 148, 155, 30, 135, 233, 206, 85, 40, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 140, WebmConstants.MkvEbmlElement.BLOCK, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 13, 191, 230, 66, 104, 65, 153, 45, 15, WebmConstants.MkvEbmlElement.PIXEL_WIDTH, 84, WebmConstants.MkvEbmlElement.CUE_POINT, 22};
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(String r3, Object r4, List<Object> r5) {
        if (r4 == null) goto L5;
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("886")) == false) goto L11;
        return a(r4, r5);
    L11:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("887")) == false) goto L15;
        return f(r4, r5);
    L15:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("888")) == false) goto L19;
        return e(r4, r5);
    L19:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("889")) == false) goto L23;
        return h(r4, r5);
    L23:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("890")) == false) goto L27;
        return b(r4, r5);
    L27:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("891")) == false) goto L31;
        return c(r4, r5);
    L31:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("892")) == false) goto L35;
        return i(r4, r5);
    L35:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("893")) == false) goto L39;
        return g(r4, r5);
    L39:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("894")) == false) goto L43;
        return d(r4, r5);
    L43:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    L5:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a c(Object r7, List<Object> r8) {
        if (r7 == null) goto L23;
        if ((r7 instanceof String) == false) goto L23;
        if (r8 == null) goto L23;
        if (r8.size() != 1) goto L23;
        byte[] r9 = Base64.decode(r7.toString(), 10);
        if (r9.length >= 16) goto L15;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    L15:
        if (r9.length <= 16) goto L17;
        r9 = Arrays.copyOf(r9, 16);
    L17:
        int r3 = 0;
        int r10 = Integer.parseInt(r8.get(0).toString()) % 8;
    L18:
        if (r3 >= 16) goto L21;
        int r4 = r9[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r5 = r4 << r10;
        r9[r3] = (byte) ((r4 >>> (8 - r10)) | r5);
        r3 = r3 + 1;
        goto L18
    L21:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Base64.encodeToString(r9, 10));
    L23:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a d(Object r6, List<Object> r7) {
        if (r6 == null) goto L23;
        if ((r6 instanceof String) == false) goto L23;
        if (r7 == null) goto L23;
        if (r7.size() != 1) goto L23;
        byte[] r8 = Base64.decode(r6.toString(), 10);
        if (r8.length >= 16) goto L15;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    L15:
        if (r8.length <= 16) goto L17;
        r8 = Arrays.copyOf(r8, 16);
    L17:
        int r3 = 0;
        int r9 = ((Integer.parseInt(r7.get(0).toString()) % 128) * 2) + 1;
    L18:
        if (r3 >= 16) goto L21;
        r8[r3] = (byte) (r8[r3] * r9);
        r3 = r3 + 1;
        goto L18
    L21:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Base64.encodeToString(r8, 10));
    L23:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a e(Object r6, List<Object> r7) {
        if (r6 == null) goto L25;
        if ((r6 instanceof String) == false) goto L25;
        if (r7 == null) goto L25;
        if (r7.size() != 1) goto L25;
        byte[] r8 = Base64.decode(r6.toString(), 10);
        if (r8.length >= 16) goto L15;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    L15:
        if (r8.length <= 16) goto L17;
        r8 = Arrays.copyOf(r8, 16);
    L17:
        int r3 = 0;
        int r9 = Integer.parseInt(r7.get(0).toString()) % 16;
        if (r9 <= 0) goto L23;
        byte[] r4 = Arrays.copyOf(r8, 16);
    L20:
        if (r3 >= 16) goto L23;
        r8[r3] = r4[(r3 + r9) % 16];
        r3 = r3 + 1;
    L23:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Base64.encodeToString(r8, 10));
    L25:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a f(Object r5, List<Object> r6) {
        if (r5 == null) goto L23;
        if ((r5 instanceof String) == false) goto L23;
        if (r6 == null) goto L23;
        if (r6.size() != 1) goto L23;
        byte[] r7 = Base64.decode(r5.toString(), 10);
        if (r7.length >= 16) goto L15;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    L15:
        if (r7.length <= 16) goto L17;
        r7 = Arrays.copyOf(r7, 16);
    L17:
        int r3 = 0;
    L18:
        if (r3 >= 16) goto L21;
        r7[r3] = (byte) this.f51891a[r7[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
        r3 = r3 + 1;
        goto L18
    L21:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Base64.encodeToString(r7, 10));
    L23:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a g(Object r7, List<Object> r8) {
        if (r7 == null) goto L26;
        if ((r7 instanceof String) == false) goto L26;
        if (r8 == null) goto L26;
        int r3 = 1;
        if (r8.size() != 1) goto L26;
        byte[] r9 = Base64.decode(r7.toString(), 10);
        if (r9.length >= 16) goto L15;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    L15:
        if (r9.length <= 16) goto L17;
        r9 = Arrays.copyOf(r9, 16);
    L17:
        int r4 = 0;
        int r10 = Integer.parseInt(r8.get(0).toString()) % 16;
        if (r10 == 0) goto L21;
        r3 = r10;
    L21:
        if (r4 >= 16) goto L24;
        int r11 = (r4 + r3) % 16;
        byte r5 = r9[r4];
        r9[r4] = r9[r11];
        r9[r11] = r5;
        r4 = r4 + 2;
        goto L21
    L24:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Base64.encodeToString(r9, 10));
    L26:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a h(Object r7, List<Object> r8) {
        if (r7 == null) goto L23;
        if ((r7 instanceof String) == false) goto L23;
        if (r8 == null) goto L23;
        if (r8.size() != 1) goto L23;
        byte[] r9 = Base64.decode(r7.toString(), 10);
        if (r9.length >= 16) goto L15;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    L15:
        if (r9.length <= 16) goto L17;
        r9 = Arrays.copyOf(r9, 16);
    L17:
        int r3 = 0;
    L18:
        if (r3 >= 16) goto L21;
        r9[r3] = (byte) (r9[r3] ^ ((byte) Integer.parseInt(r8.get(0).toString())));
        r3 = r3 + 1;
        goto L18
    L21:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Base64.encodeToString(r9, 10));
    L23:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a i(Object r6, List<Object> r7) {
        if (r6 == null) goto L23;
        if ((r6 instanceof String) == false) goto L23;
        if (r7 == null) goto L23;
        if (r7.size() != 1) goto L23;
        byte[] r8 = Base64.decode(r6.toString(), 10);
        if (r8.length >= 16) goto L15;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    L15:
        if (r8.length <= 16) goto L17;
        r8 = Arrays.copyOf(r8, 16);
    L17:
        int r3 = 0;
    L18:
        if (r3 >= 16) goto L21;
        int r4 = r3 + 1;
        r8[r3] = (byte) (r8[r3] ^ r8[r4 % 16]);
        r3 = r4;
        goto L18
    L21:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Base64.encodeToString(r8, 10));
    L23:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    }

    public com.mbridge.msdk.config.component.common.express.operator.parts.a a(String r3, Object r4, List<Object> r5) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    L7:
        if (b(r3) == false) goto L11;
        return b(r3, r4, r5);
    L11:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    }

    private void a(String r7) {
        this.f51892b = (byte[][]) Array.newInstance(Byte.TYPE, new int[]{16, 16});
        MessageDigest r3 = MessageDigest.getInstance("SHA-256");     // Catch: Exception -> L7
        int r4 = 0;
    L4:
        if (r4 >= 16) goto L9;
        System.arraycopy(r3.digest((r7 + "_round_" + r4).getBytes(StandardCharsets.UTF_8)), 0, this.f51892b[r4], 0, 16);     // Catch: Exception -> L7
        r4 = r4 + 1;
        goto L4
    L9:
        return;
    L7:
        e = move-exception;
        q0.b("OperatorEnMethod", e.getMessage());
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a a(Object r6, List<Object> r7) {
        if (r6 == null) goto L23;
        if ((r6 instanceof String) == false) goto L23;
        if (r7 == null) goto L23;
        if (r7.size() != 1) goto L23;
        String r8 = r6.toString();
        byte[] r3 = Base64.decode(r8, 10);
        if (r3.length >= 16) goto L15;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    L15:
        if (r3.length <= 16) goto L17;
        r3 = Arrays.copyOf(r3, 16);
    L17:
        a(r8);
        int r4 = 0;
        byte[] r9 = this.f51892b[Integer.parseInt(r7.get(0).toString()) % 16];
    L18:
        if (r4 >= 16) goto L21;
        r3[r4] = (byte) (r3[r4] ^ r9[r4]);
        r4 = r4 + 1;
        goto L18
    L21:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Base64.encodeToString(r3, 10));
    L23:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(Object r7, List<Object> r8) {
        if (r7 == null) goto L23;
        if ((r7 instanceof String) == false) goto L23;
        if (r8 == null) goto L23;
        if (r8.size() != 1) goto L23;
        byte[] r9 = Base64.decode(r7.toString(), 10);
        if (r9.length >= 16) goto L15;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    L15:
        if (r9.length <= 16) goto L17;
        r9 = Arrays.copyOf(r9, 16);
    L17:
        int r3 = 0;
    L18:
        if (r3 >= 16) goto L21;
        r9[r3] = (byte) (r9[r3] + Integer.parseInt(r8.get(0).toString()));
        r3 = r3 + 1;
        goto L18
    L21:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Base64.encodeToString(r9, 10));
    L23:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
    }

    private boolean b(String r3) {
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("886")) == false) goto L5;
        return true;
    L5:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("887")) == false) goto L7;
        return true;
    L7:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("888")) == false) goto L9;
        return true;
    L9:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("889")) == false) goto L11;
        return true;
    L11:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("890")) == false) goto L13;
        return true;
    L13:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("891")) == false) goto L15;
        return true;
    L15:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("892")) == false) goto L17;
        return true;
    L17:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("893")) == false) goto L19;
        return true;
    L19:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("894")) == true) goto L32;
        return false;
    L32:
        return true;
    }
}
