package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2385pu {
    public static byte[] A00;
    public static String[] A01;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 47);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A00 = new byte[]{-76, -8, -2, -8, -7, -22, -14, -76, -26, -11, -11, -76, -40, -6, -11, -22, -9, -6, -8, -22, -9, -77, -26, -11, -16, -109, -96, -2, -17, 2, -10, -52, -63, -70, -86, -89, 125, -124, 127, -120, -105, -107, -98, -107, -94, -103, -109, 5, 7, -30, -45, -31, -30, -101, -39, -45, -25, -31};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A08(String r8) {
        String r3 = System.getenv(A01(27, 4, 127));
        if (r3 != null) goto L5;
        return false;
    L5:
        String[] r6 = r3.split(A01(25, 1, 42));
        int r5 = r6.length;
        int r4 = 0;
    L6:
        if (r4 >= r5) goto L22;
        File r7 = new File(r6[r4]);
        if (r7.exists() == false) goto L11;
        if (r7.isDirectory() == false) goto L11;
        File[] r9 = r7.listFiles();
        if (r9 == null) goto L11;
        int r10 = r9.length;
        int r11 = 0;
    L16:
        if (r11 >= r10) goto L11;
        if (r9[r11].getName().equals(r8) == true) goto L19;
        r11 = r11 + 1;
        goto L16
    L19:
        return true;
    L11:
        r4 = r4 + 1;
        goto L6
    L22:
        return false;
    }

    static {
        A01 = new String[]{"Fo6fOQ0HsfRCx9yL67VckHygYzLCvQ6y", "riZa98GPY3AWbvMANKZcBcQCalEMJFPN", "xF93Q6Q84wP28NgbQeYEf1tSiFipj5la", "S1Y1MsvNK5D8hutCnbiwxRc7t2kGsxbE", "4KEw8B1iO7iJz6LKFlaUEil7rK", "9ZIqru89IY59Cmn5xddtyFRfmlsWf5Vx", "UXJRrEbADYCqrbNeMotiPdb4vjzmnMhB", "uyLj4bmIt"};
        A05();
    }

    public static EnumC2384pt A00(C2097lA r5) {
    L15:
        t = move-exception;
        InterfaceC2127le r6 = r5.A08();
        int r4 = AbstractC2128lf.A1M;
        C2129lg r3 = new C2129lg(t);
        r6.ABz(A01(40, 7, 1), r4, r3);
        return EnumC2384pt.A05;
    L3:
        if (A07() == false) goto L5;
    L10:
        boolean isRooted = true;
    L11:
        if (isRooted == false) goto L14;
        return EnumC2384pt.A04;
    L14:
        return EnumC2384pt.A06;
    L5:
        if (A06() == true) goto L10;
        if (A08(A01(47, 2, 99)) == true) goto L10;
        isRooted = false;
        goto L11
    }

    public static String A02(Context r6, String r7) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException, CertificateException {
        StringBuilder r5 = new StringBuilder();
        PackageManager pm = r6.getPackageManager();
        if (pm == null) goto L5;
        Signature[] r8 = pm.getPackageInfo(r7, 64).signatures;
        int r4 = r8.length;
        int r3 = 0;
    L7:
        if (r3 >= r4) goto L14;
        Signature r9 = r8[r3];
        String[] r10 = A01;
        String r11 = r10[3];
        String r12 = r10[1];
        if (r11.charAt(2) == r12.charAt(2)) goto L12;
        A01[0] = "2riYAheGk3Amb0xMR1UIKZqnGyXb5VAT";
        r5.append(C2391q0.A04(MessageDigest.getInstance(A01(31, 4, 74)).digest(A04(r9).getEncoded())));
        r5.append(A01(26, 1, 54));
        r3 = r3 + 1;
        goto L7
    L12:
        throw new RuntimeException();
    L14:
        return r5.toString();
    L5:
        return A01(0, 0, 21);
    }

    public static String A03(C2097lA r4, String r5) {
        return A02(r4, r5);
    L4:
        e = move-exception;
        InterfaceC2127le r6 = r4.A08();
        int r7 = AbstractC2128lf.A1M;
        C2129lg r3 = new C2129lg(e);
        r6.ABz(A01(40, 7, 1), r7, r3);
        return null;
    }

    public static PublicKey A04(Signature r3) throws CertificateException {
        return CertificateFactory.getInstance(A01(35, 5, 32)).generateCertificate(new ByteArrayInputStream(r3.toByteArray())).getPublicKey();
    }

    public static boolean A06() {
        String r3 = Build.TAGS;
        if (r3 == null) goto L8;
        String buildTags = A01(49, 9, 63);
        if (r3.contains(buildTags) == false) goto L8;
        return true;
    L8:
        return false;
    }

    public static boolean A07() {
        File superUserApk = new File(A01(0, 25, 86));
        return superUserApk.exists();
    }
}
