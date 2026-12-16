package com.facebook.ads.redexgen.X;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1717eu {
    public static C1717eu A08;
    public static byte[] A09;
    public static String[] A0A;
    public static final String A0B = null;
    public String A00;
    public boolean A01;
    public final C1716et A02;
    public final C2097lA A03;
    public final String A04;
    public final CountDownLatch A05;
    public final CountDownLatch A06;
    public final Executor A07;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A09, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 69);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A09() {
        byte[] r3 = {114, 115, 97, 10, 31, 65, 68, 83, 99, 65, 80, 80, 73, 78, 71, 105, 78, 70, 79, 14, 84, 88, 84, 1, 3, 18, 18, 7, 6, 35, 6, 17, 76, 22, 26, 22, 37, 49, 38, 50, 54, 38, 45, 32, 58, 28, 32, 34, 51, 51, 42, 45, 36};
        if (A0A[0].charAt(25) == 's') goto L7;
        A0A[6] = "ekiMbk44dvQ4iEpOly1MsU0Tkyq5eij5";
        A09 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A0A = new String[]{"TOlR5WIHpQxnCrBDCJGIvboS5c1GP2eb", "1A072KPTjzB", "BhIKZU0mEosMUOfZes2VT64q11XJ2Uhn", "3eQHzZddeWPmYl0bNsvnb2WjxREMTE8a", "x", "3ukMDhdDleVgfGP2GHVzNRiRwZbG92ZS", "tXOxwX9vQ8QECIpzr41AiGeD6LbiHgO3", "feL0RS1gsJrC9VyxtC"};
        A09();
        A0B = C1717eu.class.getSimpleName();
    }

    public C1717eu(C2097lA r3, boolean r4, Executor r5, String r6) {
        this.A05 = new CountDownLatch(1);
        this.A06 = new CountDownLatch(1);
        this.A03 = r3.A02();
        this.A04 = r6;
        this.A02 = new C1716et();
        this.A00 = null;
        this.A07 = r5;
        if (r4 == false) goto L6;
        A0A();
        return;
    }

    public static /* synthetic */ C1716et A00(C1717eu r3) {
        return r3.A02;
    }

    public static synchronized C1717eu A01(C2097lA r5) {
        monitor-enter(C1717eu.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (A08 != null) goto L7;
        A08 = new C1717eu(r5, true, ExecutorC2433qh.A06, A03(0, 0, 103));     // Catch: Throwable -> L10
    L7:
        C1717eu r3 = A08;     // Catch: Throwable -> L10
        monitor-exit(C1717eu.class);
        return r3;
    }

    public static /* synthetic */ C2097lA A02(C1717eu r3) {
        return r3.A03;
    }

    private String A04(String r8) {
        String r6 = A03(0, 0, 103);
        monitor-enter(this);     // Catch: IOException -> L14 FileNotFoundException -> L16
        File r3 = new File(this.A03.getFilesDir(), r8);     // Catch: Throwable -> L11
        if (r3.exists() == true) goto L7;
    L9:
        monitor-exit(this);     // Catch: Throwable -> L11
    L18:
        return r6;
    L7:
        if (r3.length() <= 0) goto L9;
        FileInputStream r4 = new FileInputStream(r3);     // Catch: Throwable -> L11
        byte[] data = new byte[(int) r3.length()];     // Catch: Throwable -> L11
        r4.read(data);     // Catch: Throwable -> L11
        r4.close();     // Catch: Throwable -> L11
        String fileContent = A03(0, 5, 98);     // Catch: Throwable -> L11
        r6 = new String(data, fileContent);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: IOException -> L14 FileNotFoundException -> L16
    L16:
        e = move-exception;
        this.A03.A08().ABz(A03(36, 17, 6), AbstractC2128lf.A17, new C2129lg(e));
    L14:
        e = move-exception;
        this.A03.A08().ABz(A03(36, 17, 6), AbstractC2128lf.A19, new C2129lg(e));
        goto L18
    }

    public static /* synthetic */ CountDownLatch A05(C1717eu r3) {
        return r3.A05;
    }

    public static /* synthetic */ CountDownLatch A06(C1717eu r3) {
        return r3.A06;
    }

    private void A07() {
        String r4 = A03(36, 17, 6);
        this.A02.A08(A04(this.A04 + A03(23, 13, 39)));     // Catch: C2129lg -> L4 JSONException -> L6
        this.A02.A0A(A04(A03(5, 18, 101)));     // Catch: C2129lg -> L4 JSONException -> L6
    L11:
        return;
    L4:
        e = move-exception;
        A0M();
        this.A03.A08().ABz(r4, AbstractC2128lf.A18, e);
        return;
    L6:
        e = move-exception;
        A0M();
        this.A03.A08().ABz(r4, AbstractC2128lf.A1A, new C2129lg(e));
    }

    private void A08() {
        C1716et r3 = this.A02;
        monitor-enter(r3);
        String adsFrequencyCappingDataList = this.A02.A05().toString();     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        A0G(A0K(), adsFrequencyCappingDataList);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private final void A0A() {
        this.A07.execute(new M4(this));
    }

    public static /* synthetic */ void A0B(C1717eu r3) {
        r3.A07();
    }

    public static /* synthetic */ void A0C(C1717eu r3) {
        r3.A08();
    }

    public static /* synthetic */ void A0D(C1717eu r3, C1751fS r4, String r5, boolean r6) {
        r3.A0E(r4, r5, r6);
    }

    private synchronized void A0E(C1751fS r3, String r4, boolean r5) {
        monitor-enter(this);
        r3.A07(r5);     // Catch: Throwable -> L11
        if (r3.A08() == false) goto L6;
    L7:
        this.A02.A07(r4);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L6:
        if (r3.A09() == true) goto L7;
        this.A02.A09(r4);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    private void A0F(String r3) {
        File r4 = new File(this.A03.getFilesDir(), r3);
        if (r4.exists() == false) goto L6;
        r4.delete();
        return;
    }

    private final synchronized void A0G(String r5, String r6) {
        monitor-enter(this);
        A0H(this.A04 + A03(23, 13, 39), r5.getBytes());     // Catch: Throwable -> L6
        A0H(A03(5, 18, 101), r6.getBytes());     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private void A0H(String r6, byte[] r7) {
        monitor-enter(this);     // Catch: IOException -> L9 FileNotFoundException -> L11
        File file = new File(this.A03.getFilesDir(), r6);     // Catch: Throwable -> L6
        FileOutputStream fout = new FileOutputStream(file);     // Catch: Throwable -> L6
        fout.write(r7);     // Catch: Throwable -> L6
        fout.close();     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;     // Catch: IOException -> L9 FileNotFoundException -> L11
    L11:
        e = move-exception;
        this.A03.A08().ABz(A03(36, 17, 6), AbstractC2128lf.A17, new C2129lg(e));
        return;
    L9:
        e = move-exception;
        this.A03.A08().ABz(A03(36, 17, 6), AbstractC2128lf.A19, new C2129lg(e));
    }

    public static /* synthetic */ boolean A0I(C1717eu r3, String r4) {
        return r3.A0J(r4);
    }

    private boolean A0J(String r7) {
        boolean r5 = false;
        C1716et r3 = this.A02;     // Catch: JSONException -> L11
        monitor-enter(r3);     // Catch: JSONException -> L11
        r5 = this.A02.A05().get(r7) instanceof C1751fS;     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
    L13:
        return r5;
    L8:
        th = move-exception;
        throw th;     // Catch: JSONException -> L11
    L11:
        e = move-exception;
        this.A03.A08().ABz(A03(36, 17, 6), AbstractC2128lf.A1A, new C2129lg(e));
        goto L13
    }

    public final String A0K() {
        return this.A02.A04();
    }

    public final void A0L() {
        if (this.A01 == true) goto L5;
        return;
    L5:
        if (this.A00 == null) goto L9;
        String r3 = this.A00;
        this.A07.execute(new C1066Lr(this, r3));
        return;
    }

    public final synchronized void A0M() {
        monitor-enter(this);
        A0F(this.A04 + A03(5, 18, 101));     // Catch: Throwable -> L6
        A0F(this.A04 + A03(23, 13, 39));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void A0N(String r3) {
        if (this.A01 == true) goto L5;
        return;
    L5:
        this.A00 = r3;
        this.A07.execute(new C1073Lz(this, r3));
    }

    public final void A0O(JSONObject r3) {
        this.A01 = C2205mv.A1D(this.A03);
        if (this.A01 == true) goto L5;
        return;
    L5:
        this.A07.execute(new M0(this, r3));
    }
}
