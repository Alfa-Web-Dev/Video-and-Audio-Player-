package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.androidx.media3.extractor.metadata.mp4.SlowMotionData;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1484b7 {
    public static byte[] A03;
    public static String[] A04;
    public static final WA A05 = null;
    public static final WA A06 = null;
    public int A00;
    public int A01;
    public final List<C1481b4> A02;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 103);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A03 = new byte[]{100, 67, 91, 76, 65, 68, 73, 13, 126, 104, 107, 13, 67, 76, 64, 72, 85, 106, 105, 113, 75, 105, 114, 111, 105, 104, 89, 66, 103, 114, 103, 32, 6, 3, 22, 1, 44, 32, 31, 28, 4, 62, 28, 7, 26, 28, 29, 44, 49, 52, 62, 43, 13, 8, 29, 10, 39, 43, 20, 23, 15, 53, 23, 12, 17, 23, 22, 39, 60, 25, 12, 25, 68, 98, 103, 114, 101, 72, 68, 123, 120, 96, 90, 120, 99, 126, 120, 121, 72, 83, 114, 113, 123, 126, 116, 124, 114, 101, 126, 121, 112, 72, 88, 121, 112, 86, 83, 70, 81, 124, 112, 79, 76, 84, 110, 76, 87, 74, 76, 77, 124, 102, 71, 74, 87, 124, 103, 66, 87, 66};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A06(Q3 r10, List<Metadata.Entry> r11) throws IOException {
        long r7 = r10.A9Q();
        int r3 = (int) ((r10.A90() - r10.A9Q()) - ((long) this.A01));
        C1084Mk r4 = new C1084Mk(r3);
        r10.readFully(r4.A0l(), 0, r3);
        int r5 = 0;
    L4:
        if (r5 >= this.A02.size()) goto L15;
        C1481b4 r6 = this.A02.get(r5);
        r4.A0f((int) (r6.A02 - r7));
        r4.A0g(4);
        int r8 = r4.A0E();
        if (A04[3].charAt(11) != 'L') goto L8;
        A04[2] = "xMc6j4gz3ok9CZcN6alkrEQubRj6HZ";
        int r9 = A00(r4.A0W(r8));
        int r12 = r6.A01 - (r8 + 8);
        switch(r9) {
            case 2192: goto L13;
            case 2816: goto L14;
            case 2817: goto L14;
            case 2819: goto L14;
            case 2820: goto L14;
            default: goto L12;
        };
    L13:
        r11.add(A01(r4, r12));
        goto L14
    L12:
        throw new IllegalStateException();
    L14:
        r5 = r5 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    }

    static {
        A04 = new String[]{"zNK", "vIvWglcnQ7qKFb0Rok0hx", "c1ukHyGfRSnoNQd5OEd6G0pJfqf7lC", "iP7assWOFbLL7DDJmweoic8YvcJmysXt", "uXxcjU8o62g", "FqikrlfUwRV", "1rV7ujrtkRGNIaUMcxQUSxZM0OyLCHMu", "p4"};
        A03();
        A06 = WA.A02(':');
        A05 = WA.A02('*');
    }

    public C1484b7() {
        this.A02 = new ArrayList();
        this.A00 = 0;
    }

    public static int A00(String r3) throws L9 {
        switch(r3.hashCode()) {
            case -1711564334: goto L21;
            case -1332107749: goto L18;
            case -1251387154: goto L15;
            case -830665521: goto L12;
            case 1760745220: goto L9;
            default: goto L4;
        };
    L4:
        byte r4 = -1;
    L5:
        switch(r4) {
            case 0: goto L31;
            case 1: goto L29;
            case 2: goto L27;
            case 3: goto L25;
            case 4: goto L23;
            default: goto L7;
        };
    L23:
        return 2820;
    L25:
        return 2819;
    L27:
        return 2817;
    L29:
        return 2816;
    L31:
        return 2192;
    L7:
        throw L9.A01(A02(0, 16, 74), null);
    L9:
        if (r3.equals(A02(31, 20, 20)) == false) goto L4;
        r4 = 2;
        goto L5
    L12:
        if (r3.equals(A02(72, 32, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE)) == false) goto L4;
        r4 = 4;
        goto L5
    L15:
        if (r3.equals(A02(51, 21, 31)) == false) goto L4;
        r4 = 1;
        goto L5
    L18:
        if (r3.equals(A02(104, 26, 68)) == false) goto L4;
        r4 = 3;
        goto L5
    L21:
        if (r3.equals(A02(16, 15, 97)) == false) goto L4;
        r4 = 0;
        goto L5
    }

    public static SlowMotionData A01(C1084Mk r10, int r11) throws L9 {
        List<SlowMotionData.Segment> segments = new ArrayList();
        String dataString = r10.A0W(r11);
        List<String> r4 = A05.A06(dataString);
        int r3 = 0;
    L4:
        if (r3 >= r4.size()) goto L15;
        List<String> r6 = A06.A06(r4.get(r3));
        if (r6.size() != 3) goto L13;
        long r7 = Long.parseLong(r6.get(0));     // Catch: NumberFormatException -> L9
        long startTimeMs = Long.parseLong(r6.get(1));     // Catch: NumberFormatException -> L9
        segments.add(new SlowMotionData.Segment(r7, startTimeMs, 1 << (Integer.parseInt(r6.get(2)) - 1)));     // Catch: NumberFormatException -> L9
        r3 = r3 + 1;     // Catch: NumberFormatException -> L9
    L9:
        e = move-exception;
        throw L9.A01(null, e);
    L13:
        throw L9.A01(null, null);
    L15:
        return new SlowMotionData(segments);
    }

    private void A04(Q3 r5, ZH r6) throws IOException {
        C1084Mk r3 = new C1084Mk(8);
        r5.readFully(r3.A0l(), 0, 8);
        this.A01 = r3.A0E() + 8;
        if (r3.A0C() == 1397048916) goto L6;
        r6.A00 = 0;
        return;
    L6:
        r6.A00 = r5.A9Q() - ((long) (this.A01 - 12));
        this.A00 = 2;
    }

    private void A05(Q3 r14, ZH r15) throws IOException {
        long r11 = r14.A90();
        int r8 = (this.A01 - 12) - 8;
        C1084Mk r6 = new C1084Mk(r8);
        r14.readFully(r6.A0l(), 0, r8);
        int r9 = 0;
    L4:
        if (r9 >= (r8 / 12)) goto L11;
        r6.A0g(2);
        int i3 = r6.A0a();
        switch(i3) {
            case 2192: goto L9;
            case 2816: goto L9;
            case 2817: goto L9;
            case 2819: goto L9;
            case 2820: goto L9;
            default: goto L7;
        };
    L7:
        r6.A0g(8);
    L8:
        r9 = r9 + 1;
        goto L4
    L9:
        long streamLength = this.A01;
        long r3 = r11 - streamLength;
        long streamLength2 = r6.A0E();
        int size = r6.A0E();
        this.A02.add(new C1481b4(i3, r3 - streamLength2, size));
        goto L8
    L11:
        if (this.A02.isEmpty() == false) goto L14;
        r15.A00 = 0;
        return;
    L14:
        this.A00 = 3;
        long streamLength3 = this.A02.get(0).A02;
        r15.A00 = streamLength3;
    }

    public final int A07(Q3 r9, ZH r10, List<Metadata.Entry> slowMotionMetadataEntries) throws IOException {
        long r3 = 0;
        switch(this.A00) {
            case 0: goto L9;
            case 1: goto L8;
            case 2: goto L7;
            case 3: goto L6;
            default: goto L5;
        };
    L6:
        A06(r9, slowMotionMetadataEntries);
        r10.A00 = 0;
    L14:
        return 1;
    L7:
        A05(r9, r10);
        goto L14
    L8:
        A04(r9, r10);
        goto L14
    L9:
        long r5 = r9.A90();
        if (r5 != (-1)) goto L12;
    L13:
        r10.A00 = r3;
        this.A00 = 1;
        goto L14
    L12:
        if (r5 < 8) goto L13;
        r3 = r5 - 8;
        goto L13
    L5:
        throw new IllegalStateException();
    }

    public final void A08() {
        this.A02.clear();
        this.A00 = 0;
    }
}
