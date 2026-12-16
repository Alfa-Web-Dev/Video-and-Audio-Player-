package com.inmobi.media;

import android.util.SparseArray;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.muxer.WebmConstants;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: renamed from: com.inmobi.media.a6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final enum EnumC2776a6 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Y5 f47855b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SparseArray f47856c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC2776a6 f47857d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC2776a6 f47858e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC2776a6 f47859f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC2776a6 f47860g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC2776a6 f47861h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC2776a6 f47862i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EnumC2776a6 f47863j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final EnumC2776a6 f47864k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final EnumC2776a6 f47865l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final EnumC2776a6 f47866m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final EnumC2776a6 f47867n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final EnumC2776a6 f47868o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final EnumC2776a6 f47869p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final EnumC2776a6 f47870q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ EnumC2776a6[] f47871r = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47872a;

    static {
        EnumC2776a6 r3 = new EnumC2776a6(0, 0, "NETWORK_UNAVAILABLE_ERROR");
        EnumC2776a6 r4 = new EnumC2776a6(1, 199, "UNKNOWN_ERROR");
        f47857d = r4;
        EnumC2776a6 r5 = new EnumC2776a6(2, 198, "NETWORK_IO_ERROR");
        f47858e = r5;
        EnumC2776a6 r6 = new EnumC2776a6(3, 197, "OUT_OF_MEMORY_ERROR");
        EnumC2776a6 r7 = new EnumC2776a6(4, 196, "INVALID_ENCRYPTED_RESPONSE_RECEIVED");
        EnumC2776a6 r8 = new EnumC2776a6(5, 195, "RESPONSE_EXCEEDS_SPECIFIED_SIZE_LIMIT");
        EnumC2776a6 r9 = new EnumC2776a6(6, 194, "GZIP_DECOMPRESSION_FAILED");
        EnumC2776a6 r10 = new EnumC2776a6(7, 193, "BAD_REQUEST");
        f47859f = r10;
        EnumC2776a6 r11 = new EnumC2776a6(8, 192, "GDPR_COMPLIANCE_ENFORCED");
        EnumC2776a6 r12 = new EnumC2776a6(9, 191, "GENERIC_HTTP_2XX");
        f47860g = r12;
        EnumC2776a6 r13 = new EnumC2776a6(10, FacebookRequestErrorClassification.EC_INVALID_TOKEN, "RESPONSE_PARSING_ERROR");
        EnumC2776a6 r14 = new EnumC2776a6(11, 189, "RETRY_ATTEMPTED");
        EnumC2776a6 r15 = new EnumC2776a6(12, TsExtractor.TS_PACKET_SIZE, "NETWORK_UNAVAILABLE_CONTEXT_LOSS");
        f47861h = r15;
        EnumC2776a6 r16 = new EnumC2776a6(13, WebmConstants.MkvEbmlElement.CUE_POINT, "NETWORK_UNAVAILABLE_IDLE_MODE");
        f47862i = r16;
        EnumC2776a6 r17 = new EnumC2776a6(14, WebmConstants.MkvEbmlElement.PIXEL_HEIGHT, "NETWORK_UNAVAILABLE_NO_CONNECTION_M_OR_ABOVE");
        f47863j = r17;
        EnumC2776a6 r18 = new EnumC2776a6(15, WebmConstants.MkvEbmlElement.FLAG_ENABLED, "NETWORK_UNAVAILABLE_NO_CONNECTION_BELOW_M");
        f47864k = r18;
        EnumC2776a6 r19 = new EnumC2776a6(16, 184, "NETWORK_UNAVAILABLE_EXCEPTION");
        f47865l = r19;
        EnumC2776a6 r20 = new EnumC2776a6(17, WebmConstants.MkvEbmlElement.CUE_TRACK_POSITIONS, "NETWORK_PREPARE_FAIL");
        f47866m = r20;
        EnumC2776a6 r21 = new EnumC2776a6(18, WebmConstants.MkvEbmlElement.SAMPLING_FREQUENCY, "NETWORK_REQUEST_GENERIC_DROPPED_BY_INTERCEPTOR");
        EnumC2776a6 r22 = new EnumC2776a6(19, 180, "NETWORK_REQUEST_CANCELLED");
        f47867n = r22;
        EnumC2776a6 r23 = new EnumC2776a6(20, WebmConstants.MkvEbmlElement.CUE_TIME, "NETWORK_REQUEST_EXCEPTION");
        EnumC2776a6 r24 = new EnumC2776a6(21, 182, "NETWORK_UNAVAILABLE_CUSTOM_VALIDATOR");
        f47868o = r24;
        EnumC2776a6 r25 = new EnumC2776a6(22, 178, "NETWORK_REDIRECT_MALFORMED");
        f47869p = r25;
        EnumC2776a6 r26 = new EnumC2776a6(23, 204, "HTTP_NO_CONTENT");
        EnumC2776a6 r27 = new EnumC2776a6(24, 304, "HTTP_NOT_MODIFIED");
        EnumC2776a6 r28 = new EnumC2776a6(25, 303, "HTTP_SEE_OTHER");
        EnumC2776a6 r29 = new EnumC2776a6(26, 404, "HTTP_SERVER_NOT_FOUND");
        EnumC2776a6 r30 = new EnumC2776a6(27, 302, "HTTP_MOVED_TEMP");
        EnumC2776a6 r31 = new EnumC2776a6(28, 500, "HTTP_INTERNAL_SERVER_ERROR");
        EnumC2776a6 r32 = new EnumC2776a6(29, 501, "HTTP_NOT_IMPLEMENTED");
        EnumC2776a6 r33 = new EnumC2776a6(30, 502, "HTTP_BAD_GATEWAY");
        EnumC2776a6 r34 = new EnumC2776a6(31, 503, "HTTP_SERVER_NOT_AVAILABLE");
        EnumC2776a6 r35 = new EnumC2776a6(32, 504, "HTTP_GATEWAY_TIMEOUT");
        f47870q = r35;
        EnumC2776a6[] r36 = {r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, new EnumC2776a6(33, 505, "HTTP_VERSION_NOT_SUPPORTED"), new EnumC2776a6(34, 401, "HTTP_UNAUTHORISED"), new EnumC2776a6(35, CommonGatewayClient.CODE_599, "SERVER_ERROR_END_CODE")};
        f47871r = r36;
        EnumEntries r37 = EnumEntriesKt.a(r36);
        f47855b = new Y5();
        f47856c = new SparseArray();
        Iterator<E> r38 = r37.iterator();
    L4:
        if (r38.hasNext() == false) goto L6;
        EnumC2776a6 r39 = (EnumC2776a6) r38.next();
        f47856c.put(r39.f47872a, r39);
        goto L4
    }

    public EnumC2776a6(int r3, int r4, String r5) {
        super(r5, r3);
        this.f47872a = r4;
    }

    public static EnumC2776a6 valueOf(String r3) {
        return (EnumC2776a6) Enum.valueOf(EnumC2776a6.class, r3);
    }

    public static EnumC2776a6[] values() {
        return (EnumC2776a6[]) f47871r.clone();
    }
}
