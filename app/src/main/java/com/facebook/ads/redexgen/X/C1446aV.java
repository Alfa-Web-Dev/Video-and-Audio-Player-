package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1446aV implements Map<String, String> {
    public static byte[] A01;
    public static String[] A02;
    public Map<String, String> A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A02[0].charAt(17) == '0') goto L11;
        String[] r9 = A02;
        r9[6] = "S05lPw0aRgv2lts";
        r9[4] = "ULH8g1fEmmBcyVg";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) - 49);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A03() {
        A01 = new byte[]{-56, -63, -48, -49, -63, -88, -77};
    }

    static {
        A02 = new String[]{"PF87FPxaVTPso7PkqBpb9R8ptdrOrcnN", "LLxQm2Zb2cHXH3GFymsIhrLJVNNE7YVf", "GuFHMY1Ngi3Kc2EktfHyZFCwamvVcTYP", "RLQ8yg86xneBytoGnRzJJpBSehxbgMLw", "NMpoE2AaAPP7Vgv", "uWFt37UVBdA9eGMxe0FCLaB7SA4moHLj", "Z5zgjYqznpdx1Id", "YNAb6cApL15ElRgBdI6o6I27RW0RMDqg"};
        A03();
    }

    public C1446aV() {
        this.A00 = new HashMap();
    }

    public C1446aV(Map<String, String> map) {
        this.A00 = map;
    }

    private final String A01(Object r3) {
        return this.A00.get(r3);
    }

    private final String A02(Object r3) {
        return this.A00.remove(r3);
    }

    public final C1446aV A04(String r3, String r4) {
        this.A00.put(r3, r4);
        return this;
    }

    public final C1446aV A05(Map<? extends String, ? extends String> arg) {
        putAll(arg);
        return this;
    }

    public final String A06() {
        if (this.A00 == null) goto L5;
        StringBuilder r3 = new StringBuilder();
        Iterator<String> r8 = this.A00.keySet().iterator();
    L8:
        if (r8.hasNext() == false) goto L23;
        String r5 = r8.next();
        if (r3.length() <= 0) goto L16;
        String[] r4 = A02;
        String r6 = r4[5];
        String key = r4[2];
        if (r6.charAt(2) != key.charAt(2)) goto L14;
        A02[1] = "xulkP76phNp8oPrFkycOZ9oAWaaFvsfs";
        r3.append(A00(0, 1, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE));
        goto L16
    L14:
        throw new RuntimeException();
    L16:
        r3.append(r5);
        String r7 = this.A00.get(r5);
        if (r7 == null) goto L8;
        r3.append(A00(1, 1, 83));
        r3.append(URLEncoder.encode(r7, A00(2, 5, 74)));     // Catch: UnsupportedEncodingException -> L20
    L20:
        e = move-exception;
        e.printStackTrace();
        goto L8
    L23:
        return r3.toString();
    L5:
        return A00(0, 0, 66);
    }

    public final String A07(String r3, String r4) {
        return this.A00.put(r3, r4);
    }

    public final byte[] A08() {
        byte[] r3 = null;
        r3 = A06().getBytes(A00(2, 5, 74));     // Catch: UnsupportedEncodingException -> L4
        return r3;
    L4:
        e = move-exception;
        e.printStackTrace();
        return r3;
    }

    @Override // java.util.Map
    public final void clear() {
        this.A00.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object r3) {
        return this.A00.containsKey(r3);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object r3) {
        return this.A00.containsValue(r3);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, String>> entrySet() {
        return this.A00.entrySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ String get(Object r3) {
        return A01(r3);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.A00.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.A00.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ String put(String r3, String r4) {
        return A07(r3, r4);
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends String> arg) {
        this.A00.putAll(arg);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ String remove(Object r3) {
        return A02(r3);
    }

    @Override // java.util.Map
    public final int size() {
        return this.A00.size();
    }

    @Override // java.util.Map
    public final Collection<String> values() {
        return this.A00.values();
    }
}
