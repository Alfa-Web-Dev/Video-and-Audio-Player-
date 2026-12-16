package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import es.dmoral.toasty.BuildConfig;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final enum X3 extends Enum<X3> {
    public static byte[] A00;
    public static final /* synthetic */ InterfaceC05640p A01 = null;
    public static final /* synthetic */ X3[] A02 = null;
    public static final X3 A03 = null;
    public static final X3 A04 = null;
    public static final X3 A05 = null;
    public static final X3 A06 = null;
    public static final X3 A07 = null;
    public static final X3 A08 = null;
    public static final X3 A09 = null;
    public static final X3 A0A = null;
    public static final X3 A0B = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 40);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-123, -103, -120, -115, -109, -93, -104, -106, -123, -121, -113, -93, -108, -109, -109, -112, -93, -105, -115, -98, -119, -93, -108, -119, -106, -93, -121, -109, -110, -118, -115, -117, -36, -17, -32, -32, -33, -20, -7, -16, -33, -20, -13, -7, -26, -37, -18, -33, -7, -18, -30, -20, -33, -19, -30, -23, -26, -34, -7, -17, -19, -113, -94, -103, -102, -106, -117, -93, -113, -100, -87, -98, -110, -100, -113, -117, -114, -87, -102, -103, -106, -106, -109, -104, -111, -87, -109, -104, -98, -113, -100, -96, -117, -106, -87, -105, -99, 117, 105, -128, 113, 117, 125, 117, -121, 106, 125, 110, 110, 109, 122, -121, 105, 112, 109, 105, 108, -121, 120, 109, 122, 113, 119, 108, 123, -41, -53, -30, -23, -53, -33, -50, -45, -39, -23, -34, -36, -53, -51, -43, -23, -38, -39, -39, -42, -23, -35, -45, -28, -49, -21, -33, -23, -36, -40, -37, -10, -22, -29, -36, -36, -25, -10, -21, -32, -28, -36, -10, -28, -22, -10, -35, -26, -23, -10, -37, -36, -38, -26, -37, -36, -23, -10, -32, -27, -32, -21, -10, -35, -40, -32, -29, -20, -23, -36, -88, -101, -106, -105, -95, -79, -104, -92, -109, -97, -105, -79, -94, -92, -95, -107, -105, -91, -91, -95, -92, -79, -92, -105, -98, -105, -109, -91, -105, -79, -104, -92, -109, -97, -105, -79, -98, -95, -87, -105, -92, -79, -90, -102, -92, -105, -91, -102, -95, -98, -106, -95, -108, -113, -112, -102, -86, -111, -99, -116, -104, -112, -86, -101, -99, -102, -114, -112, -98, -98, -102, -99, -86, -99, -112, -105, -112, -116, -98, -112, -86, -111, -99, -116, -104, -112, -86, -96, -101, -101, -112, -99, -86, -97, -109, -99, -112, -98, -109, -102, -105, -113, -60, -73, -78, -77, -67, -51, -59, -73, -78, -62, -74, -51, -62, -67, -51, -77, -68, -81, -80, -70, -77, -51, -63, -64, -51, -77, -76, -76, -77, -79, -62, -63};
    }

    public static final /* synthetic */ X3[] A02() {
        return new X3[]{A0A, A09, A05, A0B, A08, A06, A04, A03, A07};
    }

    public static X3 valueOf(String r3) {
        return (X3) Enum.valueOf(X3.class, r3);
    }

    public static X3[] values() {
        return (X3[]) A02.clone();
    }

    static {
        A01();
        A0A = new X3(A00(246, 51, 35), 0);
        A09 = new X3(A00(195, 51, 42), 1);
        A05 = new X3(A00(61, 36, 34), 2);
        A0B = new X3(A00(297, 32, 70), 3);
        A08 = new X3(A00(BuildConfig.VERSION_CODE, 45, 111), 4);
        A06 = new X3(A00(97, 28, 0), 5);
        A04 = new X3(A00(32, 29, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE), 6);
        A03 = new X3(A00(0, 32, 28), 7);
        A07 = new X3(A00(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 25, 98), 8);
        A02 = A02();
        A01 = C1p.A01(A02);
    }

    public X3(String r3, int r4) {
        super(r3, r4);
    }
}
