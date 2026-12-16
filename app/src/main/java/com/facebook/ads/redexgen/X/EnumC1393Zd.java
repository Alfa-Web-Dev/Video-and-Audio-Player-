package com.facebook.ads.redexgen.X;

import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1393Zd extends Enum<EnumC1393Zd> {
    public static byte[] A03;
    public static String[] A04;
    public static final /* synthetic */ EnumC1393Zd[] A05 = null;
    public static final EnumC1393Zd A06 = null;
    public static final EnumC1393Zd A07 = null;
    public static final EnumC1393Zd A08 = null;
    public static final EnumC1393Zd A09 = null;
    public static final EnumC1393Zd A0A = null;
    public static final EnumC1393Zd A0B = null;
    public EnumC1391Zb A00;
    public String A01;
    public boolean A02;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A03, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A04[0].length() == 21) goto L11;
        A04[6] = "L2okF1EslEaalsNeHTyc5h4gzS7LeSXc";
        if (r8 >= r3) goto L9;
        r7[r8] = (byte) ((r7[r8] - r6) - 64);
        r8 = r8 + 1;
        goto L3
    L9:
        return new String(r7);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A03 = new byte[]{-84, -77, -82, -82, -81, -68, -55, -66, -71, -75, -81, -72, -55, -77, -72, -80, -71, -24, -25, -29, -10, -9, -12, -25, 1, -27, -15, -16, -24, -21, -23, -102, -106, -117, -115, -113, -105, -113, -104, -98, -87, -112, -103, -100, -105, -117, -98, -99, -57, -61, -72, -70, -68, -60, -68, -59, -53, -42, -64, -69, -54, -6, -4, -17, -16, -17, -2, -19, -14, -17, -18, 9, -21, -18, 9, -4, -17, -3, -6, -7, -8, -3, -17, -3, -71, -69, -82, -81, -82, -67, -84, -79, -56, -66, -69, -75, -68, 16, 23, 18, 18, 19, 32, 13, 34, 29, 25, 19, 28, 13, 23, 28, 20, 29, -21, -22, -26, -7, -6, -9, -22, -28, -24, -12, -13, -21, -18, -20, -73, -77, -88, -86, -84, -76, -84, -75, -69, 116, -83, -74, -71, -76, -88, -69, -70, -15, -19, -30, -28, -26, -18, -26, -17, -11, -82, -22, -27, -12, -10, -8, -21, -20, -21, -6, -23, -18, -27, -5, -8, -14, -7, -69, -67, -80, -79, -80, -65, -82, -77, -80, -81, 120, -84, -81, 120, -67, -80, -66, -69, -70, -71, -66, -80, -66};
    }

    static {
        A04 = new String[]{"5nlxAwyA", "XE2Zsycz8fD7h8FgdoKIBt2o6qMFmPIY", "ofhaw7uVp81FR8wRHHXoQVmraV", "Aw6MVAVF6astqfly", "IHvRq", "3UILp2hbsByEPqyl", "Bb0lGURQLUOEhbLX0rukWyrGFqKWpMNP", "bqLym"};
        A01();
        A09 = new EnumC1393Zd(A00(48, 13, 55), 0, A00(145, 13, 65), EnumC1391Zb.A02, true);
        A08 = new EnumC1393Zd(A00(31, 17, 10), 1, A00(128, 17, 7), EnumC1391Zb.A03, true);
        A07 = new EnumC1393Zd(A00(17, 14, 98), 2, A00(Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 14, 69), EnumC1391Zb.A03, false);
        A0A = new EnumC1393Zd(A00(61, 23, 106), 3, A00(WebmConstants.MkvEbmlElement.PREV_SIZE, 23, 11), EnumC1391Zb.A03, false);
        A0B = new EnumC1393Zd(A00(84, 13, 41), 4, A00(158, 13, 70), EnumC1391Zb.A03, true);
        A06 = new EnumC1393Zd(A00(0, 17, 42), 5, A00(97, 17, 110), EnumC1391Zb.A03, false);
        A05 = A02();
    }

    public EnumC1393Zd(String r3, int r4, String r5, EnumC1391Zb r6, boolean r7) {
        super(r3, r4);
        this.A01 = r5;
        this.A00 = r6;
        this.A02 = r7;
    }

    public static /* synthetic */ EnumC1393Zd[] A02() {
        return new EnumC1393Zd[]{A09, A08, A07, A0A, A0B, A06};
    }

    public final EnumC1391Zb A03() {
        return this.A00;
    }

    public final String A04() {
        return this.A01;
    }

    public final boolean A05() {
        return this.A02;
    }

    public static EnumC1393Zd valueOf(String r3) {
        return (EnumC1393Zd) Enum.valueOf(EnumC1393Zd.class, r3);
    }

    public static EnumC1393Zd[] values() {
        return (EnumC1393Zd[]) A05.clone();
    }
}
