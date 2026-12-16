package com.mbridge.msdk.thrid.okhttp.internal.http2;

import androidx.media3.muxer.WebmConstants;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.jaudiotagger.audio.mp3.MPEGFrameHeader;

/* JADX INFO: loaded from: classes5.dex */
class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f56666b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f56667c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final k f56668d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f56669a;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a[] f56670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f56671b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f56672c;

        a() {
            this.f56670a = new a[256];
            this.f56671b = 0;
            this.f56672c = 0;
        }

        a(int r3, int r4) {
            this.f56670a = null;
            this.f56671b = r3;
            int r5 = r4 & 7;
            if (r5 != 0) goto L5;
            r5 = 8;
        L5:
            this.f56672c = r5;
        }
    }

    static {
        f56666b = new int[]{8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, 1016, 1017, 4090, 8185, 21, 248, 2042, 1018, 1019, 249, 2043, 250, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, WebmConstants.MkvEbmlElement.REFERENCE_BLOCK, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, 116, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 40, 41, 42, 7, 43, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 44, 8, 9, 45, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 122, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};
        f56667c = new byte[]{13, 23, 28, 28, 28, 28, 28, 28, 28, 24, 30, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 28, 6, 10, 10, 12, 13, 6, 8, 11, 10, 10, 8, 11, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, 15, 6, 12, 10, 13, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, 13, 19, 13, 14, 6, 15, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, 15, 11, 14, 13, 28, 20, 22, 20, 20, 22, 22, 22, 23, 22, 23, 23, 23, 23, 23, 24, 23, 24, 24, 22, 23, 24, 23, 23, 23, 23, 21, 22, 23, 22, 23, 23, 24, 22, 21, 20, 22, 22, 23, 23, 21, 23, 22, 22, 24, 21, 22, 23, 23, 21, 21, 22, 21, 23, 22, 23, 23, 20, 22, 22, 22, 23, 22, 22, 23, 26, 26, 20, 19, 22, 23, 22, 25, 26, 26, 26, 27, 27, 26, 24, 25, 19, 21, 26, 27, 27, 26, 27, 24, 21, 21, 26, 26, 28, 27, 27, 27, 20, 24, 20, 21, 22, 21, 21, 23, 22, 22, 25, 25, 24, 24, 26, 23, 26, 27, 26, 26, 27, 27, 27, 27, 27, 28, 27, 27, 27, 27, 27, 26};
        f56668d = new k();
    }

    private k() {
        this.f56669a = new a();
        a();
    }

    public static k b() {
        return f56668d;
    }

    void a(com.mbridge.msdk.thrid.okio.f r8, com.mbridge.msdk.thrid.okio.d r9) throws IOException {
        long r3 = 0;
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r4 >= r8.j()) goto L10;
        int r6 = r8.a(r4) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r7 = f56666b[r6];
        byte r10 = f56667c[r6];
        r3 = (r3 << r10) | ((long) r7);
        r5 = r5 + r10;
    L7:
        if (r5 < 8) goto L9;
        r5 = r5 - 8;
        r9.writeByte((int) (r3 >> r5));
        goto L7
    L9:
        r4 = r4 + 1;
        goto L4
    L10:
        if (r5 <= 0) goto L15;
        r9.writeByte((int) ((r3 << (8 - r5)) | ((long) (255 >>> r5))));
        return;
    }

    int a(com.mbridge.msdk.thrid.okio.f r6) {
        long r3 = 0;
        int r4 = 0;
    L4:
        if (r4 >= r6.j()) goto L7;
        int r5 = r6.a(r4) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r3 = r3 + ((long) f56667c[r5]);
        r4 = r4 + 1;
        goto L4
    L7:
        return (int) ((r3 + 7) >> 3);
    }

    byte[] a(byte[] r7) {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        a r4 = this.f56669a;
        int r5 = 0;
        int r6 = 0;
        int r8 = 0;
    L4:
        if (r5 >= r7.length) goto L13;
        r6 = (r6 << 8) | (r7[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        r8 = r8 + 8;
    L7:
        if (r8 < 8) goto L12;
        r4 = r4.f56670a[(r6 >>> (r8 - 8)) & 255];
        if (r4.f56670a == null) goto L10;
        r8 = r8 - 8;
        goto L7
    L10:
        r3.write(r4.f56671b);
        r8 = r8 - r4.f56672c;
        r4 = this.f56669a;
        goto L7
    L12:
        r5 = r5 + 1;
    L13:
        if (r8 <= 0) goto L21;
        a r9 = r4.f56670a[(r6 << (8 - r8)) & 255];
        if (r9.f56670a != null) goto L21;
        if (r9.f56672c > r8) goto L21;
        r3.write(r9.f56671b);
        r8 = r8 - r9.f56672c;
        r4 = this.f56669a;
    L21:
        return r3.toByteArray();
    }

    private void a() {
        int r3 = 0;
    L3:
        byte[] r4 = f56667c;
        if (r3 >= r4.length) goto L6;
        a(r3, f56666b[r3], r4[r3]);
        r3 = r3 + 1;
        goto L3
    }

    private void a(int r5, int r6, byte r7) {
        a r3 = new a(r5, r7);
        a r8 = this.f56669a;
    L4:
        if (r7 <= 8) goto L13;
        r7 = (byte) (r7 - 8);
        int r4 = (r6 >>> r7) & 255;
        a[] r9 = r8.f56670a;
        if (r9 == null) goto L12;
        if (r9[r4] != null) goto L10;
        r9[r4] = new a();
    L10:
        r8 = r8.f56670a[r4];
        goto L4
    L12:
        throw new IllegalStateException("invalid dictionary: prefix not unique");
    L13:
        int r10 = 8 - r7;
        int r11 = (r6 << r10) & 255;
        int r12 = 1 << r10;
        int r13 = r11;
    L15:
        if (r13 >= (r11 + r12)) goto L17;
        r8.f56670a[r13] = r3;
        r13 = r13 + 1;
        goto L15
    }
}
