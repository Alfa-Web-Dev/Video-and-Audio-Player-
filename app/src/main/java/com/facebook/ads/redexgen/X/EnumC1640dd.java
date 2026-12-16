package com.facebook.ads.redexgen.X;

import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.muxer.WebmConstants;
import androidx.mediarouter.media.MediaRouter;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1640dd extends Enum<EnumC1640dd> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ EnumC1640dd[] A03 = null;
    public static final EnumC1640dd A04 = null;
    public static final EnumC1640dd A05 = null;
    public static final EnumC1640dd A06 = null;
    public static final EnumC1640dd A07 = null;
    public static final EnumC1640dd A08 = null;
    public static final EnumC1640dd A09 = null;
    public static final EnumC1640dd A0A = null;
    public static final EnumC1640dd A0B = null;
    public static final EnumC1640dd A0C = null;
    public static final EnumC1640dd A0D = null;
    public static final EnumC1640dd A0E = null;
    public static final EnumC1640dd A0F = null;
    public static final EnumC1640dd A0G = null;
    public static final EnumC1640dd A0H = null;
    public static final EnumC1640dd A0I = null;
    public static final EnumC1640dd A0J = null;
    public static final EnumC1640dd A0K = null;
    public static final EnumC1640dd A0L = null;
    public static final EnumC1640dd A0M = null;
    public static final EnumC1640dd A0N = null;
    public final int A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_TUNNEL_CONNECTION_FAILED);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{-19, -16, 11, -11, -6, -1, 1, -14, -14, -11, -17, -11, -15, -6, 0, 11, 2, -11, -1, -11, -18, -8, -15, 11, -19, -2, -15, -19, -52, -49, -22, -44, -39, -22, -41, -38, -50, -42, -34, -50, -35, -48, -48, -39, -41, -38, -11, -33, -23, -11, -28, -27, -22, -11, -33, -28, -11, -41, -39, -22, -33, -20, -33, -22, -17, 28, 31, 58, 36, 46, 58, 41, 42, 47, 58, 49, 36, 46, 36, 29, 39, 32, 38, 41, 68, 46, 56, 68, 51, 58, 49, 49, -38, -35, -8, -30, -20, -8, -24, -37, -20, -19, -21, -18, -36, -19, -34, -35, 32, 35, 62, 40, 50, 62, 46, 33, 50, 51, 49, 52, 34, 51, 36, 35, 62, 33, 56, 62, 42, 36, 56, 38, 52, 32, 49, 35, -54, -51, -24, -46, -36, -24, -35, -37, -54, -41, -36, -39, -54, -37, -50, -41, -35, -11, -8, 19, 3, -6, -6, 7, -9, 6, -7, -7, 2, 19, -10, 3, 8, 8, 3, 1, -6, -3, 24, 8, -1, -1, 12, -4, 11, -2, -2, 7, 24, 1, 8, 11, 2, 19, 8, 7, 13, -6, 5, 5, 18, -9, -6, 21, 5, -4, -4, 9, -7, 8, -5, -5, 4, 21, 10, 5, 6, 17, 20, 47, 38, 25, 21, 39, 17, 18, 25, 28, 25, 36, 41, 47, 36, 25, 19, 27, 47, 20, 37, 34, 17, 36, 25, 31, 30, 47, 52, 60, 39, 50, 47, 42, 69, 42, 47, 51, 43, 52, 57, 47, 53, 52, 57, 49, 54, 62, 41, 52, 49, 44, 71, 56, 41, 58, 45, 54, 60, -40, -35, -27, -48, -37, -40, -45, -18, -26, -40, -35, -45, -34, -26, -56, -46, -34, -43, -56, -60, -42, -64, -63, -53, -60, -14, -29, -12, -25, -16, -10, 1, -21, -11, 1, -16, -9, -18, -18, -2, -18, -3, -16, -16, -7, 10, -7, -6, -1, 10, -12, -7, -1, -16, -3, -20, -18, -1, -12, 1, -16, -28, -35, -38, -35, -34, -26, -35, -6, -19, -23, -5, 3, -14, -13, -8, 3, -9, -20, -13, -5, -14};
    }

    static {
        A02 = new String[]{"gZn0YqQsyH3LboqGd", "6iEgNNIPZgZDIlTtX4b9VIYTNqcrnf4m", "XAoGi5mGaFQZFqWDdkVsCV3Av2NgJGYo", "KNn7BidFAgrMQUXMp", "TFPIQvVTE4U7hjn2v090srkxUrTQUx3T", "U5RMGFHSAmwAw", "0XKBrb3At6dwoT0wmD89VHK9vq2VdTUa", "idRv"};
        A01();
        A0M = new EnumC1640dd(A00(334, 7, 32), 0, 0);
        A0J = new EnumC1640dd(A00(MBSupportMuteAdType.INTERSTITIAL_VIDEO, 11, 16), 1, 1);
        A08 = new EnumC1640dd(A00(82, 10, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), 2, 2);
        A0H = new EnumC1640dd(A00(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_CHANGED, 14, Sdk.SDKError.Reason.TPAT_ERROR_VALUE), 3, 3);
        A0I = new EnumC1640dd(A00(273, 14, 32), 4, 4);
        A07 = new EnumC1640dd(A00(65, 17, 108), 5, 5);
        A0G = new EnumC1640dd(A00(WebmConstants.MkvEbmlElement.CUE_CLUSTER_POSITION, 18, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE), 6, 6);
        A0B = new EnumC1640dd(A00(136, 17, 26), 7, 7);
        A09 = new EnumC1640dd(A00(92, 16, 42), 8, 8);
        A0D = new EnumC1640dd(A00(TsExtractor.TS_STREAM_TYPE_AC4, 25, 74), 9, 9);
        A0E = new EnumC1640dd(A00(197, 16, 71), 10, 10);
        A0C = new EnumC1640dd(A00(153, 19, 69), 11, 11);
        A0L = new EnumC1640dd(A00(312, 22, 60), 12, 12);
        A04 = new EnumC1640dd(A00(0, 28, 61), 13, 13);
        A0F = new EnumC1640dd(A00(Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 28, 97), 14, 14);
        A0A = new EnumC1640dd(A00(108, 28, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE), 15, 15);
        A05 = new EnumC1640dd(A00(28, 16, 28), 16, 16);
        A06 = new EnumC1640dd(A00(44, 21, 39), 17, 17);
        A0K = new EnumC1640dd(A00(298, 14, 51), 18, 18);
        A0N = new EnumC1640dd(A00(FacebookRequestErrorClassification.EC_TOO_MANY_USER_ACTION_CALLS, 14, 53), 19, 19);
        A03 = A02();
    }

    public EnumC1640dd(String r3, int r4, int r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static /* synthetic */ EnumC1640dd[] A02() {
        return new EnumC1640dd[]{A0M, A0J, A08, A0H, A0I, A07, A0G, A0B, A09, A0D, A0E, A0C, A0L, A04, A0F, A0A, A05, A06, A0K, A0N};
    }

    public final int A03() {
        return this.A00;
    }

    public static EnumC1640dd valueOf(String r3) {
        return (EnumC1640dd) Enum.valueOf(EnumC1640dd.class, r3);
    }

    public static EnumC1640dd[] values() {
        EnumC1640dd[] r3 = (EnumC1640dd[]) A03.clone();
        String[] r4 = A02;
        String r5 = r4[0];
        String r6 = r4[3];
        if (r5.length() != r6.length()) goto L5;
        String[] r7 = A02;
        r7[7] = "Wh9W";
        r7[5] = "B2LYMxTEPLD3A";
        return r3;
    L5:
        throw new RuntimeException();
    }
}
