package com.bytedance.sdk.openadsdk.as;

import androidx.media3.muxer.WebmConstants;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import es.dmoral.toasty.BuildConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class bb {
    private static final bb[] qam = null;
    private final nf[] lej;
    private final int nf;
    private final int sh;

    public static final class nf {
        private final qam[] nf;
        private final int qam;

        nf(int r3, qam... r4) {
            this.qam = r3;
            this.nf = r4;
        }

        public int lej() {
            return this.qam * nf();
        }

        public int nf() {
            qam[] r3 = this.nf;
            int r4 = r3.length;
            int r5 = 0;
            int r6 = 0;
        L3:
            if (r5 >= r4) goto L5;
            r6 = r6 + r3[r5].qam();
            r5 = r5 + 1;
            goto L3
        L5:
            return r6;
        }

        public int qam() {
            return this.qam;
        }

        public qam[] sh() {
            return this.nf;
        }
    }

    public static final class qam {
        private final int nf;
        private final int qam;

        qam(int r3, int r4) {
            this.qam = r3;
            this.nf = r4;
        }

        public int nf() {
            return this.nf;
        }

        public int qam() {
            return this.qam;
        }
    }

    static {
        qam = sh();
    }

    private bb(int r5, int[] r6, nf... r7) {
        this.nf = r5;
        this.lej = r7;
        int r8 = 0;
        int r9 = r7[0].qam();
        qam[] r10 = r7[0].sh();
        int r3 = r10.length;
        int r4 = 0;
    L3:
        if (r8 >= r3) goto L5;
        qam r11 = r10[r8];
        r4 = r4 + (r11.qam() * (r11.nf() + r9));
        r8 = r8 + 1;
        goto L3
    L5:
        this.sh = r4;
    }

    private static bb[] sh() {
        return new bb[]{new bb(1, new int[0], new nf[]{new nf(7, new qam[]{new qam(1, 19)}), new nf(10, new qam[]{new qam(1, 16)}), new nf(13, new qam[]{new qam(1, 13)}), new nf(17, new qam[]{new qam(1, 9)})}), new bb(2, new int[]{6, 18}, new nf[]{new nf(10, new qam[]{new qam(1, 34)}), new nf(16, new qam[]{new qam(1, 28)}), new nf(22, new qam[]{new qam(1, 22)}), new nf(28, new qam[]{new qam(1, 16)})}), new bb(3, new int[]{6, 22}, new nf[]{new nf(15, new qam[]{new qam(1, 55)}), new nf(26, new qam[]{new qam(1, 44)}), new nf(18, new qam[]{new qam(2, 17)}), new nf(22, new qam[]{new qam(2, 13)})}), new bb(4, new int[]{6, 26}, new nf[]{new nf(20, new qam[]{new qam(1, 80)}), new nf(18, new qam[]{new qam(2, 32)}), new nf(26, new qam[]{new qam(2, 24)}), new nf(16, new qam[]{new qam(4, 9)})}), new bb(5, new int[]{6, 30}, new nf[]{new nf(26, new qam[]{new qam(1, 108)}), new nf(24, new qam[]{new qam(2, 43)}), new nf(18, new qam[]{new qam(2, 15), new qam(2, 16)}), new nf(22, new qam[]{new qam(2, 11), new qam(2, 12)})}), new bb(6, new int[]{6, 34}, new nf[]{new nf(18, new qam[]{new qam(2, 68)}), new nf(16, new qam[]{new qam(4, 27)}), new nf(24, new qam[]{new qam(4, 19)}), new nf(28, new qam[]{new qam(4, 15)})}), new bb(7, new int[]{6, 22, 38}, new nf[]{new nf(20, new qam[]{new qam(2, 78)}), new nf(18, new qam[]{new qam(4, 31)}), new nf(18, new qam[]{new qam(2, 14), new qam(4, 15)}), new nf(26, new qam[]{new qam(4, 13), new qam(1, 14)})}), new bb(8, new int[]{6, 24, 42}, new nf[]{new nf(24, new qam[]{new qam(2, 97)}), new nf(22, new qam[]{new qam(2, 38), new qam(2, 39)}), new nf(22, new qam[]{new qam(4, 18), new qam(2, 19)}), new nf(26, new qam[]{new qam(4, 14), new qam(2, 15)})}), new bb(9, new int[]{6, 26, 46}, new nf[]{new nf(30, new qam[]{new qam(2, 116)}), new nf(22, new qam[]{new qam(3, 36), new qam(2, 37)}), new nf(20, new qam[]{new qam(4, 16), new qam(4, 17)}), new nf(24, new qam[]{new qam(4, 12), new qam(4, 13)})}), new bb(10, new int[]{6, 28, 50}, new nf[]{new nf(18, new qam[]{new qam(2, 68), new qam(2, 69)}), new nf(26, new qam[]{new qam(4, 43), new qam(1, 44)}), new nf(24, new qam[]{new qam(6, 19), new qam(2, 20)}), new nf(28, new qam[]{new qam(6, 15), new qam(2, 16)})}), new bb(11, new int[]{6, 30, 54}, new nf[]{new nf(20, new qam[]{new qam(4, 81)}), new nf(30, new qam[]{new qam(1, 50), new qam(4, 51)}), new nf(28, new qam[]{new qam(4, 22), new qam(4, 23)}), new nf(24, new qam[]{new qam(3, 12), new qam(8, 13)})}), new bb(12, new int[]{6, 32, 58}, new nf[]{new nf(24, new qam[]{new qam(2, 92), new qam(2, 93)}), new nf(22, new qam[]{new qam(6, 36), new qam(2, 37)}), new nf(26, new qam[]{new qam(4, 20), new qam(6, 21)}), new nf(28, new qam[]{new qam(7, 14), new qam(4, 15)})}), new bb(13, new int[]{6, 34, 62}, new nf[]{new nf(26, new qam[]{new qam(4, 107)}), new nf(22, new qam[]{new qam(8, 37), new qam(1, 38)}), new nf(24, new qam[]{new qam(8, 20), new qam(4, 21)}), new nf(22, new qam[]{new qam(12, 11), new qam(4, 12)})}), new bb(14, new int[]{6, 26, 46, 66}, new nf[]{new nf(30, new qam[]{new qam(3, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE), new qam(1, 116)}), new nf(24, new qam[]{new qam(4, 40), new qam(5, 41)}), new nf(20, new qam[]{new qam(11, 16), new qam(5, 17)}), new nf(24, new qam[]{new qam(11, 12), new qam(5, 13)})}), new bb(15, new int[]{6, 26, 48, 70}, new nf[]{new nf(22, new qam[]{new qam(5, 87), new qam(1, 88)}), new nf(24, new qam[]{new qam(5, 41), new qam(5, 42)}), new nf(30, new qam[]{new qam(5, 24), new qam(7, 25)}), new nf(24, new qam[]{new qam(11, 12), new qam(7, 13)})}), new bb(16, new int[]{6, 26, 50, 74}, new nf[]{new nf(24, new qam[]{new qam(5, 98), new qam(1, 99)}), new nf(28, new qam[]{new qam(7, 45), new qam(3, 46)}), new nf(24, new qam[]{new qam(15, 19), new qam(2, 20)}), new nf(30, new qam[]{new qam(3, 15), new qam(13, 16)})}), new bb(17, new int[]{6, 30, 54, 78}, new nf[]{new nf(28, new qam[]{new qam(1, 107), new qam(5, 108)}), new nf(28, new qam[]{new qam(10, 46), new qam(1, 47)}), new nf(28, new qam[]{new qam(1, 22), new qam(15, 23)}), new nf(28, new qam[]{new qam(2, 14), new qam(17, 15)})}), new bb(18, new int[]{6, 30, 56, 82}, new nf[]{new nf(30, new qam[]{new qam(5, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL), new qam(1, Sdk.SDKError.Reason.TPAT_ERROR_VALUE)}), new nf(26, new qam[]{new qam(9, 43), new qam(4, 44)}), new nf(28, new qam[]{new qam(17, 22), new qam(1, 23)}), new nf(28, new qam[]{new qam(2, 14), new qam(19, 15)})}), new bb(19, new int[]{6, 30, 58, 86}, new nf[]{new nf(28, new qam[]{new qam(3, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE), new qam(4, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE)}), new nf(26, new qam[]{new qam(3, 44), new qam(11, 45)}), new nf(26, new qam[]{new qam(17, 21), new qam(4, 22)}), new nf(26, new qam[]{new qam(9, 13), new qam(16, 14)})}), new bb(20, new int[]{6, 34, 62, 90}, new nf[]{new nf(28, new qam[]{new qam(3, 107), new qam(5, 108)}), new nf(26, new qam[]{new qam(3, 41), new qam(13, 42)}), new nf(30, new qam[]{new qam(15, 24), new qam(5, 25)}), new nf(28, new qam[]{new qam(15, 15), new qam(10, 16)})}), new bb(21, new int[]{6, 28, 50, 72, 94}, new nf[]{new nf(28, new qam[]{new qam(4, 116), new qam(4, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE)}), new nf(26, new qam[]{new qam(17, 42)}), new nf(28, new qam[]{new qam(17, 22), new qam(6, 23)}), new nf(30, new qam[]{new qam(19, 16), new qam(6, 17)})}), new bb(22, new int[]{6, 26, 50, 74, 98}, new nf[]{new nf(28, new qam[]{new qam(2, 111), new qam(7, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE)}), new nf(28, new qam[]{new qam(17, 46)}), new nf(30, new qam[]{new qam(7, 24), new qam(16, 25)}), new nf(24, new qam[]{new qam(34, 13)})}), new bb(23, new int[]{6, 30, 54, 78, 102}, new nf[]{new nf(30, new qam[]{new qam(4, Sdk.SDKError.Reason.TPAT_ERROR_VALUE), new qam(5, 122)}), new nf(28, new qam[]{new qam(4, 47), new qam(14, 48)}), new nf(30, new qam[]{new qam(11, 24), new qam(14, 25)}), new nf(30, new qam[]{new qam(16, 15), new qam(14, 16)})}), new bb(24, new int[]{6, 28, 54, 80, 106}, new nf[]{new nf(30, new qam[]{new qam(6, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE), new qam(4, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE)}), new nf(28, new qam[]{new qam(6, 45), new qam(14, 46)}), new nf(30, new qam[]{new qam(11, 24), new qam(16, 25)}), new nf(30, new qam[]{new qam(30, 16), new qam(2, 17)})}), new bb(25, new int[]{6, 32, 58, 84, 110}, new nf[]{new nf(26, new qam[]{new qam(8, 106), new qam(4, 107)}), new nf(28, new qam[]{new qam(8, 47), new qam(13, 48)}), new nf(30, new qam[]{new qam(7, 24), new qam(22, 25)}), new nf(30, new qam[]{new qam(22, 15), new qam(13, 16)})}), new bb(26, new int[]{6, 30, 58, 86, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE}, new nf[]{new nf(28, new qam[]{new qam(10, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE), new qam(2, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE)}), new nf(28, new qam[]{new qam(19, 46), new qam(4, 47)}), new nf(28, new qam[]{new qam(28, 22), new qam(6, 23)}), new nf(30, new qam[]{new qam(33, 16), new qam(4, 17)})}), new bb(27, new int[]{6, 34, 62, 90, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, new nf[]{new nf(30, new qam[]{new qam(8, 122), new qam(4, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE)}), new nf(28, new qam[]{new qam(22, 45), new qam(3, 46)}), new nf(30, new qam[]{new qam(8, 23), new qam(26, 24)}), new nf(30, new qam[]{new qam(12, 15), new qam(28, 16)})}), new bb(28, new int[]{6, 26, 50, 74, 98, 122}, new nf[]{new nf(30, new qam[]{new qam(3, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE), new qam(10, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE)}), new nf(28, new qam[]{new qam(3, 45), new qam(23, 46)}), new nf(30, new qam[]{new qam(4, 24), new qam(31, 25)}), new nf(30, new qam[]{new qam(11, 15), new qam(31, 16)})}), new bb(29, new int[]{6, 30, 54, 78, 102, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE}, new nf[]{new nf(30, new qam[]{new qam(7, 116), new qam(7, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE)}), new nf(28, new qam[]{new qam(21, 45), new qam(7, 46)}), new nf(30, new qam[]{new qam(1, 23), new qam(37, 24)}), new nf(30, new qam[]{new qam(19, 15), new qam(26, 16)})}), new bb(30, new int[]{6, 26, 52, 78, 104, 130}, new nf[]{new nf(30, new qam[]{new qam(5, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE), new qam(10, 116)}), new nf(28, new qam[]{new qam(19, 47), new qam(10, 48)}), new nf(30, new qam[]{new qam(15, 24), new qam(25, 25)}), new nf(30, new qam[]{new qam(23, 15), new qam(25, 16)})}), new bb(31, new int[]{6, 30, 56, 82, 108, 134}, new nf[]{new nf(30, new qam[]{new qam(13, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE), new qam(3, 116)}), new nf(28, new qam[]{new qam(2, 46), new qam(29, 47)}), new nf(30, new qam[]{new qam(42, 24), new qam(1, 25)}), new nf(30, new qam[]{new qam(23, 15), new qam(28, 16)})}), new bb(32, new int[]{6, 34, 60, 86, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, 138}, new nf[]{new nf(30, new qam[]{new qam(17, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE)}), new nf(28, new qam[]{new qam(10, 46), new qam(23, 47)}), new nf(30, new qam[]{new qam(10, 24), new qam(35, 25)}), new nf(30, new qam[]{new qam(19, 15), new qam(35, 16)})}), new bb(33, new int[]{6, 30, 58, 86, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 142}, new nf[]{new nf(30, new qam[]{new qam(17, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE), new qam(1, 116)}), new nf(28, new qam[]{new qam(14, 46), new qam(21, 47)}), new nf(30, new qam[]{new qam(29, 24), new qam(19, 25)}), new nf(30, new qam[]{new qam(11, 15), new qam(46, 16)})}), new bb(34, new int[]{6, 34, 62, 90, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 146}, new nf[]{new nf(30, new qam[]{new qam(13, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE), new qam(6, 116)}), new nf(28, new qam[]{new qam(14, 46), new qam(23, 47)}), new nf(30, new qam[]{new qam(44, 24), new qam(7, 25)}), new nf(30, new qam[]{new qam(59, 16), new qam(1, 17)})}), new bb(35, new int[]{6, 30, 54, 78, 102, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, BuildConfig.VERSION_CODE}, new nf[]{new nf(30, new qam[]{new qam(12, Sdk.SDKError.Reason.TPAT_ERROR_VALUE), new qam(7, 122)}), new nf(28, new qam[]{new qam(12, 47), new qam(26, 48)}), new nf(30, new qam[]{new qam(39, 24), new qam(14, 25)}), new nf(30, new qam[]{new qam(22, 15), new qam(41, 16)})}), new bb(36, new int[]{6, 24, 50, 76, 102, 128, WebmConstants.MkvEbmlElement.FLAG_INTERLACED}, new nf[]{new nf(30, new qam[]{new qam(6, Sdk.SDKError.Reason.TPAT_ERROR_VALUE), new qam(14, 122)}), new nf(28, new qam[]{new qam(6, 47), new qam(34, 48)}), new nf(30, new qam[]{new qam(46, 24), new qam(10, 25)}), new nf(30, new qam[]{new qam(2, 15), new qam(64, 16)})}), new bb(37, new int[]{6, 28, 54, 80, 106, 132, 158}, new nf[]{new nf(30, new qam[]{new qam(17, 122), new qam(4, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE)}), new nf(28, new qam[]{new qam(29, 46), new qam(14, 47)}), new nf(30, new qam[]{new qam(49, 24), new qam(10, 25)}), new nf(30, new qam[]{new qam(24, 15), new qam(46, 16)})}), new bb(38, new int[]{6, 32, 58, 84, 110, 136, 162}, new nf[]{new nf(30, new qam[]{new qam(4, 122), new qam(18, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE)}), new nf(28, new qam[]{new qam(13, 46), new qam(32, 47)}), new nf(30, new qam[]{new qam(48, 24), new qam(14, 25)}), new nf(30, new qam[]{new qam(42, 15), new qam(32, 16)})}), new bb(39, new int[]{6, 26, 54, 82, 110, 138, WebmConstants.MkvEbmlElement.BLOCK_MORE}, new nf[]{new nf(30, new qam[]{new qam(20, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE), new qam(4, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE)}), new nf(28, new qam[]{new qam(40, 47), new qam(7, 48)}), new nf(30, new qam[]{new qam(43, 24), new qam(22, 25)}), new nf(30, new qam[]{new qam(10, 15), new qam(67, 16)})}), new bb(40, new int[]{6, 30, 58, 86, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 142, 170}, new nf[]{new nf(30, new qam[]{new qam(19, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), new qam(6, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE)}), new nf(28, new qam[]{new qam(18, 47), new qam(31, 48)}), new nf(30, new qam[]{new qam(34, 24), new qam(34, 25)}), new nf(30, new qam[]{new qam(20, 15), new qam(61, 16)})})};
    }

    public int lej() {
        return (this.nf * 4) + 17;
    }

    public int nf() {
        return this.sh;
    }

    public int qam() {
        return this.nf;
    }

    public nf qam(qgq r3) {
        return this.lej[r3.ordinal()];
    }

    public static bb qam(int r3) {
        if (r3 <= 0) goto L8;
        if (r3 > 40) goto L8;
        return qam[r3 - 1];
    L8:
        throw new IllegalArgumentException();
    }
}
