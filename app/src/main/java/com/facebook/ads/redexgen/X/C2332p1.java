package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2332p1 {
    public static byte[] A05;
    public static String[] A06;
    public static final Object A07 = null;
    public static final Map<String, String> A08 = null;
    public static final AtomicBoolean A09 = null;
    public final SharedPreferences A00;
    public final C2097lA A01;
    public final C2139lq A02;
    public final String A03;
    public final String A04;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 40);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        String[] r3 = A06;
        String r4 = r3[3];
        String r5 = r3[0];
        if (r4.length() == r5.length()) goto L7;
        A06[1] = "McQY2w52D3qLTV4IvOql";
        A05 = new byte[]{116, 114, 117, 99, 8, 92, 121, 119, 106, 121, 105, 80, 92, 94, 29, 82, 93, 87, 65, 92, 90, 87, 29, 69, 86, 93, 87, 90, 93, 84, 71, 87, 69, 84, 77, 82, 66, 93, 86, 82, 6, 4, 15, 4, 19, 8, 2};
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A06 = new String[]{"urwRhK0CK5UGRnO4iaICZFZb7qAlGy", "mzilr1wfe", "SZ9FDPGAkZBACw9tkVUtj7pHN9rS5abx", "dtKk7mnbAbd37arB17jMrf2UHdnm8GOF", "aS5", "gZFI9Tloea", "2aa2EaIeNK", "B3GaWiA9eOHa"};
        A04();
        A08 = new HashMap();
        A07 = new Object();
        A09 = new AtomicBoolean();
    }

    public C2332p1(C2097lA r5, String r6) {
        this.A01 = r5;
        this.A03 = r6;
        this.A02 = new C2139lq(this.A01, r6);
        this.A00 = AbstractC2299oU.A00(this.A01);
        this.A04 = A01(1, 4, 27) + r6 + A01(0, 1, 103) + this.A02.A06();
    }

    private final String A00() {
        return this.A00.getString(this.A04, null);
    }

    public static String A02(C2097lA r7, String r8) {
        PackageManager r3 = r7.getPackageManager();     // Catch: Exception -> L8
        if (r3 != null) goto L6;
        return null;
    L6:
        return C2391q0.A03(r3.getApplicationInfo(r8, 0).sourceDir);
    L8:
        e = move-exception;
        if (A09.compareAndSet(false, true) == false) goto L12;
        InterfaceC2127le r5 = r7.A08();
        int r4 = AbstractC2128lf.A1P;
        C2129lg r6 = new C2129lg(e);
        r5.ABz(A01(40, 7, 73), r4, r6);
    L12:
        return null;
    }

    public static String A03(String r3) {
        Object r4 = A07;
        monitor-enter(r4);
        String r5 = A08.get(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public final void A05() throws JSONException {
        String r4 = null;
        if (Build.VERSION.SDK_INT >= 31) goto L7;
        String r3 = A01(5, 1, 39);
        String checksumApiFingerprint = Build.VERSION.CODENAME;
        if (r3.equals(checksumApiFingerprint) == true) goto L7;
    L11:
        if (r4 != null) goto L17;
        C2097lA r5 = this.A01;
        String checksumApiFingerprint2 = this.A03;
        r4 = A02(r5, checksumApiFingerprint2);
    L13:
        Object r6 = A07;
        monitor-enter(r6);
        Map<String, String> r7 = A08;     // Catch: Throwable -> L23
        String checksumApiFingerprint3 = this.A03;     // Catch: Throwable -> L23
        r7.put(checksumApiFingerprint3, r4);     // Catch: Throwable -> L23
        monitor-exit(r6);     // Catch: Throwable -> L23
        SharedPreferences.Editor r8 = this.A00.edit();
        String checksumApiFingerprint4 = this.A04;
        r8.putString(checksumApiFingerprint4, r4).apply();
        return;
    L23:
        th = move-exception;
        throw th;
    L17:
        if (C2205mv.A1k(this.A01) == false) goto L13;
        C2097lA r9 = this.A01;
        String checksumApiFingerprint5 = this.A03;
        String r10 = A02(r9, checksumApiFingerprint5);
        String checksumApiFingerprint6 = A01(6, 5, 50);
        C2129lg r11 = new C2129lg(checksumApiFingerprint6);
        r11.A05(1);
        r11.A06(1);
        r11.A0A(false);
        JSONObject checksumsJson = new JSONObject();
        String checksumApiFingerprint7 = A01(30, 5, 12);
        checksumsJson.put(checksumApiFingerprint7, r4);
        String checksumApiFingerprint8 = A01(35, 5, 25);
        checksumsJson.put(checksumApiFingerprint8, r10);
        r11.A07(checksumsJson);
        InterfaceC2127le r12 = this.A01.A08();
        String legacyMd5 = A01(40, 7, 73);
        r12.AC0(legacyMd5, AbstractC2128lf.A1I, r11);
    L7:
        if (C2205mv.A2r(this.A01) == false) goto L11;
        String r13 = A01(11, 19, 27);
        String checksumApiFingerprint9 = this.A02.A0B();
        if (r13.equals(checksumApiFingerprint9) == false) goto L11;
        C2097lA r14 = this.A01;
        String checksumApiFingerprint10 = this.A03;
        r4 = C2391q0.A01(r14, checksumApiFingerprint10);
        goto L11
    }

    public final void A06() {
        String r3 = A00();
        Object r4 = A07;
        monitor-enter(r4);
        Map<String, String> r5 = A08;     // Catch: Throwable -> L7
        String storedFingerprint = this.A03;     // Catch: Throwable -> L7
        r5.put(storedFingerprint, r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
