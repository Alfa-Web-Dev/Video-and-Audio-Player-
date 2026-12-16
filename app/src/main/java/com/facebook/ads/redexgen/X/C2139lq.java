package com.facebook.ads.redexgen.X;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2139lq {
    public static byte[] A02;
    public static String[] A03;
    public static final String A04 = null;
    public final C2097lA A00;
    public final String A01;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 84);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A02 = new byte[]{-17, -4, -14, 0, -3, -9, -14, -68, -2, -13, 0, -5, -9, 1, 1, -9, -3, -4, -68, -48, -41, -36, -46, -19, -49, -47, -47, -45, -31, -31, -41, -48, -41, -38, -41, -30, -25, -19, -31, -45, -32, -28, -41, -47, -45, -47, -49, -40, -49, -36, -45, -51, -13, -21, -14, -15, -24};
    }

    static {
        A03 = new String[]{"4UXivJ9bWzVmUKEORuimcsc25E9yHKjM", "eA36e27H2SQKTgfHA43cU1z3ajsDp04A", "C0QLMKXu1JepGMQqxbYq5t6gzwkqhJGP", "Vxu4w1TEkVm1YGegZeLuyUzWRGhVVehU", "9DWEeZJi13noDyT5Fh2XUwX4KzxcmXKd", "eTzqs10iSeQQ2KrnCOv26Mt4rNMbsJLV", "s8UczS0FAxqS0Axd9J", "JShALZiYLlnObKc6igiSgdntorMevFdl"};
        A02();
        A04 = Build.VERSION.RELEASE;
    }

    public C2139lq(C2097lA r3) {
        this(r3, null);
    }

    public C2139lq(C2097lA r3, String r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    private String A00() {
        if (this.A01 == null) goto L7;
        return this.A01;
    L7:
        if (Build.VERSION.SDK_INT < 23) goto L13;
        int r3 = 67108864;
    L9:
        PendingIntent r4 = PendingIntent.getActivity(this.A00, 0, new Intent(), r3);
        if (r4 == null) goto L12;
        String r5 = r4.getCreatorPackage();
        String[] r6 = A03;
        String r7 = r6[4];
        String r8 = r6[7];
        int r9 = r7.charAt(10);
        int flags = r8.charAt(10);
        if (r9 != flags) goto L17;
        String[] r10 = A03;
        r10[4] = "M2XECY7QMXn1FrH7rdbJ4411TvNMNnZf";
        r10[7] = "sSn4zkmjSjnaGqTVBa9HJwb0pjYj5M5c";
        return r5;
    L17:
        throw new RuntimeException();
    L12:
        return A01(0, 0, 80);
    L13:
        r3 = 0;
        goto L9
    }

    public final int A03() {
        return AbstractC2363pY.A01(this.A00);
    }

    public final int A04() {
        return this.A00.getPackageManager().getPackageInfo(A00(), 0).versionCode;
    L5:
        t = move-exception;
        InterfaceC2127le r5 = this.A00.A08();
        int r4 = AbstractC2128lf.A1M;
        C2129lg r3 = new C2129lg(t);
        r5.ABz(A01(45, 7, 22), r4, r3);
        return 0;
    }

    public final String A05() {
        ApplicationInfo r3 = this.A00.getPackageManager().getApplicationInfo(A00(), 0);     // Catch: Throwable -> L8
        CharSequence appLabel = this.A00.getPackageManager().getApplicationLabel(r3);     // Catch: Throwable -> L8
        if (appLabel == null) goto L11;
        if (appLabel.length() <= 0) goto L11;
        return appLabel.toString();
    L11:
        if (A03[6].length() != 18) goto L13;
        A03[6] = "1fZ6UIp0jk3A9Vyxip";
        return A01(0, 0, 80);
    L13:
        throw new RuntimeException();
    L8:
        th = move-exception;
        InterfaceC2127le r5 = this.A00.A08();
        int r4 = AbstractC2128lf.A1M;
        C2129lg r6 = new C2129lg(th);
        r5.ABz(A01(45, 7, 22), r4, r6);
        goto L11
    }

    public final String A06() {
        String r6 = null;
        r6 = this.A00.getPackageManager().getPackageInfo(A00(), 0).versionName;     // Catch: Throwable -> L4
    L7:
        if (TextUtils.isEmpty(r6) == true) goto L12;
        return r6;
    L12:
        return A01(0, 0, 80);
    L4:
        t = move-exception;
        InterfaceC2127le r5 = this.A00.A08();
        int r4 = AbstractC2128lf.A1M;
        C2129lg r3 = new C2129lg(t);
        String appVersionName = A01(45, 7, 22);
        r5.ACp(appVersionName, r4, r3);
        goto L7
    }

    public final String A07() {
        String bundleOverride = this.A00.A05().A7j();
        if (bundleOverride == null) goto L6;
        return bundleOverride;
    L6:
        return A00();
    }

    public final String A08() {
        TelephonyManager telephonyManager = (TelephonyManager) this.A00.getSystemService(A01(52, 5, 47));
        if (telephonyManager == null) goto L9;
        String operatorName = telephonyManager.getNetworkOperatorName();
        if (operatorName == null) goto L9;
        if (operatorName.length() <= 0) goto L9;
        return operatorName;
    L9:
        String[] r3 = A03;
        String r4 = r3[5];
        String r5 = r3[2];
        if (r4.charAt(29) != r5.charAt(29)) goto L12;
        A03[0] = "4uAFXpJjJNyMuVCL4IR188dhDRybrTml";
        return A01(0, 0, 80);
    L12:
        throw new RuntimeException();
    }

    public final String A09() {
        if (Build.MANUFACTURER == null) goto L13;
        int r3 = Build.MANUFACTURER.length();
        String[] r4 = A03;
        String r5 = r4[5];
        String r6 = r4[2];
        if (r5.charAt(29) != r6.charAt(29)) goto L7;
        A03[0] = "4KWcrXNI2CiMu5mhxtQIP5VVZPBJmlLQ";
        if (r3 <= 0) goto L13;
        return Build.MANUFACTURER;
    L7:
        throw new RuntimeException();
    L13:
        return A01(0, 0, 80);
    }

    public final String A0A() {
        if (Build.MODEL == null) goto L9;
        if (Build.MODEL.length() <= 0) goto L9;
        return Build.MODEL;
    L9:
        return A01(0, 0, 80);
    }

    public final String A0B() {
        String r3 = A00();     // Catch: Throwable -> L11
        if (r3 == null) goto L14;
        if (r3.length() < 0) goto L14;
        String installer_name = this.A00.getPackageManager().getInstallerPackageName(r3);     // Catch: Throwable -> L11
        if (installer_name == null) goto L14;
        if (installer_name.length() <= 0) goto L14;
        return installer_name;
    L14:
        return A01(0, 0, 80);
    L11:
        th = move-exception;
        InterfaceC2127le r5 = this.A00.A08();
        int r4 = AbstractC2128lf.A1M;
        C2129lg r6 = new C2129lg(th);
        r5.ACp(A01(45, 7, 22), r4, r6);
        goto L14
    }

    public final boolean A0C() {
        if (this.A00.checkCallingOrSelfPermission(A01(0, 45, 58)) != 0) goto L6;
        return true;
    L6:
        return false;
    }
}
