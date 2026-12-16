package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.File;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@MetaExoPlayerCustomization
public final class ME extends C1683eL {
    public static byte[] A00;
    public static String[] A01;
    public static final Pattern A02 = null;
    public static final Pattern A03 = null;
    public static final Pattern A04 = null;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static ME A00(File r12, long r13, long r15, C1692eU r17) {
        long r10 = r15;
        long r8 = r13;
        String r3 = r12.getName();
        if (r3.endsWith(A06(1, 7, 51)) == true) goto L8;
        r12 = A05(r12, r17);
        if (r12 != null) goto L7;
        return null;
    L7:
        r3 = r12.getName();
    L8:
        Matcher r4 = A04.matcher(r3);
        if (r4.matches() == true) goto L11;
        return null;
    L11:
        String r5 = r17.A0F(Integer.parseInt((String) AbstractC1062Ln.A01(r4.group(1))));
        if (r5 != null) goto L15;
        return null;
    L15:
        if (r8 != (-1)) goto L18;
        r8 = r12.length();
    L18:
        if (r8 != 0) goto L20;
        return null;
    L20:
        long r6 = Long.parseLong((String) AbstractC1062Ln.A01(r4.group(2)));
        if (r10 != (-9223372036854775807L)) goto L24;
        r10 = Long.parseLong((String) AbstractC1062Ln.A01(r4.group(3)));
    L24:
        return new ME(r5, r6, r8, r10, r12);
    }

    public static String A06(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        int r8 = r3[r7] ^ r6;
        String[] r9 = A01;
        String r10 = r9[6];
        String r11 = r9[2];
        if (r10.length() != r11.length()) goto L8;
        String[] r12 = A01;
        r12[3] = "Ts3WY6eF5JEGJnDZKyxqmKfGkyXOPSQH";
        r12[1] = "3uLJhb5CzQdeeBRXFU6Oy1dBtA7VgI52";
        r3[r7] = (byte) (r8 ^ 6);
        r7 = r7 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A07() {
        A00 = new byte[]{11, 27, 67, 6, 27, 80, 77, 90, 121, 15, 9, 12, 14, 123, 9, 15, 123, 67, 12, 14, 123, 9, 15, 123, 67, 12, 14, 123, 9, 81, 22, 123, 9, 66, 95, 72, 3, 101, 19, 21, 16, 18, 103, 21, 19, 103, 95, 16, 18, 103, 21, 19, 103, 95, 16, 18, 103, 21, 77, 9, 103, 21, 94, 67, 84, 31, 126, 8, 124, 68, 11, 9, 124, 14, 8, 124, 68, 11, 9, 124, 14, 8, 124, 68, 11, 9, 124, 14, 86, 19, 124, 14, 69, 88, 79, 4};
    }

    static {
        A01 = new String[]{"I4nb8GxG61c", "lWcZexrzZyPCwXa97JGbRx7RMJI9gKq1", "aakAI8mh6jqTIwflRhZ8D8Z0ceFTjQl", "vyRM5UEFF9IluSyRJ5unfvLfh1Lz04qO", "nBXQmVWORPT1", "tt93hsDHQxAndY2rD5XDN08ttdcn", "s8Ypc7mSdfoJt0WWWrUbzXXDxRiQzd3", "Gmc"};
        A07();
        A02 = Pattern.compile(A06(8, 29, 33), 32);
        A03 = Pattern.compile(A06(37, 29, 61), 32);
        A04 = Pattern.compile(A06(66, 30, 38), 32);
    }

    public ME(String r3, long r4, long r5, long r6, File r8) {
        super(r3, r4, r5, r6, r8);
    }

    public static ME A01(File r5, long r6, C1692eU r8) {
        return A00(r5, r6, -9223372036854775807L, r8);
    }

    public static ME A02(String r9, long r10) {
        return new ME(r9, r10, -1, -9223372036854775807L, null);
    }

    public static ME A03(String r9, long r10, long r12) {
        return new ME(r9, r10, r12, -9223372036854775807L, null);
    }

    public static File A04(File r4, int r5, long r6, long r8) {
        StringBuilder r3 = new StringBuilder().append(r5);
        String r7 = A06(0, 1, 35);
        return new File(r4, r3.append(r7).append(r6).append(r7).append(r8).append(A06(1, 7, 51)).toString());
    }

    public static File A05(File r11, C1692eU r12) {
        String r4 = null;
        String r6 = r11.getName();
        Matcher r3 = A03.matcher(r6);
        if (r3.matches() == false) goto L10;
        String r5 = r3.group(1);
        String[] r7 = A01;
        String filename = r7[3];
        String r8 = r7[1];
        if (filename.charAt(6) == r8.charAt(6)) goto L20;
        A01[4] = "ow8kvC";
        String key = (String) AbstractC1062Ln.A01(r5);
        r4 = N1.A0l(key);
    L8:
        if (r4 != null) goto L15;
        return null;
    L15:
        File r9 = (File) AbstractC1062Ln.A02(r11.getParentFile());
        int r10 = r12.A0B(r4);
        String key2 = r3.group(2);
        String key3 = (String) AbstractC1062Ln.A01(key2);
        long r13 = Long.parseLong(key3);
        String key4 = r3.group(3);
        String key5 = (String) AbstractC1062Ln.A01(key4);
        File r14 = A04(r9, r10, r13, Long.parseLong(key5));
        if (r11.renameTo(r14) == true) goto L18;
        return null;
    L18:
        return r14;
    L20:
        throw new RuntimeException();
    L10:
        Pattern r15 = A02;
        String key6 = A01[4];
        if (key6.length() == 5) goto L20;
        String[] r16 = A01;
        r16[3] = "S7mgE4wgu7RVVt6ksDuDtQLvooCgQXJY";
        r16[1] = "YrgFSEXA3Qgd65zP5V28q2MnJWVi9qqT";
        r3 = r15.matcher(r6);
        if (r3.matches() == false) goto L8;
        String key7 = r3.group(1);
        r4 = (String) AbstractC1062Ln.A01(key7);
        goto L8
    }

    public final ME A0D(File r10, long r11) {
        AbstractC1062Ln.A08(this.A05);
        return new ME(this.A04, this.A02, this.A01, r11, r10);
    }
}
