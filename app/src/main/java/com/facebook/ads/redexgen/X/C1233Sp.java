package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1233Sp extends AbstractC1109Nj {
    public static byte[] A08;
    public static String[] A09;

    @MetaExoPlayerCustomization
    public long A00;
    public long A01;
    public ByteBuffer A02;
    public ByteBuffer A03;
    public boolean A04;
    public final C1114No A05;
    public final int A06;
    public final int A07;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A08, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 42);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A08 = new byte[]{-108, -100, -100, -108, 91, -110, -91, -100, 91, -111, -110, -112, -100, -111, -110, -97};
    }

    static {
        A09 = new String[]{"zcEqXL1N8elUZ5AGbIZqVEP7K1UDW", "E7RMfjNGpncmYaePWgJ0MtDw9J", "Pm7V0dMul4gD42HE3Ka", "MdfNTpEHUh4VDYfcR4vB5xziFXAbk", "G9ZK8Ip7Vu6JoblR0BPjMGlH8UcrwP", "fKhcGj6Ar0s4F0nGHZI0gBapuwHeTpsT", "6hESiHBu0l19UPRod5eix3XGIfCjfgBT", "cBRQIMII4"};
        A05();
        C1045Ku.A03(A03(0, 16, 3));
    }

    public C1233Sp(int r3) {
        this(r3, 0);
    }

    public C1233Sp(int r3, int r4) {
        this.A05 = new C1114No();
        this.A06 = r3;
        this.A07 = r4;
    }

    public static C1233Sp A02() {
        return new C1233Sp(0);
    }

    private ByteBuffer A04(int r5) {
        if (this.A06 != 1) goto L7;
        return ByteBuffer.allocate(r5);
    L7:
        if (this.A06 != 2) goto L15;
        ByteBuffer r3 = ByteBuffer.allocateDirect(r5);
        if (A09[0].length() != 29) goto L11;
        A09[7] = "";
        return r3;
    L11:
        throw new RuntimeException();
    L15:
        if (this.A02 != null) goto L19;
        int r4 = 0;
    L18:
        throw new C1118Ns(r4, r5);
    L19:
        ByteBuffer r6 = this.A02;
        if (A09[7].length() == 31) goto L22;
        String[] r7 = A09;
        r7[4] = "q3bjZu06h8SOZchGztrU8NzppC1RtG";
        r7[3] = "8BxEv5Idv5hKUagZvY2AuyJCTYAC9";
        r4 = r6.capacity();
        goto L18
    L22:
        A09[7] = "dtJV4mOwzvkM";
        r4 = r6.capacity();
        goto L18
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1109Nj
    public void A0A() {
        super.A0A();
        if (this.A02 == null) goto L6;
        this.A02.clear();
    L6:
        if (this.A03 == null) goto L10;
        ByteBuffer r3 = this.A03;
        if (A09[7].length() == 31) goto L13;
        A09[7] = "9K9W7SxaQv1fg42tfkOMw8SwWZ";
        r3.clear();
        goto L10
    L13:
        throw new RuntimeException();
    L10:
        this.A04 = false;
    }

    public final void A0B() {
        if (this.A02 == null) goto L6;
        this.A02.flip();
    L6:
        if (this.A03 == null) goto L13;
        ByteBuffer r3 = this.A03;
        if (A09[7].length() == 31) goto L12;
        String[] r4 = A09;
        r4[2] = "ugUrIW1vc8EvY8rCmbn";
        r4[1] = "lOp0wWUynqD3gXTpAl80VWbiF0";
        r3.flip();
        return;
    L12:
        throw new RuntimeException();
    }

    @EnsuresNonNull
    public final void A0C(int r5) {
        int r6 = r5 + this.A07;
        ByteBuffer r3 = this.A02;
        if (r3 != null) goto L6;
        ByteBuffer currentData = A04(r6);
        this.A02 = currentData;
        return;
    L6:
        int capacity = r3.capacity();
        int position = r3.position();
        int r4 = position + r6;
        if (capacity < r4) goto L10;
        this.A02 = r3;
        return;
    L10:
        ByteBuffer r7 = A04(r4);
        r7.order(r3.order());
        if (position <= 0) goto L13;
        r3.flip();
        r7.put(r3);
    L13:
        this.A02 = r7;
    }

    @EnsuresNonNull
    public final void A0D(int r3) {
        if (this.A03 != null) goto L5;
    L6:
        this.A03 = ByteBuffer.allocate(r3);
        return;
    L5:
        if (this.A03.capacity() < r3) goto L6;
        this.A03.clear();
    }

    public final boolean A0E() {
        return A09(1073741824);
    }
}
