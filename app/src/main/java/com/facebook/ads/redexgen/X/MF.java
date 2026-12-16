package com.facebook.ads.redexgen.X;

import android.os.ConditionVariable;
import androidx.media3.muxer.WebmConstants;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.TreeSet;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class MF implements InterfaceC1673eB {
    public static byte[] A0B;
    public static String[] A0C;
    public static final HashSet<File> A0D = null;
    public long A00;
    public long A01;
    public C1670e8 A02;
    public boolean A03;
    public final MK A04;
    public final C1679eH A05;
    public final C1692eU A06;
    public final File A07;
    public final HashMap<String, ArrayList<InterfaceC1672eA>> A08;
    public final Random A09;
    public final boolean A0A;

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0B, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A07() {
        A0B = new byte[]{127, 36, 56, 53, 64, 111, 110, 117, 105, 100, 115, 33, 82, 104, 108, 113, 109, 100, 66, 96, 98, 105, 100, 33, 104, 111, 114, 117, 96, 111, 98, 100, 33, 116, 114, 100, 114, 33, 117, 105, 100, 33, 103, 110, 109, 101, 100, 115, 59, 33, 111, 82, 69, 122, 70, 75, 83, 79, 88, 16, 121, 67, 71, 90, 70, 79, 105, 75, 73, 66, 79, 99, 68, 67, 94, 22, 49, 57, 60, 53, 52, 112, 36, 63, 112, 51, 34, 53, 49, 36, 53, 112, 5, 25, 20, 112, 54, 57, 60, 53, 106, 112, 112, 87, 95, 90, 83, 82, 22, 66, 89, 22, 85, 68, 83, 87, 66, 83, 22, 85, 87, 85, 94, 83, 22, 99, 127, 114, 12, 22, 43, 12, 4, 1, 8, 9, 77, 25, 2, 77, 14, 31, 8, 12, 25, 8, 77, 14, 12, 14, 5, 8, 77, 9, 4, 31, 8, 14, 25, 2, 31, 20, 87, 77, 54, 17, 25, 28, 21, 20, 80, 4, 31, 80, 25, 30, 25, 4, 25, 17, 28, 25, 10, 21, 80, 19, 17, 19, 24, 21, 80, 25, 30, 20, 25, 19, 21, 3, 74, 80, 88, 127, 119, 114, 123, 122, 62, 106, 113, 62, 114, 119, 109, 106, 62, 125, 127, 125, 118, 123, 62, 122, 119, 108, 123, 125, 106, 113, 108, 103, 62, 120, 119, 114, 123, 109, 36, 62, 116, 83, 91, 94, 87, 86, 18, 70, 93, 18, 64, 87, 95, 93, 68, 87, 18, 84, 91, 94, 87, 18, 91, 92, 86, 87, 74, 18, 87, 92, 70, 64, 75, 18, 84, 93, 64, 8, 18, 93, 113, 124, 118, 127, 98, 125, 117, 116, 48, 69, 89, 84, 48, 118, 121, 124, 117, 42, 48, 3, 57, 61, 32, 60, 53, 19, 49, 51, 56, 53, 33, 6, 29, 0, 27, 28, 21, 82, 27, 28, 22, 23, 10, 82, 20, 27, 30, 23, 82, 20, 19, 27, 30, 23, 22};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0G(File r18, boolean r19, File[] r20, Map<String, C1678eG> r21) {
        if (r20 != null) goto L5;
    L6:
        if (r19 == true) goto L56;
        r18.delete();
        return;
    L56:
        return;
    L5:
        if (r20.length == 0) goto L6;
        int r5 = r20.length;
        int r3 = 0;
    L10:
        if (r3 >= r5) goto L46;
        File r11 = r20[r3];
        String r9 = r11.getName();
        if (r19 == true) goto L14;
    L19:
        if (r19 == false) goto L28;
        boolean r10 = C1692eU.A0A(r9);
        if (A0C[7].charAt(27) != 'P') goto L18;
        A0C[5] = "Y6vD3WplWD8jLPPaXaYaYAbH0nyrA2FJ";
        if (r10 == true) goto L45;
        if (r9.endsWith(A04(0, 4, 38)) == false) goto L28;
    L45:
        r3 = r3 + 1;
    L18:
        throw new RuntimeException();
    L28:
        long r12 = -1;
        long r14 = -9223372036854775807L;
        if (r21 == null) goto L34;
        C1678eG r4 = r21.remove(r9);
        String[] r8 = A0C;
        String r6 = r8[3];
        String r13 = r8[6];
        if (r6.charAt(25) != r13.charAt(25)) goto L33;
        String[] r15 = A0C;
        r15[3] = "xEsDck04987zaIJQDaudZGvr9JlJiHGF";
        r15[6] = "2eXbOc7NWcD8gVF03Arr9f8hVJcFB5gE";
        C1678eG r7 = r4;
    L36:
        if (r7 == null) goto L39;
        r12 = r7.A01;
        r14 = r7.A00;
        String[] r16 = A0C;
        String r17 = r16[3];
        String r22 = r16[6];
        if (r17.charAt(25) != r22.charAt(25)) goto L39;
        String[] r23 = A0C;
        r23[0] = "BKyA9hBSa";
        r23[1] = "EZwSQvqM4";
    L39:
        ME r24 = ME.A00(r11, r12, r14, this.A06);
        if (r24 == null) goto L43;
        A0C(r24);
        goto L45
    L43:
        r11.delete();
        goto L45
    L33:
        throw new RuntimeException();
    L34:
        r7 = null;
        goto L36
    L14:
        if (r9.indexOf(46) != (-1)) goto L19;
        File[] r25 = r11.listFiles();
        if (A0C[4].charAt(5) != 'e') goto L18;
        A0C[5] = "5GN43lgLpMJ0wZmTsy7BOt9jlWzzrA24";
        A0G(r11, false, r25, r21);
        goto L45
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized NavigableSet<C1683eL> A0I(String r3) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.A03 == true) goto L6;
        boolean r4 = true;
    L7:
        AbstractC1062Ln.A08(r4);     // Catch: Throwable -> L15
        C1690eS r5 = this.A06.A0C(r3);     // Catch: Throwable -> L15
        if (r5 != null) goto L10;
    L11:
        TreeSet r6 = new TreeSet();     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return r6;
    L10:
        if (r5.A09() == true) goto L11;
        r6 = new TreeSet(r5.A06());     // Catch: Throwable -> L15
        goto L13
    L6:
        r4 = false;
        goto L7
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1673eB
    public final synchronized long A7l(String r16, long r17, long r19) {
        long r11 = r17;
        monitor-enter(this);
        if (r19 != (-1)) goto L26;
        long r5 = Long.MAX_VALUE;
    L8:
        if (r5 >= 0) goto L10;
        r5 = Long.MAX_VALUE;
    L10:
        long r3 = 0;
    L12:
        if (r11 >= r5) goto L24;
        long r4 = A7m(r16, r11, r5 - r11);     // Catch: Throwable -> L21
        if (r4 > 0) goto L18;
        r4 = -r4;
    L19:
        r11 = r11 + r4;     // Catch: Throwable -> L21
        goto L12
    L18:
        r3 = r3 + r4;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L24:
        monitor-exit(this);
        return r3;
    L26:
        r5 = r11 + r19;     // Catch: Throwable -> L21
        goto L8
    }

    static {
        A0C = new String[]{"P4GoDyo8E", "A6DXkrBmm", "hwMFNj38hDkKhI5gmmInxb4zKvK6iPJg", "hCXbj8yeB1xowdrvIw6pFyMrsJbhR8sX", "UxtGfejscewAzLAsdw84K1LLDY5kqAZS", "DyPv3MK4pHD8x8WOQmHM2WEhEDh0MGrc", "gxUnNkGGbWBalhDbpu57KEZqBJPU7Klh", "pSHQdznhoeLhkKUUepr8Dnp5QExPGK5S"};
        A07();
        A0D = new HashSet();
    }

    @Deprecated
    public MF(File r3, MK r4) {
        this(r3, r4, null, false);
    }

    public MF(File r8, MK r9, ND r10, byte[] r11, boolean r12, boolean r13) {
        C1692eU r3 = new C1692eU(r10, r8, r11, r12, r13);
        if (r10 == null) goto L8;
        if (r13 == true) goto L8;
        C1679eH r4 = new C1679eH(r10);
    L6:
        this(r8, r9, r3, r4);
        return;
    L8:
        r4 = null;
        goto L6
    }

    public MF(File r5, MK r6, C1692eU r7, C1679eH r8) {
        if (A0H(r5) == false) goto L7;
        this.A07 = r5;
        this.A04 = r6;
        this.A06 = r7;
        this.A05 = r8;
        this.A08 = new HashMap();
        this.A09 = new Random();
        this.A0A = r6.AK2();
        this.A01 = -1;
        ConditionVariable r3 = new ConditionVariable();
        new C1699eb(this, A04(50, 25, 93), r3).start();
        r3.block();
        return;
    L7:
        throw new IllegalStateException(A04(4, 46, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE) + r5);
    }

    @Deprecated
    public MF(File r8, MK r9, byte[] r10, boolean r11) {
        this(r8, r9, null, r10, r11, true);
    }

    public static long A00(File r6) throws IOException {
        long r3 = new SecureRandom().nextLong();
        if (r3 != Long.MIN_VALUE) goto L8;
        long r4 = 0;
    L5:
        File r5 = new File(r6, Long.toString(r4, 16) + A04(0, 4, 38));
        if (r5.createNewFile() == false) goto L10;
        return r4;
    L10:
        throw new IOException(A04(75, 27, 39) + r5);
    L8:
        r4 = Math.abs(r3);
        goto L5
    }

    public static long A01(String r3) {
        return Long.parseLong(r3.substring(0, r3.indexOf(46)), 16);
    }

    public static long A02(File[] r7) {
        int r6 = r7.length;
        int r5 = 0;
    L3:
        if (r5 >= r6) goto L10;
        File r4 = r7[r5];
        String fileName = r4.getName();
        if (fileName.endsWith(A04(0, 4, 38)) == false) goto L8;
        return A01(fileName);
    L7:
        MV.A05(A04(297, 11, 39), A04(277, 20, 103) + r4);
        r4.delete();
    L8:
        r5 = r5 + 1;
        goto L3
    L10:
        return -1;
    }

    private ME A03(String r8, long r9, long r11) {
        C1690eS r6 = this.A06.A0C(r8);
        if (r6 == null) goto L5;
    L6:
        ME r5 = r6.A04(r9, r11);
        if (r5.A05 == false) goto L11;
        if (r5.A03.length() == r5.A01) goto L11;
        A06();
    L11:
        return r5;
    L5:
        return ME.A03(r8, r9, r11);
    }

    private void A05() {
        if (this.A07.exists() == false) goto L35;
    L8:
        File[] r4 = this.A07.listFiles();
        String r5 = A04(297, 11, 39);
        if (r4 != null) goto L12;
        String r3 = A04(200, 38, 105) + this.A07;
        MV.A05(r5, r3);
        this.A02 = new C1670e8(r3);
        return;
    L12:
        this.A01 = A02(r4);
        if (this.A01 == (-1)) goto L33;
    L32:
        this.A06.A0J(this.A01);     // Catch: IOException -> L27
        if (this.A05 == null) goto L21;
        this.A05.A06(this.A01);     // Catch: IOException -> L27
        Map<String, C1678eG> r6 = this.A05.A05();     // Catch: IOException -> L27
        A0G(this.A07, true, r4, r6);     // Catch: IOException -> L27
        this.A05.A09(r6.keySet());     // Catch: IOException -> L27
    L22:
        this.A06.A0H();
        this.A06.A0I();     // Catch: IOException -> L24
        return;
    L24:
        e = move-exception;
        MV.A08(r5, A04(308, 25, 5), e);
        return;
    L21:
        A0G(this.A07, true, r4, null);     // Catch: IOException -> L27
    L27:
        e = move-exception;
        String r7 = A04(164, 36, 7) + this.A07;
        MV.A08(r5, r7, e);
        this.A02 = new C1670e8(r7, e);
        return;
    L33:
        this.A01 = A00(this.A07);     // Catch: IOException -> L15
    L15:
        e = move-exception;
        String r8 = A04(102, 28, 65) + this.A07;
        MV.A08(r5, r8, e);
        this.A02 = new C1670e8(r8, e);
        return;
    L35:
        A0F(this.A07);     // Catch: C1670e8 -> L5
    L5:
        e = move-exception;
        this.A02 = e;
    }

    private void A06() {
        ArrayList r5 = new ArrayList();
        Iterator<C1690eS> r8 = this.A06.A0G().iterator();
    L4:
        if (r8.hasNext() == false) goto L15;
        Iterator<ME> r7 = r8.next().A06().iterator();
    L7:
        if (r7.hasNext() == false) goto L4;
        ME r6 = r7.next();
        if (A0C[2].charAt(6) != '3') goto L11;
        String[] r3 = A0C;
        r3[0] = "eawN8WoeO";
        r3[1] = "IBPata17s";
        ME r9 = r6;
        if (r9.A03.length() == r9.A01) goto L7;
        r5.add(r9);
        goto L7
    L11:
        throw new RuntimeException();
    L15:
        int i3 = 0;
    L17:
        if (i3 >= r5.size()) goto L19;
        A0A((C1683eL) r5.get(i3));
        i3 = i3 + 1;
        goto L17
    }

    private final synchronized void A08() throws C1670e8 {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A02 != null) goto L8;
        monitor-exit(this);
        return;
    L8:
        throw this.A02;     // Catch: Throwable -> L9
    }

    private void A09(C1683eL r4) {
        ArrayList<InterfaceC1672eA> r3 = this.A08.get(r4.A04);
        if (r3 == null) goto L7;
        int i3 = r3.size() - 1;
    L5:
        if (i3 < 0) goto L7;
        r3.get(i3).AHB(this, r4);
        i3 = i3 - 1;
    L7:
        this.A04.AHB(this, r4);
    }

    private void A0A(C1683eL r7) {
        C1690eS r5 = this.A06.A0C(r7.A04);
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.A0D(r7) == false) goto L20;
        this.A00 -= r7.A01;
        if (this.A05 == null) goto L12;
        String r4 = r7.A03.getName();
        this.A05.A07(r4);     // Catch: IOException -> L11
    L11:
        MV.A07(A04(297, 11, 39), A04(WebmConstants.MkvEbmlElement.BLOCK_ADD_ID, 39, 69) + r4);
    L12:
        C1692eU r6 = this.A06;
        String r3 = r5.A02;
        if (A0C[7].charAt(27) != 'P') goto L15;
        A0C[7] = "4FBL0ef2jxD9PjGt0TcD7gEGeZLPOBaN";
        r6.A0K(r3);
        A09(r7);
        return;
    L15:
        throw new RuntimeException();
    }

    public static /* synthetic */ void A0B(MF r3) {
        r3.A05();
    }

    private void A0C(ME r5) {
        this.A06.A0D(r5.A04).A08(r5);
        this.A00 += r5.A01;
        A0D(r5);
    }

    private void A0D(ME r5) {
        ArrayList<InterfaceC1672eA> r3 = this.A08.get(r5.A04);
        if (r3 == null) goto L7;
        int i3 = r3.size() - 1;
    L5:
        if (i3 < 0) goto L7;
        r3.get(i3).AHA(this, r5);
        i3 = i3 - 1;
    L7:
        MK r4 = this.A04;
        String[] r6 = A0C;
        if (r6[3].charAt(25) != r6[6].charAt(25)) goto L10;
        String[] r7 = A0C;
        r7[3] = "z3BmcKNpVL7bPTToNuM3mCqzkJELDM7m";
        r7[6] = "DURKtpzSiLeRaXMV7NFaS6Sl3Jus5Q8f";
        r4.AHA(this, r5);
        return;
    L10:
        throw new RuntimeException();
    }

    private void A0E(ME r4, C1683eL r5) {
        ArrayList<InterfaceC1672eA> r3 = this.A08.get(r4.A04);
        if (r3 == null) goto L7;
        int i3 = r3.size() - 1;
    L5:
        if (i3 < 0) goto L7;
        r3.get(i3).AHC(this, r4, r5);
        i3 = i3 - 1;
    L7:
        this.A04.AHC(this, r4, r5);
    }

    public static void A0F(File r4) throws C1670e8 {
        if (r4.mkdirs() == false) goto L5;
        return;
    L5:
        if (r4.isDirectory() == true) goto L9;
        String r3 = A04(130, 34, 26) + r4;
        String message = A04(297, 11, 39);
        MV.A05(message, r3);
        throw new C1670e8(r3);
    }

    public static synchronized boolean A0H(File r3) {
        monitor-enter(MF.class);
        boolean r4 = A0D.add(r3.getAbsoluteFile());     // Catch: Throwable -> L7
        monitor-exit(MF.class);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1673eB
    public final synchronized void A4f(String r3, C1695eX r4) throws C1670e8 {
        monitor-enter(this);
    L14:
        e = move-exception;
        throw e;
    L4:
        if (this.A03 == true) goto L6;
        boolean r5 = true;
    L7:
        AbstractC1062Ln.A08(r5);     // Catch: Throwable -> L14
        A08();     // Catch: Throwable -> L14
        this.A06.A0L(r3, r4);     // Catch: Throwable -> L14
        this.A06.A0I();     // Catch: IOException -> L11 Throwable -> L14
        monitor-exit(this);
        return;
    L11:
        e = move-exception;
        throw new C1670e8(e);     // Catch: Throwable -> L14
    L6:
        r5 = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1673eB
    public final synchronized void A5e(File r12, long r13) throws C1670e8 {
        monitor-enter(this);
        boolean r7 = true;
        if (this.A03 == true) goto L6;
        boolean r3 = true;
    L7:
        AbstractC1062Ln.A08(r3);     // Catch: Throwable -> L37
        if (r12.exists() == true) goto L12;
        monitor-exit(this);
        return;
    L12:
        if (r13 != 0) goto L16;
        r12.delete();     // Catch: Throwable -> L37
        monitor-exit(this);
        return;
    L16:
        ME r4 = (ME) AbstractC1062Ln.A01(ME.A01(r12, r13, this.A06));     // Catch: Throwable -> L37
        C1690eS r5 = (C1690eS) AbstractC1062Ln.A01(this.A06.A0C(r4.A04));     // Catch: Throwable -> L37
        AbstractC1062Ln.A08(r5.A0B(r4.A02, r4.A01));     // Catch: Throwable -> L37
        long r6 = AbstractC1693eV.A00(r5.A03());     // Catch: Throwable -> L37
        if (r6 == (-1)) goto L22;
        if ((r4.A02 + r4.A01) > r6) goto L24;
    L20:
        AbstractC1062Ln.A08(r7);     // Catch: Throwable -> L37
        goto L22
    L24:
        r7 = false;
    L22:
        if (this.A05 == null) goto L29;
        String r8 = r12.getName();     // Catch: Throwable -> L37
        this.A05.A08(r8, r4.A01, r4.A00);     // Catch: IOException -> L26 Throwable -> L37
    L26:
        e = move-exception;
        throw new C1670e8(e);     // Catch: Throwable -> L37
    L29:
        A0C(r4);     // Catch: Throwable -> L37
        this.A06.A0I();     // Catch: IOException -> L34 Throwable -> L37
        notifyAll();     // Catch: Throwable -> L37
        monitor-exit(this);
        return;
    L34:
        e = move-exception;
        throw new C1670e8(e);     // Catch: Throwable -> L37
    L6:
        r3 = false;
    L37:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1673eB
    public final synchronized long A7k() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.A03 == true) goto L6;
        boolean r3 = true;
    L7:
        AbstractC1062Ln.A08(r3);     // Catch: Throwable -> L10
        long r4 = this.A00;     // Catch: Throwable -> L10
        monitor-exit(this);
        return r4;
    L6:
        r3 = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1673eB
    @MetaExoPlayerCustomization
    public final synchronized long A7m(String r4, long r5, long r7) {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.A03 == true) goto L6;
        boolean r3 = true;
    L7:
        AbstractC1062Ln.A08(r3);     // Catch: Throwable -> L16
        if (r7 != (-1)) goto L10;
        r7 = Long.MAX_VALUE;
    L10:
        C1690eS cachedContent = this.A06.A0C(r4);     // Catch: Throwable -> L16
        if (cachedContent == null) goto L13;
        long r6 = cachedContent.A02(r5, r7);     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);
        return r6;
    L13:
        r6 = -r7;
        goto L14
    L6:
        r3 = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1673eB
    public final synchronized InterfaceC1694eW A83(String r3) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.A03 == true) goto L6;
        boolean r4 = true;
    L7:
        AbstractC1062Ln.A08(r4);     // Catch: Throwable -> L10
        MG r5 = this.A06.A0E(r3);     // Catch: Throwable -> L10
        monitor-exit(this);
        return r5;
    L6:
        r4 = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1673eB
    public final synchronized void AIv(C1683eL r4) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.A03 == true) goto L6;
        boolean r3 = true;
    L7:
        AbstractC1062Ln.A08(r3);     // Catch: Throwable -> L10
        C1690eS r5 = (C1690eS) AbstractC1062Ln.A01(this.A06.A0C(r4.A04));     // Catch: Throwable -> L10
        r5.A07(r4.A02);     // Catch: Throwable -> L10
        this.A06.A0K(r5.A02);     // Catch: Throwable -> L10
        notifyAll();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        r3 = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1673eB
    public final synchronized void AJm(String r3) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.A03 == true) goto L6;
        boolean r4 = true;
    L7:
        AbstractC1062Ln.A08(r4);     // Catch: Throwable -> L13
        Iterator<C1683eL> r5 = A0I(r3).iterator();     // Catch: Throwable -> L13
    L9:
        if (r5.hasNext() == false) goto L11;
        A0A(r5.next());     // Catch: Throwable -> L13
        goto L9
    L11:
        monitor-exit(this);
        return;
    L6:
        r4 = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1673eB
    public final synchronized void AJn(C1683eL r3) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.A03 == true) goto L6;
        boolean r4 = true;
    L7:
        AbstractC1062Ln.A08(r4);     // Catch: Throwable -> L10
        A0A(r3);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        r4 = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1673eB
    public final synchronized File ALS(String r11, long lastTouchTimestamp, long r14) throws C1670e8 {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.A03 == true) goto L6;
        boolean r3 = true;
    L7:
        AbstractC1062Ln.A08(r3);     // Catch: Throwable -> L16
        A08();     // Catch: Throwable -> L16
        C1690eS r4 = this.A06.A0C(r11);     // Catch: Throwable -> L16
        AbstractC1062Ln.A01(r4);     // Catch: Throwable -> L16
        AbstractC1062Ln.A08(r4.A0B(lastTouchTimestamp, r14));     // Catch: Throwable -> L16
        if (this.A07.exists() == true) goto L10;
        A0F(this.A07);     // Catch: Throwable -> L16
        A06();     // Catch: Throwable -> L16
    L10:
        this.A04.AHD(this, r11, lastTouchTimestamp, r14);     // Catch: Throwable -> L16
        File r5 = new File(this.A07, Integer.toString(this.A09.nextInt(10)));     // Catch: Throwable -> L16
        if (r5.exists() == true) goto L13;
        A0F(r5);     // Catch: Throwable -> L16
    L13:
        long r8 = System.currentTimeMillis();     // Catch: Throwable -> L16
        File r6 = ME.A04(r5, r4.A01, lastTouchTimestamp, r8);     // Catch: Throwable -> L16
        monitor-exit(this);
        return r6;
    L6:
        r3 = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1673eB
    public final synchronized C1683eL ALU(String r3, long r4, long r5, EnumC1671e9 r7) throws InterruptedException, C1670e8 {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.A03 == true) goto L6;
        boolean r6 = true;
    L7:
        AbstractC1062Ln.A08(r6);     // Catch: Throwable -> L14
        A08();     // Catch: Throwable -> L14
    L8:
        C1683eL span = ALV(r3, r4, r5, r7);     // Catch: Throwable -> L14
        if (span != null) goto L12;
        wait();     // Catch: Throwable -> L14
        goto L8
    L12:
        monitor-exit(this);
        return span;
    L6:
        r6 = false;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1673eB
    public final synchronized ME ALV(String r6, long r7, long r9, EnumC1671e9 r11) throws C1670e8 {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L4:
        if (this.A03 == true) goto L6;
        boolean r3 = true;
    L7:
        AbstractC1062Ln.A08(r3);     // Catch: Throwable -> L19
        A08();     // Catch: Throwable -> L19
        ME r4 = A03(r6, r7, r9);     // Catch: Throwable -> L19
        if (r4.A05 == false) goto L13;
        ME span = this.A06.A0C(r6).A05(r4, r4.A00, false);     // Catch: Throwable -> L19
        A0E(r4, span);     // Catch: Throwable -> L19
        monitor-exit(this);
        return span;
    L13:
        if (this.A06.A0D(r6).A0C(r7, r4.A01) == false) goto L16;
        monitor-exit(this);
        return r4;
    L16:
        monitor-exit(this);
        return null;
    L6:
        r3 = false;
        goto L7
    }
}
