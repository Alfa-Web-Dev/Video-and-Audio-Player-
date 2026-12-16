package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class AJ implements InterfaceC1394Ze {
    public static byte[] A05;
    public static String[] A06;
    public JSONObject A00;
    public JSONObject A01;
    public boolean A02;
    public final EnumC1393Zd A03;
    public final List<InterfaceC1392Zc> A04;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 27);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        if (A06[7].length() != 12) goto L5;
        A06[3] = "GbTE4j9vTw";
        A05 = new byte[]{58, 13, 22, 28, 20, 29, 88, 93, 11, 88, 28, 25, 12, 25, 88, 13, 8, 28, 25, 12, 29, 66, 114, 82, 82, 88, 28, 25, 12, 25, 88, 82, 82, 114, 93, 11, 114, 82, 82, 88, 30, 17, 22, 31, 29, 10, 8, 10, 17, 22, 12, 88, 82, 82, 114, 93, 11, 89, 110, 117, 127, 119, 126, 59, 115, 122, 104, 59, 117, 116, 59, 125, 114, 117, 124, 126, 105, 107, 105, 114, 117, 111, 32, 23, 12, 6, 14, 7, 66, 11, 17, 66, 12, 13, 22, 66, 16, 7, 3, 6, 27, 43, 46, 59, 46, 111, 114, 114, 111, 33, 58, 35, 35, 107, 100, 99, 106, 104, 127, 125, 127, 100, 99, 121, 45, 44, 48, 45, 99, 120, 97, 97, 125, 114, 117, 124, 126, 105, 107, 105, 114, 117, 111, 59, 38, 38, 59, 117, 110, 119, 119, 77, 86, 79, 79};
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A06 = new String[]{"yJwczGSbba5UrkwzZOW60Je1LUoZxQIl", "oZp", "SLRT1bjVboXCxkvYGWPu27FVIHxKKecJ", "WHpvXVjPup", "", "gRWAa43vtpEz38T6Kt4HiTmitjJp6SmI", "", "QpBNbg2dQWhW"};
        A01();
    }

    public AJ(EnumC1393Zd r3) {
        this.A03 = r3;
        this.A04 = new ArrayList();
        this.A02 = false;
    }

    private boolean A02(JSONObject r6, JSONObject r7) {
        if (r6 != null) goto L7;
        if (r7 != null) goto L7;
        return false;
    L7:
        if (r6 == null) goto L9;
        if (r7 == null) goto L9;
        boolean r3 = AbstractC1395Zf.A02(r6, r7);
        String[] r4 = A06;
        String r5 = r4[0];
        String r8 = r4[2];
        if (r5.charAt(8) != r8.charAt(8)) goto L13;
        String[] r9 = A06;
        r9[4] = "";
        r9[6] = "";
        return true ^ r3;
    L13:
        throw new RuntimeException();
    L9:
        return true;
    }

    public final synchronized boolean A03(JSONObject r11, JSONObject r12) {
        monitor-enter(this);
        if (r11 == null) goto L37;
        if (r12 == null) goto L6;
    L10:
        if (r12 == null) goto L14;
        if (this.A03.A05() == true) goto L14;
        throw new IllegalArgumentException(A00(Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, 19, 22));     // Catch: Throwable -> L38
    L14:
        if (A02(this.A01, r12) == false) goto L16;
    L17:
        this.A00 = r11;     // Catch: Throwable -> L38
        this.A01 = r12;     // Catch: Throwable -> L38
        this.A02 = true;     // Catch: Throwable -> L38
        Iterator<InterfaceC1392Zc> r3 = this.A04.iterator();     // Catch: Throwable -> L38
    L19:
        if (r3.hasNext() == false) goto L42;
        r3.next().A5I();     // Catch: Throwable -> L38
        goto L19
    L42:
        Locale r7 = Locale.US;     // Catch: JSONException -> L41 Throwable -> L38
        String r4 = A00(0, 57, 99);     // Catch: JSONException -> L41 Throwable -> L38
        EnumC1393Zd r6 = this.A03;     // Catch: JSONException -> L41 Throwable -> L38
        if (this.A00 != null) goto L29;
        String r5 = A00(151, 4, 56);     // Catch: JSONException -> L41 Throwable -> L38
    L25:
        if (this.A01 != null) goto L28;
        String r8 = A00(151, 4, 56);     // Catch: JSONException -> L41 Throwable -> L38
    L27:
        String.format(r7, r4, new Object[]{r6, r5, r8});     // Catch: JSONException -> L41 Throwable -> L38
        goto L30
    L28:
        r8 = this.A01.toString(2);     // Catch: JSONException -> L41 Throwable -> L38
        goto L27
    L29:
        r5 = this.A00.toString(2);     // Catch: JSONException -> L41 Throwable -> L38
    L30:
        monitor-exit(this);
        return true;
    L16:
        if (A02(this.A00, r11) == true) goto L17;
        monitor-exit(this);
        return false;
    L6:
        if (this.A03.A05() == false) goto L10;
        throw new IllegalArgumentException(A00(132, 19, 0));     // Catch: Throwable -> L38
    L37:
        throw new IllegalArgumentException(A00(101, 12, 84));     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1394Ze
    public final synchronized void A4R(InterfaceC1392Zc r3) {
        monitor-enter(this);
        this.A04.add(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1394Ze
    public final synchronized JSONObject A8J() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == null) goto L9;
        JSONObject r3 = this.A00;     // Catch: Throwable -> L10
        monitor-exit(this);
        return r3;
    L9:
        throw new IllegalStateException(A00(82, 19, Sdk.SDKError.Reason.TPAT_ERROR_VALUE));     // Catch: Throwable -> L10
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1394Ze
    public final synchronized JSONObject A8j() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.A03.A05() == false) goto L13;
        if (this.A01 == null) goto L11;
        JSONObject r3 = this.A01;     // Catch: Throwable -> L14
        monitor-exit(this);
        return r3;
    L11:
        throw new IllegalStateException(A00(82, 19, Sdk.SDKError.Reason.TPAT_ERROR_VALUE));     // Catch: Throwable -> L14
    L13:
        throw new IllegalStateException(A00(57, 25, 0));     // Catch: Throwable -> L14
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1394Ze
    public final EnumC1393Zd A8r() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1394Ze
    public final synchronized boolean ABM() {
        monitor-enter(this);
        boolean r3 = this.A02;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
