package com.facebook.ads.redexgen.X;

import androidx.media3.extractor.ts.TsExtractor;
import com.facebook.ads.sync.SyncModifiableBundle;
import com.vungle.ads.internal.protos.Sdk;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4n, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C06434n implements AG, ZY {
    public static byte[] A0A;
    public static String[] A0B;
    public final C2097lA A00;
    public final InterfaceC2114lR A01;
    public final InterfaceC1503bQ A02;
    public final ZO A03;
    public final YU A04;
    public final YT A05;
    public final String A06;
    public final List<YO> A07;
    public final Map<EnumC1393Zd, AbstractC06484s> A08;
    public final Map<EnumC1393Zd, AJ> A09;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0A, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 17);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 13 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A04() throws Throwable {
        HashMap r9 = new HashMap();
        HashMap r6 = new HashMap();
        HashMap r5 = new HashMap();
        HashMap r3 = new HashMap();
        monitor-enter(this);
        Iterator<AJ> r4 = this.A09.values().iterator();     // Catch: Throwable -> L45
    L6:
        if (r4.hasNext() == false) goto L11;
        AJ r7 = r4.next();     // Catch: Throwable -> L45
        if (r7.ABM() == true) goto L9;
        r9.put(r7, YM.A03);     // Catch: Throwable -> L45
        goto L6
    L9:
        r9.put(r7, YM.A04);     // Catch: Throwable -> L45
        goto L6
    L11:
        new AtomicReference();     // Catch: Throwable -> L45
        new AtomicReference();     // Catch: Throwable -> L45
        Iterator<AbstractC06484s> r8 = this.A08.values().iterator();     // Catch: Throwable -> L45
    L13:
        if (r8.hasNext() == false) goto L18;
        r8.next();     // Catch: Throwable -> L45
        InterfaceC1394Ze r10 = null;
        if (r10.ABM() == false) goto L13;
        throw new NullPointerException(A01(349, 20, 91));     // Catch: Throwable -> L45
    L18:
        Iterator<YO> r11 = this.A07.iterator();     // Catch: Throwable -> L45
        if (r11.hasNext() == false) goto L22;
        r11.next();     // Catch: Throwable -> L45
        throw new NullPointerException(A01(424, 22, 50));     // Catch: Throwable -> L45
    L22:
        monitor-exit(this);     // Catch: Throwable -> L45
        CountDownLatch r12 = new CountDownLatch(1);
        AtomicReference r13 = new AtomicReference();
        AtomicReference r14 = new AtomicReference();
        JSONObject r15 = A03(r9, r6, r5, r3);
        String.format(Locale.US, A01(TsExtractor.TS_PACKET_SIZE, 33, 55), new Object[]{this.A06, r15.toString(2)});
        this.A02.AIC(this.A06, (A01(Sdk.SDKError.Reason.EMBEDDED_BROWSER_STORE_PRESENTATION_FAILED_VALUE, 8, 88) + URLEncoder.encode(r15.toString())).getBytes(), new AE(this, r13, r14, r12));
    L25:
        if (r12.getCount() <= 0) goto L27;
        r12.await();     // Catch: InterruptedException -> L48
        goto L25
    L27:
        monitor-enter(this);
    L42:
        th = move-exception;
        throw th;
    L29:
        if (r14.get() != null) goto L41;
        Set<YP> r16 = A02((JSONObject) r13.get());     // Catch: Throwable -> L42
        HashMap r17 = new HashMap();     // Catch: Throwable -> L42
        HashMap r18 = new HashMap();     // Catch: Throwable -> L42
        Iterator<YP> r19 = r16.iterator();     // Catch: Throwable -> L42
    L32:
        if (r19.hasNext() == false) goto L34;
        r19.next().A4e(r17, r18);     // Catch: Throwable -> L42
        goto L32
    L34:
        this.A03.A7B(A00((JSONObject) r13.get()));     // Catch: Throwable -> L42
        Iterator<YO> r20 = this.A07.iterator();     // Catch: Throwable -> L42
        if (r20.hasNext() == false) goto L38;
        r20.next();     // Catch: Throwable -> L42
        throw new NullPointerException(A01(401, 23, 80));     // Catch: Throwable -> L42
    L38:
        monitor-exit(this);     // Catch: Throwable -> L42
        return;
    L41:
        throw ((Throwable) r14.get());     // Catch: Throwable -> L42
    L45:
        th = move-exception;
        throw th;
    }

    public static void A05() {
        A0A = new byte[]{101, -82, -72, 101, -73, -86, -72, -71, -73, -82, -88, -71, -86, -87, 115, 101, -104, -80, -82, -75, -75, -82, -77, -84, 101, -72, -66, -77, -88, -48, -1, -1, -81, -8, -3, -81, -15, -16, -14, -6, -10, 1, -2, 4, -3, -13, -67, -54, -24, -11, -11, -10, -5, -89, -22, -7, -20, -24, -5, -20, -89, -6, -20, -7, -3, -20, -7, -89, -23, -4, -11, -21, -13, -20, -89, -2, -16, -5, -17, -89, -11, -10, -11, -76, -6, -20, -7, -3, -20, -7, -89, -10, -2, -11, -20, -21, -89, -23, -4, -11, -21, -13, -20, -89, -48, -53, -85, -56, -37, -56, -121, -41, -39, -42, -54, -52, -38, -38, -48, -43, -50, -121, -42, -41, -37, -48, -42, -43, -121, -49, -12, -4, -25, -14, -17, -22, -90, -8, -21, -20, -8, -21, -7, -18, -90, -6, -17, -13, -21, -64, -90, -85, -22, -79, -56, -38, -125, -42, -56, -43, -39, -56, -43, -112, -46, -38, -47, -56, -57, -125, -59, -40, -47, -57, -49, -56, -125, -58, -43, -56, -60, -41, -56, -57, -99, -125, -120, -42, -101, -63, -74, -85, -80, -70, -73, -74, -79, -62, -87, -68, -79, -73, -74, 104, -70, -83, -71, -67, -83, -69, -68, 104, -68, -73, 104, 109, -69, -126, 82, 109, -69, -88, -50, -61, -72, -67, -57, -60, -61, -66, -49, -74, -55, -66, -60, -61, 117, -57, -70, -56, -59, -60, -61, -56, -70, -113, 95, 122, -56, 114, -104, -115, -126, -121, -111, -114, -115, -120, -103, -128, -109, -120, -114, -115, 63, -111, -108, -115, 63, -123, -128, -120, -117, -124, -125, 90, 63, -123, -114, -111, -126, -120, -115, -122, 63, -120, -115, 63, 68, -125, 63, -110, -124, -126, -114, -115, -125, -110, -103, -84, -91, -101, -93, -100, -86, -107, -95, -96, -90, -105, -86, -90, -122, -125, -106, -125, -89, -86, -81, -88, -90, -77, -79, -77, -86, -81, -75, -39, -54, -30, -43, -40, -54, -51, -90, -45, -58, -57, -45, -58, -44, -55, -40, -53, -41, -37, -53, -39, -38, -34, -47, -35, -31, -43, -34, -47, -33, -65, -27, -38, -49, -83, -38, -48, -66, -47, -33, -47, -32, -60, -73, -59, -62, -63, -64, -59, -73, -19, -33, -20, -16, -33, -20, -55, -15, -24, -33, -34, -68, -17, -24, -34, -26, -33, -67, -20, -33, -37, -18, -33, -34, -44, -38, -49, -60, -55, -45, -48, -49, -54, -37, -62, -43, -54, -48, -49, -89, -54, -49, -54, -44, -55, -58, -59, -74, -68, -79, -90, -85, -75, -78, -79, -84, -67, -92, -73, -84, -78, -79, -106, -73, -92, -75, -73, -88, -89, -53, -72, -55, -66, -68, -53, -74, -55, -68, -67, -55, -68, -54, -65, -74, -54};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private synchronized void A08(Throwable r4) {
        monitor-enter(this);
        Iterator<YO> r3 = this.A07.iterator();     // Catch: Throwable -> L9
        if (r3.hasNext() == false) goto L7;
        r3.next();     // Catch: Throwable -> L9
        new HashMap();     // Catch: Throwable -> L9
        new HashMap();     // Catch: Throwable -> L9
        throw new NullPointerException(A01(401, 23, 80));     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.AG
    public final synchronized InterfaceC1394Ze A63(EnumC1393Zd r6) {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L4:
        if (r6.A03() != EnumC1391Zb.A03) goto L18;
        if (this.A09.containsKey(r6) == false) goto L10;
        AJ r3 = this.A09.get(r6);     // Catch: Throwable -> L19
        monitor-exit(this);
        return r3;
    L10:
        AJ r4 = new AJ(r6);     // Catch: Throwable -> L19
        this.A09.put(r6, r4);     // Catch: Throwable -> L19
        Iterator<YO> r5 = this.A07.iterator();     // Catch: Throwable -> L19
        if (r5.hasNext() == false) goto L14;
        r5.next();     // Catch: Throwable -> L19
        throw new NullPointerException(A01(377, 24, 105));     // Catch: Throwable -> L19
    L14:
        String.format(Locale.US, A01(153, 35, 82), new Object[]{r6});     // Catch: Throwable -> L19
        monitor-exit(this);
        return r4;
    L18:
        throw new IllegalArgumentException(A01(47, 59, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE));     // Catch: Throwable -> L19
    }

    static {
        A0B = new String[]{"5Oiv1GLvIq7zEHzIHOTPzi3kaYzi9CKu", "OYJ8Vha7o3AKqeq5fQgjy4YAYzCEKBrH", "4fHxCa0vWIAizdOtLSYViH6HX8wZM136", "7SeobKfCaIBp1RCtBr0PVzHsRPnznuT1", "fOxTiSwrZex6", "3vZIMeafrjOpHP1eiyT8MHuy7IIJRNdQ", "XI5vdZH0G6FndxBvW8fNBqRq2FpLqBJ1", "pJZH6qXQIaEu24ksEJ9XliOUqsc1pAkZ"};
        A05();
    }

    public C06434n(C2097lA r3, InterfaceC2114lR r4, InterfaceC1503bQ r5, String r6, YT r7, YU r8, ZZ r9) {
        this.A00 = r3;
        this.A01 = r4;
        this.A02 = r5;
        this.A06 = r6;
        this.A05 = r7;
        this.A04 = r8;
        this.A09 = new HashMap();
        this.A08 = new HashMap();
        this.A07 = new ArrayList();
        this.A03 = r9.A5n(this);
    }

    public static int A00(JSONObject r4) throws JSONException {
        int time = r4.getJSONObject(A01(335, 7, 80)).getInt(A01(446, 16, 70));
        if (time <= 0) goto L6;
        return time;
    L6:
        throw new JSONException(String.format(Locale.US, A01(129, 24, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE), new Object[]{Integer.valueOf(time)}));
    }

    private Set<YP> A02(JSONObject r11) throws JSONException {
        HashSet r5 = new HashSet();
        JSONObject r4 = r11.getJSONObject(A01(369, 8, 65));
        JSONObject r8 = r11.getJSONObject(A01(298, 7, 38));
        Iterator<AJ> r9 = this.A09.values().iterator();
    L4:
        if (r9.hasNext() == false) goto L11;
        final AJ r7 = r9.next();
        YL r3 = YL.A00(r4.getString(r7.A8r().A04()));
        switch(YQ.A01[r3.ordinal()]) {
            case 1: goto L10;
            case 2: goto L9;
            default: goto L8;
        };
    L8:
        throw new AssertionError();
    L10:
        final JSONObject data = r8.getJSONObject(r7.A8r().A04()).getJSONObject(A01(312, 4, 17));
        final JSONObject responseObject = r8.getJSONObject(r7.A8r().A04()).optJSONObject(A01(316, 11, 48));
        r5.add(new C06464q(r7, data, responseObject));
        goto L4
    L9:
        r5.add(new C06454p(r7));
        goto L4
    L11:
        Iterator<AbstractC06484s> r6 = this.A08.values().iterator();
    L13:
        if (r6.hasNext() == false) goto L20;
        r6.next();
        final AbstractC06484s r10 = null;
        EnumC1374Yk r12 = EnumC1374Yk.A00(r4.getString(r10.A8r().A04()));
        switch(YQ.A00[r12.ordinal()]) {
            case 1: goto L19;
            case 2: goto L18;
            default: goto L17;
        };
    L17:
        throw new AssertionError();
    L19:
        r5.add(new C06474r(r10));
        goto L13
    L18:
        r5.add(new C06444o(r10));
        goto L13
    L20:
        return r5;
    }

    private JSONObject A03(Map<InterfaceC1394Ze, YM> r10, Map<SyncModifiableBundle, EnumC1376Ym> r11, Map<SyncModifiableBundle, JSONObject> clientBundleData, Map<SyncModifiableBundle, JSONObject> clientBundleFingerprint) throws JSONException {
        JSONObject r6 = new JSONObject();
        Iterator<Map.Entry<InterfaceC1394Ze, YM>> r3 = r10.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry<InterfaceC1394Ze, YM> r4 = r3.next();
        r6.put(r4.getKey().A8r().A04(), r4.getValue().A03());
        goto L4
    L6:
        Iterator<Map.Entry<SyncModifiableBundle, EnumC1376Ym>> r5 = r11.entrySet().iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        Map.Entry<SyncModifiableBundle, EnumC1376Ym> r7 = r5.next();
        r7.getKey();
        InterfaceC1394Ze r8 = null;
        r6.put(r8.A8r().A04(), r7.getValue().A03());
        goto L8
    L10:
        JSONObject r9 = new JSONObject();
        Iterator<Map.Entry<InterfaceC1394Ze, YM>> r12 = r10.entrySet().iterator();
    L11:
        boolean r13 = r12.hasNext();
        String r14 = A01(316, 11, 48);
        if (r13 == false) goto L20;
        Map.Entry<InterfaceC1394Ze, YM> r15 = r12.next();
        if (r15.getValue() != YM.A04) goto L11;
        JSONObject bundles = new JSONObject();
        InterfaceC1394Ze r16 = r15.getKey();
        r9.put(r16.A8r().A04(), bundles);
        if (r15.getKey().A8r().A05() == false) goto L19;
        JSONObject request = r16.A8j();
        bundles.put(r14, request);
    L18:
        r9.put(r16.A8r().A04(), bundles);
        goto L11
    L19:
        bundles.put(r14, JSONObject.NULL);
        goto L18
    L20:
        Iterator<Map.Entry<SyncModifiableBundle, EnumC1376Ym>> r17 = r11.entrySet().iterator();
    L22:
        if (r17.hasNext() == false) goto L31;
        Map.Entry<SyncModifiableBundle, EnumC1376Ym> r18 = r17.next();
        JSONObject updateData = new JSONObject();
        InterfaceC1394Ze r19 = r18.getKey();
        JSONObject request2 = clientBundleFingerprint.get(r18.getKey());
        updateData.put(r14, request2);
        if (r18.getValue() == EnumC1376Ym.A05) goto L25;
        String r20 = r19.A8r().A04();
        String[] r21 = A0B;
        String r22 = r21[1];
        String r23 = r21[6];
        if (r22.charAt(20) == r23.charAt(20)) goto L30;
        A0B[5] = "j6hI8A69HBwx3QyEu85lNgwu8aXeWQ7U";
        r9.put(r20, updateData);
        goto L22
    L30:
        throw new RuntimeException();
    L25:
        String r24 = A01(312, 4, 17);
        JSONObject request3 = clientBundleData.get(r19);
        updateData.put(r24, request3);
        r9.put(r19.A8r().A04(), updateData);
        goto L22
    L31:
        JSONObject bundleData = new JSONObject();
        Iterator<Map.Entry<String, String>> r25 = this.A05.A8a().entrySet().iterator();
    L33:
        if (r25.hasNext() == false) goto L37;
        Map.Entry<String, String> r26 = r25.next();
        if (r26.getValue() == null) goto L33;
        bundleData.put(r26.getKey(), r26.getValue());
        goto L33
    L37:
        JSONObject r27 = new JSONObject();
        r27.put(A01(342, 7, 85), r6);
        r27.put(A01(298, 7, 38), r9);
        r27.put(A01(305, 7, 33), bundleData);
        return r27;
    }

    public static void A06(String r5, AtomicReference<JSONObject> r6, AtomicReference<Throwable> r7) {
        String.format(Locale.US, A01(Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE, 28, 68), new Object[]{r5});
        r6.set((JSONObject) new JSONTokener(r5).nextValue());     // Catch: Throwable -> L4 JSONException -> L6
        return;
    L4:
        e = move-exception;
        r7.set(e);
    }

    public static /* synthetic */ void A07(String r3, AtomicReference r4, AtomicReference r5) {
        A06(r3, r4, r5);
    }

    @Override // com.facebook.ads.redexgen.X.AG, com.facebook.ads.redexgen.X.InterfaceC2103lG
    public final void A7D() {
        this.A03.A7C();
    }

    @Override // com.facebook.ads.redexgen.X.ZY
    public final void AK7() {
        if (this.A01.ABP() == false) goto L15;
        String r3 = A01(106, 23, 86) + this.A01.A8L().A07() + A01(0, 29, 52);
        A08(new YN());
        return;
    L15:
    L13:
        th = move-exception;
        String.format(Locale.US, A01(249, 49, 14), new Object[]{Integer.valueOf(this.A04.A01())});
        A08(th);
        this.A03.A7B(this.A04.A01());
        return;
    L7:
        if (C2205mv.A27(this.A00) == true) goto L9;
    L10:
        A04();     // Catch: Throwable -> L13
        return;
    L9:
        if (this.A00.A04().ABC() == true) goto L10;
        throw new IllegalStateException(A01(29, 18, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE));     // Catch: Throwable -> L13
    }
}
