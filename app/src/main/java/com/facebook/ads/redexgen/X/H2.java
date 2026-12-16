package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class H2 implements InterfaceC2178mU {
    public static byte[] A03;
    public static final String A04 = null;
    public final C0951Hb A00;
    public final InterfaceC2191mh<C2223nD> A01;
    public final InterfaceC2191mh<C2223nD> A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 70);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A03 = new byte[]{102, 100, 43, 34, 100, 48, 61, 52, 33, 126, 100, 24, 61, 28, 47, 60, 55, 45, 10, 45, 54, 43, 56, 62, 60, 11, 60, 58, 54, 43, 61, 29, 56, 45, 56, 59, 56, 42, 60, 105, 72, 65, 72, 89, 72, 73, 13, 72, 91, 72, 67, 89, 23, 13, 15, 66, 101, 109, 104, 97, 96, 36, 112, 107, 36, 103, 104, 97, 101, 118, 36, 97, 114, 97, 106, 112, 119, 36, 119, 112, 107, 118, 101, 99, 97, 97, 70, 78, 75, 66, 67, 7, 83, 72, 7, 67, 66, 84, 66, 85, 78, 70, 75, 78, 93, 66, 7, 70, 73, 7, 66, 81, 66, 73, 83, 7, 65, 85, 72, 74, 7, 67, 70, 83, 70, 69, 70, 84, 66, 7, 107, 76, 68, 65, 72, 73, 13, 89, 66, 13, 64, 66, 91, 72, 13, 72, 91, 72, 67, 89, 94, 13, 75, 95, 66, 64, 13, 68, 67, 0, 75, 65, 68, 74, 69, 89, 13, 94, 89, 66, 95, 76, 74, 72, 13, 79, 76, 78, 70, 13, 89, 66, 13, 72, 91, 72, 67, 89, 94, 13, 73, 76, 89, 76, 79, 76, 94, 72, 118, 81, 89, 92, 85, 84, 16, 68, 95, 16, 64, 81, 66, 67, 85, 16, 81, 94, 16, 85, 70, 85, 94, 68, 16, 86, 66, 95, 93, 16, 89, 94, 29, 86, 92, 89, 87, 88, 68, 16, 67, 68, 95, 66, 81, 87, 85, 123, 92, 84, 81, 88, 89, 29, 73, 82, 29, 79, 88, 92, 89, 29, 73, 85, 88, 29, 83, 72, 80, 95, 88, 79, 29, 82, 91, 29, 88, 75, 88, 83, 73, 78, 29, 91, 79, 82, 80, 29, 89, 92, 73, 92, 95, 92, 78, 88, 12, 43, 35, 38, 47, 46, 106, 62, 37, 106, 57, 47, 56, 35, 43, 38, 35, 48, 47, 106, 43, 46, 106, 47, 60, 47, 36, 62, 105, 78, 70, 76, 73, 71, 72, 84, 13, 97, 68, 101, 86, 69, 78, 84, 115, 84, 79, 82, 65, 71, 69, 114, 69, 67, 79, 82, 68, 100, 65, 84, 65, 66, 65, 83, 69, 56, 15, 9, 5, 24, 14, 74, 14, 11, 30, 11, 8, 11, 25, 15, 74, 12, 11, 3, 6, 31, 24, 15, 74, 5, 9, 9, 31, 24, 24, 15, 14, 74, 29, 2, 15, 4, 74, 24, 15, 11, 14, 3, 4, 13, 74, 15, 28, 15, 4, 30, 25, 68, 61, 40, 40, 57, 49, 44, 40, 28, 25, 12, 25, 47, 34, 95, 72, 78, 66, 95, 73, 114, 73, 76, 89, 76, 79, 76, 94, 72, 65, 87, 65, 65, 91, 93, 92, 109, 91, 86, 46, 56, 46, 46, 52, 50, 51, 2, 41, 52, 48, 56, 100, 121, 125, 117, 49, 42, 46, 32, 43, 88, 85, 92, 73, 12, 23, 18, 23, 22, 14, 23};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final int A0B(int r13, Set<String> r14, Set<String> r15) {
        String r7 = A00(412, 7, 26);
        int r11 = 0;
        int[] r3 = new int[30];
        byte[] r4 = new byte[30000];
        LinkedList r5 = new LinkedList();
        r5.add(this.A02.A75(r4, r3));     // Catch: C2200mq -> L49
        List<JSONObject> r6 = A01(new LinkedList(), r4, r3);     // Catch: C2200mq -> L49
    L5:
        if (((InterfaceC2190mg) r5.getLast()).ADF() == false) goto L7;
        Arrays.fill(r3, 0);     // Catch: C2200mq -> L49
        r5.add(this.A02.A75(r4, r3));     // Catch: C2200mq -> L49
        r6 = A01(r6, r4, r3);     // Catch: C2200mq -> L49
        goto L5
    L7:
        Iterator<JSONObject> r10 = r6.iterator();     // Catch: C2200mq -> L49
    L8:
        if (r10.hasNext() == false) goto L39;
        JSONObject r8 = r10.next();     // Catch: C2200mq -> L49
        String r9 = r8.getString(A00(423, 2, 0));     // Catch: JSONException -> L32 C2200mq -> L49
    L51:
        e = e;
    L53:
        if (this.A00.A05().AB6() == false) goto L55;
        Log.e(A04, A00(130, 68, 107), e);
    L55:
        A05(AbstractC2128lf.A2L, e);
    L56:
        return r11;
    L30:
        e = e;
    L61:
    L47:
        e = e;
        goto L53
    L34:
        if (this.A00.A05().AB6() == false) goto L36;
        Log.e(A04, A00(198, 47, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), e);     // Catch: C2200mq -> L47
    L36:
        A05(AbstractC2128lf.A2P, e);     // Catch: C2200mq -> L47
        goto L8
    L13:
        if (r14.contains(r9) == true) goto L14;
        if (r15.contains(r9) == false) goto L8;
        if (this.A00.A05().AB6() == false) goto L27;
        String r12 = A00(39, 16, 107) + r9 + A00(0, 11, 2) + r8.optString(A00(471, 4, 106), A00(475, 7, 63));     // Catch: JSONException -> L28 C2200mq -> L47
    L27:
        r10.remove();     // Catch: JSONException -> L28 C2200mq -> L47
    L28:
        e = e;
        goto L61
    L14:
        int r16 = r8.getInt(r7) + 1;     // Catch: JSONException -> L30 C2200mq -> L51
        if (r16 < r13) goto L67;
        r11 = r11 + 1;     // Catch: JSONException -> L30 C2200mq -> L51
    L19:
        r10.remove();     // Catch: JSONException -> L20 C2200mq -> L37
        goto L8
    L67:
        r8.put(r7, r16);     // Catch: JSONException -> L20 C2200mq -> L37
        this.A01.ALb(A09(r8));     // Catch: JSONException -> L20 C2200mq -> L37
    L37:
        e = e;
    L20:
        e = e;
    L32:
        e = e;
        goto L61
    L39:
        Iterator<JSONObject> r17 = r6.iterator();     // Catch: C2200mq -> L47
    L41:
        if (r17.hasNext() == false) goto L43;
        this.A02.ALb(A09(r17.next()));     // Catch: C2200mq -> L47
        goto L41
    L43:
        Iterator r18 = r5.iterator();     // Catch: C2200mq -> L47
    L44:
        if (r18.hasNext() == false) goto L56;
        ((InterfaceC2190mg) r18.next()).A6O();     // Catch: C2200mq -> L47
    L49:
        e = e;
        goto L53
    }

    static {
        A03();
        A04 = H2.class.getSimpleName();
    }

    public H2(C0951Hb r4) throws IOException {
        this.A00 = r4;
        this.A01 = new C0949Gz(C2188me.A00(A00(11, 28, 31), r4), new H4(this));
        this.A02 = new C0949Gz(C2188me.A00(A00(322, 37, 102), r4), new H3(this));
    }

    private List<JSONObject> A01(List<JSONObject> r10, byte[] r11, int[] r12) {
        int r8 = 0;
        int r7 = r12.length;
        int r6 = 0;
    L3:
        if (r6 >= r7) goto L6;
        int r5 = r12[r6];
        if (r5 == 0) goto L6;
        r10.add(A02(r11, r8, r5));     // Catch: JSONException -> L8
    L13:
        r8 = r8 + r5;
        r6 = r6 + 1;
    L8:
        jsone = move-exception;
        if (this.A00.A05().AB6() == false) goto L12;
        Log.e(A04, A00(85, 45, 97), jsone);
    L12:
        int start = AbstractC2128lf.A2P;
        A05(start, jsone);
    L6:
        return r10;
    }

    public static JSONObject A02(byte[] r3, int r4, int r5) throws JSONException {
        return new JSONObject(new String(Arrays.copyOfRange(r3, r4, r4 + r5)));
    }

    private void A04(int r6, String r7) {
        C2129lg r4 = new C2129lg(r7);
        r4.A05(1);
        this.A00.A08().AC0(A00(TypedValues.CycleType.TYPE_WAVE_PHASE, 15, 107), r6, r4);
    }

    private void A05(int r6, Throwable r7) {
        InterfaceC2127le r4 = this.A00.A08();
        C2129lg r3 = new C2129lg(r7);
        r4.ABz(A00(TypedValues.CycleType.TYPE_WAVE_PHASE, 15, 107), r6, r3);
    }

    public static /* synthetic */ void A06(H2 r3, int r4, String r5) {
        r3.A04(r4, r5);
    }

    public static byte[] A07(C2097lA r6, String r7, C2223nD r8) {
        JSONObject r4 = new JSONObject();
        r4.put(A00(423, 2, 0), r7);     // Catch: JSONException -> L4
        r4.put(A00(466, 5, 3), r8.A08());     // Catch: JSONException -> L4
        r4.put(A00(471, 4, 106), r8.A06().toString());     // Catch: JSONException -> L4
        r4.put(A00(462, 4, 86), C2418qS.A03(r8.A04()));     // Catch: JSONException -> L4
        r4.put(A00(450, 12, 27), C2418qS.A03(r8.A03()));     // Catch: JSONException -> L4
        r4.put(A00(440, 10, 116), r8.A07());     // Catch: JSONException -> L4
        r4.put(A00(419, 4, 62), new JSONObject(r8.A09()));     // Catch: JSONException -> L4
        r4.put(A00(412, 7, 26), 0);     // Catch: JSONException -> L4
    L9:
        return r4.toString().getBytes();
    L4:
        e = move-exception;
        if (r6.A05().AB6() == false) goto L9;
        Log.e(A04, A00(294, 28, 12), e);
        goto L9
    }

    public static /* synthetic */ byte[] A08(C2097lA r3, String r4, C2223nD r5) {
        return A07(r3, r4, r5);
    }

    public static byte[] A09(JSONObject r3) {
        return r3.toString().getBytes();
    }

    public final int A0A() {
        return this.A01.A9V();
    L4:
        e = move-exception;
        if (this.A00.A05().AB6() == false) goto L12;
        Log.e(A04, A00(245, 49, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE), e);
        return 0;
    L12:
        return 0;
    }

    public final List<JSONObject> A0C(int r8) {
        int totalFetched = 0;
        if (r8 != (-1)) goto L5;
        totalFetched = 1;
        r8 = 30;
    L5:
        int[] eventSizes = new int[r8];
        byte[] r4 = new byte[r8 * 1000];
        List<JSONObject> r5 = new LinkedList();
        LinkedList r3 = new LinkedList();
        InterfaceC2190mg r6 = this.A01.A75(r4, eventSizes);     // Catch: C2200mq -> L23
        r3.add(r6);     // Catch: C2200mq -> L23
        int r7 = r6.A76();     // Catch: C2200mq -> L23
        r5 = A01(r5, r4, eventSizes);     // Catch: C2200mq -> L23
    L7:
        boolean noLimit = r6.ADF();     // Catch: C2200mq -> L23
        if (noLimit == false) goto L15;
        if (r7 < r8) goto L11;
        if (totalFetched == 0) goto L15;
    L11:
        if (totalFetched == 0) goto L13;
        Arrays.fill(eventSizes, 0);     // Catch: C2200mq -> L23
    L14:
        r6 = this.A01.A75(r4, eventSizes);     // Catch: C2200mq -> L23
        r3.add(r6);     // Catch: C2200mq -> L23
        r5 = A01(r5, r4, eventSizes);     // Catch: C2200mq -> L23
        goto L7
    L13:
        eventSizes = new int[r8 - r7];     // Catch: C2200mq -> L23
    L15:
        Iterator<JSONObject> r9 = r5.iterator();     // Catch: C2200mq -> L23
    L16:
        boolean noLimit2 = r9.hasNext();     // Catch: C2200mq -> L23
        if (noLimit2 == false) goto L19;
        JSONObject r10 = r9.next();     // Catch: C2200mq -> L23
        this.A02.ALb(A09(r10));     // Catch: C2200mq -> L23
        goto L16
    L19:
        Iterator r11 = r3.iterator();     // Catch: C2200mq -> L23
    L20:
        boolean noLimit3 = r11.hasNext();     // Catch: C2200mq -> L23
        if (noLimit3 == false) goto L28;
        ((InterfaceC2190mg) r11.next()).A6O();     // Catch: C2200mq -> L23
    L28:
        return r5;
    L23:
        e = move-exception;
        boolean noLimit4 = this.A00.A05().AB6();
        if (noLimit4 == false) goto L27;
        Log.e(A04, A00(359, 53, 44), e);
    L27:
        A05(AbstractC2128lf.A2M, e);
        goto L28
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2178mU
    public final void A5a() {
        this.A01.clear();     // Catch: C2200mq -> L3
        this.A02.clear();     // Catch: C2200mq -> L3
        return;
    L3:
        e = move-exception;
        if (this.A00.A05().AB6() == false) goto L7;
        Log.e(A04, A00(55, 30, 66), e);
    L7:
        A05(AbstractC2128lf.A2J, e);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.mR != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC2178mU
    public final void AMR(C2223nD r4, AbstractC2175mR<String> r5) {
        new C2181mX(r4, r5, this.A01, this.A00).A06(ExecutorC2433qh.A07);
    }
}
