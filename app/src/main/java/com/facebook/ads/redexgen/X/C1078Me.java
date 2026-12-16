package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Me, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1078Me {
    public static C1078Me A04;
    public static byte[] A05;
    public static String[] A06;
    public int A00;
    public final Handler A01;
    public final Object A02;
    public final CopyOnWriteArrayList<WeakReference<InterfaceC1076Mc>> A03;

    public static String A04(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A05, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A06[5].length() == 7) goto L11;
        A06[2] = "Bluvv0UDsBk";
        if (r8 >= r3) goto L9;
        r7[r8] = (byte) ((r7[r8] ^ r6) ^ 3);
        r8 = r8 + 1;
        goto L3
    L9:
        return new String(r7);
    L11:
        throw new RuntimeException();
    }

    public static void A06() {
        A05 = new byte[]{76, 67, 73, 95, 66, 68, 73, 3, 67, 72, 89, 3, 78, 66, 67, 67, 3, 110, 98, 99, 99, 104, 110, 121, 100, 123, 100, 121, 116, 114, 110, 101, 108, 99, 106, 104, 23, 27, 26, 26, 17, 23, 0, 29, 2, 29, 0, 13};
    }

    static {
        A06 = new String[]{"mEW5y6tQgBlLQ4rgt2QB4HCAS2fxpgIG", "VqsbgZy2p0xuXF5umQ0gfrrN6x0Eekbd", "Bmw3Pw1335RLcrMFg2TWNb", "Zc4HXKGIskG3eSFiCTd6JF8MaUB3EDcr", "RGO9LS9P9", "l3mBAuRIeGoa9nGSP", "H9mL1Oixp6iNXbcIo6bTfZcsXpGSRa61", "5gSQxk5eg7uxcM6fRavmPv9iIicoQHPY"};
        A06();
    }

    public C1078Me(Context r5) {
        this.A01 = new Handler(Looper.getMainLooper());
        this.A03 = new CopyOnWriteArrayList();
        this.A02 = new Object();
        this.A00 = 0;
        IntentFilter r3 = new IntentFilter();
        r3.addAction(A04(0, 36, 46));
        r5.registerReceiver(new C1077Md(this, null), r3);
    }

    public static int A00(Context r3) {
        ConnectivityManager r4 = (ConnectivityManager) r3.getSystemService(A04(36, 12, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE));
        if (r4 != null) goto L24;
        return 0;
    L24:
        NetworkInfo networkInfo = r4.getActiveNetworkInfo();     // Catch: SecurityException -> L23
        if (networkInfo != null) goto L8;
        return 1;
    L8:
        if (networkInfo.isConnected() == true) goto L12;
        return 1;
    L12:
        switch(networkInfo.getType()) {
            case 0: goto L22;
            case 1: goto L19;
            case 2: goto L13;
            case 3: goto L13;
            case 4: goto L22;
            case 5: goto L22;
            case 6: goto L17;
            case 7: goto L13;
            case 8: goto L13;
            case 9: goto L15;
            default: goto L13;
        };
    L13:
        return 8;
    L15:
        return 7;
    L17:
        return 5;
    L19:
        return 2;
    L22:
        return A02(networkInfo);
    L23:
        return 0;
    }

    public static /* synthetic */ int A01(Context r3) {
        return A00(r3);
    }

    public static int A02(NetworkInfo r3) {
        switch(r3.getSubtype()) {
            case 1: goto L21;
            case 2: goto L21;
            case 3: goto L19;
            case 4: goto L19;
            case 5: goto L19;
            case 6: goto L19;
            case 7: goto L19;
            case 8: goto L19;
            case 9: goto L19;
            case 10: goto L19;
            case 11: goto L19;
            case 12: goto L19;
            case 13: goto L17;
            case 14: goto L19;
            case 15: goto L19;
            case 16: goto L4;
            case 17: goto L19;
            case 18: goto L12;
            case 19: goto L4;
            case 20: goto L7;
            default: goto L4;
        };
    L4:
        return 6;
    L17:
        return 5;
    L19:
        return 4;
    L21:
        return 3;
    L7:
        if (N1.A02 < 29) goto L10;
        return 9;
    L10:
        return 0;
    L12:
        if (A06[2].length() == 8) goto L16;
        A06[4] = "Ggw1XDwp8UJkd4yqvlov9Xxjbjv";
        return 2;
    L16:
        throw new RuntimeException();
    }

    public static synchronized C1078Me A03(Context r3) {
        monitor-enter(C1078Me.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (A04 != null) goto L7;
        A04 = new C1078Me(r3);     // Catch: Throwable -> L10
    L7:
        C1078Me r4 = A04;     // Catch: Throwable -> L10
        monitor-exit(C1078Me.class);
        return r4;
    }

    private void A05() {
        Iterator<WeakReference<InterfaceC1076Mc>> r4 = this.A03.iterator();
    L4:
        if (r4.hasNext() == false) goto L12;
        WeakReference<InterfaceC1076Mc> r3 = r4.next();
        if (A06[2].length() == 8) goto L11;
        A06[2] = "er9H7aBTxsQtRZ08fxnu9fkRyO3";
        WeakReference<InterfaceC1076Mc> r5 = r3;
        if (r5.get() != null) goto L4;
        this.A03.remove(r5);
        goto L4
    L11:
        throw new RuntimeException();
    }

    private void A07(int r4) {
        Object r3 = this.A02;
        monitor-enter(r3);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (this.A00 != r4) goto L8;
        monitor-exit(r3);     // Catch: Throwable -> L18
        return;
    L8:
        this.A00 = r4;     // Catch: Throwable -> L18
        monitor-exit(r3);     // Catch: Throwable -> L18
        Iterator<WeakReference<InterfaceC1076Mc>> r5 = this.A03.iterator();
    L12:
        if (r5.hasNext() == false) goto L17;
        WeakReference<InterfaceC1076Mc> r6 = r5.next();
        InterfaceC1076Mc r7 = r6.get();
        if (r7 != null) goto L15;
        this.A03.remove(r6);
        goto L12
    L15:
        r7.AG7(r4);
        goto L12
    }

    public static /* synthetic */ void A08(C1078Me r3, int r4) {
        r3.A07(r4);
    }

    public final int A09() {
        Object r3 = this.A02;
        monitor-enter(r3);
        int r4 = this.A00;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public final void A0A(final InterfaceC1076Mc r3) {
        A05();
        this.A03.add(new WeakReference(r3));
        this.A01.post(new MY(this, r3));
    }

    public final /* synthetic */ void A0B(InterfaceC1076Mc r3) {
        r3.AG7(A09());
    }
}
