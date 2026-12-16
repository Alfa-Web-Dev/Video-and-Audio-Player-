package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ek, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1708ek {
    public static byte[] A06;
    public static String[] A07;
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final List<String> A05;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Nullable
    public static C1708ek A00(@Nullable JSONObject r10) {
        if (r10 != null) goto L5;
        return null;
    L5:
        String r5 = r10.optString(A01(50, 7, 38));
        String r6 = r10.optString(A01(0, 7, 110));
        String r7 = r10.optString(A01(7, 11, 76));
        JSONArray r4 = r10.optJSONArray(A01(30, 10, 34));
        ArrayList r8 = new ArrayList();
        if (r4 == null) goto L16;
        int r3 = 0;
    L9:
        if (r3 >= r4.length()) goto L16;
        r8.add(r4.optString(r3));
        if (A07[5].charAt(9) != 'N') goto L13;
        A07[2] = "wfKFQtpS7p7Zsd7MRi5uYuHrlLf6T";
        r3 = r3 + 1;
        goto L9
    L13:
        throw new RuntimeException();
    L16:
        return new C1708ek(r5, r6, r7, r8, r10.optString(A01(40, 10, 91)), r10.optString(A01(18, 12, 12)));
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A06, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 76);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A06 = new byte[]{67, 82, 82, 81, 75, 86, 71, 97, 112, 112, 115, 105, 116, 101, 95, 117, 114, 108, 38, 33, 44, 44, 34, 33, 35, 43, 31, 53, 50, 44, 5, 11, 23, 49, 6, 15, 29, 6, 11, 29, 122, 118, 101, 124, 114, 99, 72, 98, 101, 126, 26, 11, 9, 1, 11, 13, 15};
    }

    static {
        A07 = new String[]{"DvSn6PhmC3i7LdpG0vBUuRZmjagS5as7", "VQCZ7hz", "zA4klKNJM0QxWDxEFTSTi5yKhMV68", "2vimyyNbMv6AohadWhJSDQSQPpWOARjH", "MVolmMMkLKfWmTv", "tHNO368kkNAVpLeIneqpL6ODf8V7me71", "x8Jgc8MGjZsmc", "KvaBSJwcdZeuQnxX6yqoEJJZ8c4KCJ2u"};
        A02();
    }

    public C1708ek(String r3, String r4, String r5, List<String> mKeyHashes, String r6, String r7) {
        this.A04 = r3;
        this.A01 = r4;
        this.A00 = r5;
        this.A05 = mKeyHashes;
        this.A03 = r6;
        this.A02 = r7;
    }

    public final String A03() {
        return this.A00;
    }

    public final String A04() {
        return this.A01;
    }

    public final String A05() {
        return this.A04;
    }
}
