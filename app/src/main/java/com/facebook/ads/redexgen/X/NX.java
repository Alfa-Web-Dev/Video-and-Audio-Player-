package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class NX {
    public static byte[] A0B;
    public static String[] A0C;

    @MetaExoPlayerCustomization
    public static final NX A0D = null;
    public final int A00;
    public final int A01;

    @Deprecated
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final Uri A06;

    @MetaExoPlayerCustomization
    public final C1669e7 A07;
    public final String A08;
    public final Map<String, String> A09;
    public final byte[] A0A;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 21 out of bounds for length 21
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @MetaExoPlayerCustomization
    public NX(Uri r8, long r9, int r11, byte[] r12, Map<String, String> r13, long r14, long r16, String r18, int r19, C1669e7 r20) {
        boolean r6 = true;
        if ((r9 + r14) < 0) goto L21;
        boolean r3 = true;
    L5:
        AbstractC1062Ln.A07(r3);
        if (r14 < 0) goto L20;
        boolean r4 = true;
    L8:
        AbstractC1062Ln.A07(r4);
        if (r16 <= 0) goto L11;
    L12:
        AbstractC1062Ln.A07(r6);
        this.A06 = r8;
        this.A05 = r9;
        this.A01 = r11;
        if (r12 != null) goto L15;
    L18:
        r12 = null;
    L16:
        this.A0A = r12;
        this.A09 = Collections.unmodifiableMap(new HashMap(r13));
        this.A04 = r14;
        this.A02 = r9 + r14;
        this.A03 = r16;
        this.A08 = r18;
        this.A00 = r19;
        this.A07 = r20;
        return;
    L15:
        if (r12.length == 0) goto L18;
    L11:
        if (r16 == (-1)) goto L12;
        r6 = false;
        goto L12
    L20:
        r4 = false;
        goto L8
    L21:
        r3 = false;
        goto L5
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0B, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 42);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A0B = new byte[]{20, 41, 37, 18, 55, 34, 55, 5, 38, 51, 53, 13, 41, 43, 58, 105, 100, 96, 101, 81, 78, 82, 85, 70, 18, 26, 26, 18, 91, 16, 13, 26, 91, 17, 20, 1, 20, 6, 26, 0, 7, 22, 16, 5, 5, 5, 92, 20, 19, 17, 23, 16, 29, 29, 25, 92, 17, 29, 31};
    }

    static {
        A0C = new String[]{"e4uUPmc22ZRdNaAgF5vnZAPDwfLtA", "mUVxOHc0ILtKLSRGr5mEhSRkM1gHAbfi", "LQLJ1jX1NfccFVprhGRuxOVaKJD75qni", "izL0WdnTuG5jJeHTukCmuQTjI8Sziec1", "pXkZJ9PjdU7O9UesVkJehPDeoAoV3IHZ", "TiCIJb0kjhpYjTw1vUQPafsZ9hiijRPH", "kpSiCN8RDKSwkRhWAxn", "9X5aabTvwMVqU3dL5x6y59OngkfV"};
        A03();
        C1045Ku.A03(A02(24, 19, 95));
        A0D = new NX(Uri.parse(A02(43, 16, 88)));
    }

    public NX(Uri r3) {
        this(r3, 0, -1);
    }

    @MetaExoPlayerCustomization
    @Deprecated
    public NX(Uri r50, int r51, int r52) {
        Map r41 = Collections.emptyMap();
        C1668e6 r17 = new C1668e6();
        C1667e5 r30 = C1667e5.A02;
        this(r50, 0, 1, null, r41, 0, -1, null, r51, new C1669e7(A02(0, 0, 64), -1, false, -1, -1, -1, -1, false, false, r52, -1, r17, false, -1, -1, -1, -1, -1, null, -1, null, null, r30, -1, false, null, A02(0, 0, 64), A02(0, 0, 64), null, -1, -1));
    }

    public /* synthetic */ NX(Uri r3, long r4, int r5, byte[] r6, Map r7, long r8, long r9, String r11, int r12, C1669e7 r13, NT r14) {
        this(r3, r4, r5, r6, r7, r8, r9, r11, r12, r13);
    }

    @MetaExoPlayerCustomization
    @Deprecated
    public NX(Uri r15, long r16, long r18, String r20) {
        this(r15, 0, 1, null, Collections.emptyMap(), r16, r18, r20, 0, new C1669e7());
    }

    private final String A00() {
        return A01(this.A01);
    }

    public static String A01(int r5) {
        switch(r5) {
            case 1: goto L9;
            case 2: goto L8;
            case 3: goto L6;
            default: goto L4;
        };
    L9:
        String[] r3 = A0C;
        String r4 = r3[5];
        String r6 = r3[1];
        if (r4.charAt(22) == r6.charAt(22)) goto L14;
        String[] r7 = A0C;
        r7[5] = "bVpGc3himAyWBXgDV3GJ8JuNnF3YG4hd";
        r7[1] = "07oqMMKOGbODfNxa6l2jJOb5TlwAwkRZ";
        return A02(12, 3, 68);
    L14:
        throw new RuntimeException();
    L4:
        throw new IllegalStateException();
    L6:
        return A02(15, 4, 11);
    L8:
        return A02(19, 4, 43);
    }

    public final NU A04() {
        return new NU(this, null);
    }

    @MetaExoPlayerCustomization
    public final NX A05(long r16, long r18) {
        if (r16 != 0) goto L12;
        long r3 = this.A03;
        if (A0C[4].charAt(22) != 'D') goto L7;
        String[] r5 = A0C;
        r5[0] = "TpKAAsTwxZbyFWpefvYKqDbTmEJb2";
        r5[6] = "mMzaHO9lRjFjAfMys9W";
        if (r3 != r18) goto L12;
        return this;
    L7:
        throw new RuntimeException();
    L12:
        return new NX(this.A06, this.A05, this.A01, this.A0A, this.A09, this.A04 + r16, r18, this.A08, this.A00, new C1669e7(this.A07));
    }

    public final boolean A06(int r3) {
        if ((this.A00 & r3) != r3) goto L6;
        return true;
    L6:
        return false;
    }

    @MetaExoPlayerCustomization
    public final String toString() {
        StringBuilder r4 = new StringBuilder().append(A02(3, 9, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE)).append(A00()).append(A02(0, 1, 30)).append(this.A06);
        String r3 = A02(1, 2, 47);
        return r4.append(r3).append(this.A04).append(r3).append(this.A03).append(r3).append(this.A08).append(r3).append(this.A00).append(r3).append(this.A07).append(r3).append(this.A07.A0P).append(A02(23, 1, 49)).toString();
    }
}
