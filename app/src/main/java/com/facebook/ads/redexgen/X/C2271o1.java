package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.media3.muxer.WebmConstants;
import androidx.mediarouter.media.MediaRouter;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2271o1 {
    public static byte[] A04;
    public static String[] A05;
    public final EnumC2270o0 A00;
    public final Long A01;
    public final String A02;
    public final String A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public C2271o1(C2097lA r14, String r15, String r16, EnumC2267nx r17) throws C2265nu {
        String r9 = A01(270, 21, 101);
        String r8 = A01(291, 11, 100);
        String r7 = A01(WebmConstants.MkvEbmlElement.CUE_TRACK, 14, 65);
        String r10 = A01(310, 4, 74);
        String r5 = A01(302, 8, 85);
        if (TextUtils.isEmpty(r15) == false) goto L39;
        this.A00 = EnumC2270o0.A03;
        this.A01 = null;
        this.A03 = null;
        this.A02 = null;
        return;
    L39:
        JSONObject r3 = new JSONObject(r15);     // Catch: JSONException -> L36
        switch(EnumC2270o0.valueOf(r3.getString(r10).toUpperCase()).ordinal()) {
            case 0: goto L10;
            default: goto L9;
        };     // Catch: JSONException -> L36
    L10:
        this.A00 = EnumC2270o0.A02;     // Catch: JSONException -> L36
        this.A01 = Long.valueOf(r3.getString(A01(WebmConstants.MkvEbmlElement.CUE_CLUSTER_POSITION, 6, 45)));     // Catch: JSONException -> L36
        if (r3.has(r7) == false) goto L28;
        this.A02 = r3.getString(r7);     // Catch: JSONException -> L36
    L13:
        this.A03 = r3.getString(A01(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_PRESENTATION_DISPLAY_CHANGED, 9, 2));     // Catch: JSONException -> L36
        if (r3.getString(r8).equals(r14.A05().AA6()) == true) goto L20;
        if (ProcessUtils.isRemoteRenderingProcess() == true) goto L20;
        if (AbstractC2208my.A05(r3) == Boolean.TRUE) goto L20;
        throw new C2265nu(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, A01(0, 54, 78), new Object[]{this.A01, r3.getString(r8), r14.A05().AA6()}));     // Catch: JSONException -> L36
    L20:
        if (r3.getString(r9).equals(r16) == false) goto L33;
        HashSet r4 = new HashSet(Arrays.asList(new Integer[]{Integer.valueOf(EnumC2267nx.A0G.A04()), Integer.valueOf(EnumC2267nx.A0J.A04()), Integer.valueOf(EnumC2267nx.A0H.A04()), Integer.valueOf(EnumC2267nx.A0I.A04())}));     // Catch: JSONException -> L36
        if (r3.getInt(r5) != r17.A04()) goto L24;
        return;
    L24:
        if (r4.contains(Integer.valueOf(r3.getInt(r5))) == false) goto L30;
        if (r4.contains(Integer.valueOf(r17.A04())) == false) goto L30;
        return;
    L30:
        throw new C2265nu(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, A01(104, 48, 77), new Object[]{this.A01, Integer.valueOf(r3.getInt(r5)), r17}));     // Catch: JSONException -> L36
    L33:
        throw new C2265nu(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, A01(54, 50, 34), new Object[]{this.A01, r3.getString(r9), r16}));     // Catch: JSONException -> L36
    L28:
        this.A02 = null;     // Catch: JSONException -> L36
        goto L13
    L9:
        throw new C2265nu(AdErrorType.BID_PAYLOAD_ERROR, A01(Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, 28, 16) + r3.getString(r10));     // Catch: JSONException -> L36
    L36:
        e = move-exception;
        r14.A08().ABz(A01(WebmConstants.MkvEbmlElement.BLOCK_ADD_ID, 3, 37), AbstractC2128lf.A0P, new C2129lg(e));
        throw new C2265nu(AdErrorType.BID_PAYLOAD_ERROR, A01(152, 18, 27), e);
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 99);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A04 = new byte[]{-13, 26, 21, -47, -42, 21, -47, 23, 32, 35, -47, 4, -11, -4, -47, 39, 22, 35, 36, 26, 32, 31, -47, -42, 36, -47, 19, 22, 26, 31, 24, -47, 38, 36, 22, 21, -47, 32, 31, -47, 4, -11, -4, -47, 39, 22, 35, 36, 26, 32, 31, -47, -42, 36, -57, -18, -23, -91, -86, -23, -91, -21, -12, -9, -91, -11, -15, -26, -24, -22, -14, -22, -13, -7, -91, -86, -8, -91, -25, -22, -18, -13, -20, -91, -6, -8, -22, -23, -91, -12, -13, -91, -11, -15, -26, -24, -22, -14, -22, -13, -7, -91, -86, -8, -14, 25, 20, -48, -43, 20, -48, 22, 31, 34, -48, 36, 21, 29, 32, 28, 17, 36, 21, -48, -43, 35, -48, 18, 21, 25, 30, 23, -48, 37, 35, 21, 20, -48, 31, 30, -48, 36, 21, 29, 32, 28, 17, 36, 21, -48, -43, 35, -57, -20, -12, -33, -22, -25, -30, -98, -64, -25, -30, -50, -33, -9, -22, -19, -33, -30, 15, 32, 40, 43, 39, 28, 47, 32, -37, -32, 46, -37, 36, 46, -37, 41, 42, 47, -37, 49, 28, 39, 36, 31, -37, 29, 28, 41, 41, 32, 45, -37, 47, 32, 40, 43, 39, 28, 47, 32, -56, -31, -26, -24, -29, -29, -30, -27, -25, -40, -41, -109, -75, -36, -41, -61, -44, -20, -33, -30, -44, -41, -109, -25, -20, -29, -40, -109, -23, -8, -15, -14, -7, -12, -17, -7, -12, 6, 13, 8, 3, 24, 13, 17, 9, 3, 24, 19, 15, 9, 18, -55, -54, -37, -50, -56, -54, -60, -50, -55, 58, 45, 59, 55, 52, 62, 45, 44, 39, 56, 52, 41, 43, 45, 53, 45, 54, 60, 39, 49, 44, 58, 43, 50, 38, 61, 44, 57, 58, 48, 54, 53, 44, 29, 37, 40, 36, 25, 44, 29, 33, 38, 29, 18};
    }

    static {
        A05 = new String[]{"YPLhW1YthHwH", "C5pYKBzTNFhaTyoOn8CLtRZjld8VucJT", "nwsPGMG6WiL6DBh0FHrHZ0R5IXcuLobJ", "gK87iCVuQY9qRaZHEz4I1", "yLpaI56t1HZbTv34O8DVm8KvrNdbdGTz", "u7C3r8DCX9eoMUGzC5EwjUGrObNKQaYD", "hw4dG9XbulEGH2HnH1CXedNx1Lx9pLFE", "teiwDyYVI0VIQpP4hHHpy5xIPHWhYAA5"};
        A02();
    }

    public C2271o1() {
        this.A00 = EnumC2270o0.A03;
        this.A01 = null;
        this.A03 = null;
        this.A02 = null;
    }

    public static EnumC2267nx A00(String r4) throws C2265nu {
        return EnumC2267nx.A00(new JSONObject(r4).getInt(A01(302, 8, 85)));
    L4:
        e = move-exception;
        throw new C2265nu(AdErrorType.BID_PAYLOAD_ERROR, A01(152, 18, 27), e);
    }

    public static void A03(EnumC2267nx r6) throws C2265nu {
        if (EnumC2267nx.A0F.equals(r6) == false) goto L5;
        return;
    L5:
        if (EnumC2267nx.A0D.equals(r6) == false) goto L7;
        return;
    L7:
        if (EnumC2267nx.A0E.equals(r6) == false) goto L9;
        return;
    L9:
        if (EnumC2267nx.A0C.equals(r6) == false) goto L12;
        return;
    L12:
        throw new C2265nu(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, A01(170, 40, 88), new Object[]{Integer.valueOf(r6.A04())}));
    }

    public final String A04() {
        if (this.A01 != null) goto L6;
        return null;
    L6:
        String r3 = this.A01.toString();
        if (A05[5].charAt(0) == 'P') goto L11;
        A05[2] = "nWWGWN2JOSzWcz2EKeaa2WFuGi6FMoRa";
        return r3;
    L11:
        throw new RuntimeException();
    }

    public final String A05() {
        return this.A02;
    }

    public final boolean A06() {
        if (this.A00 == EnumC2270o0.A03) goto L6;
        return true;
    L6:
        return false;
    }
}
