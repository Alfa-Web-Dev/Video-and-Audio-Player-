package com.facebook.ads.redexgen.X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.AsyncTask;
import android.os.Looper;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2106lJ {
    public static byte[] A04;
    public static String[] A05;
    public static final String A06 = null;
    public static final Lock A07 = null;
    public static final Lock A08 = null;
    public static final ReentrantReadWriteLock A09 = null;
    public SQLiteOpenHelper A00;
    public final C0951Hb A01;
    public final C0950Ha A02;
    public final HZ A03;

    public static String A05(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A04, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A05[3].charAt(0) != '1') goto L6;
        String[] r9 = A05;
        r9[0] = "6YOEgEHO6bjbd5au9bSAefu6W5tI3Dak";
        r9[6] = "kgOgsYcmlOEy6T8oxoaixHiO6WRSp1D2";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) + NetError.ERR_PROXY_AUTH_UNSUPPORTED);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A07() {
        A04 = new byte[]{-31, -2, -31, -81, -51, -81, -50, -11, 22, 40, 24, -67, -29, -17, -20, -22, -67, -44, -2, 3, -3, 2, -44, -108, -64, -67, -63, -67, -56, -108, -106, -59, -60, -106, -35, 12, 15, 1, 2, 15, -35, -1, 22, -35, -42, 9, -5, 10, -42, -98, -43, -58, -61, -48, -61, -98, -49, -43, -46, -58, 11, 3, -54, -52, 22, 52, 65, 65, 66, 71, -13, 54, 52, 63, 63, -13, 58, 56, 71, 23, 52, 71, 52, 53, 52, 70, 56, -13, 57, 69, 66, 64, -13, 71, 59, 56, -13, 40, 28, -13, 71, 59, 69, 56, 52, 55, -12, 33, 19, 26, 19, 17, 34, -18, 66, 61, 57, 51, 60, 65, -4, 39, 34, 22, 19, 38, 23, -14, 43, 40, 59, 40, 41, 40, 58, 44, 71, 88, 71, 80, 86, 85, -9, -14, -18, -24, -15, -10};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0J() {
        monitor-enter(this);
        int r3 = 0;
    L4:
        if (r3 >= A0M().length) goto L7;
        r3 = r3 + 1;     // Catch: Throwable -> L11
        goto L4
    L7:
        if (this.A00 == null) goto L9;
        this.A00.close();     // Catch: Throwable -> L11
        this.A00 = null;     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    static {
        A05 = new String[]{"qJOvsPrm5BQkhL6wLJahauzjA45r7dQz", "hfx8x2hkXgxq19RSFkkqiaOe1zMy03Qo", "bV5o7GaQth4ZZOPd4LFtWwXjKNVB8lua", "1EyYFmGpmEhL9EWyl0I1ptwRPtnJxpez", "F", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "plO80lk7YnGQvaXazMopbLIwOg8MB0TR", "EzLFA06L6a2SQhX4934tm7serJXXg4XA"};
        A07();
        StringBuilder r3 = new StringBuilder().append(A05(107, 14, 91)).append(HZ.A02.A01);
        String r4 = A05(58, 2, 51);
        StringBuilder r5 = r3.append(r4);
        String r6 = A05(142, 6, 16);
        StringBuilder r7 = r5.append(r6);
        String r8 = A05(60, 1, 106);
        StringBuilder r9 = r7.append(r8).append(HZ.A01.A01).append(r4);
        String r10 = A05(136, 6, 111);
        A06 = r9.append(r10).append(r8).append(C0950Ha.A04.A01).append(r4).append(r10).append(r8).append(C0950Ha.A05.A01).append(r4).append(r10).append(r8).append(C0950Ha.A0A.A01).append(r4).append(r10).append(r8).append(C0950Ha.A08.A01).append(r4).append(r10).append(r8).append(C0950Ha.A07.A01).append(r4).append(r10).append(r8).append(C0950Ha.A06.A01).append(r4).append(r10).append(r8).append(C0950Ha.A03.A01).append(r4).append(r10).append(r8).append(C0950Ha.A02.A01).append(A05(11, 6, 42)).append(r10).append(A05(17, 6, 65)).append(r6).append(A05(30, 4, 3)).append(r10).append(r8).append(C0950Ha.A09.A01).append(A05(0, 3, 78)).append(r6).append(r8).append(HZ.A02.A01).append(A05(34, 10, 74)).append(r10).append(r8).append(C0950Ha.A08.A01).append(A05(7, 4, 98)).toString();
        A09 = new ReentrantReadWriteLock();
        A07 = A09.readLock();
        A08 = A09.writeLock();
    }

    public C2106lJ(C0951Hb r3) {
        this.A01 = r3;
        this.A03 = new HZ(this);
        this.A02 = new C0950Ha(this);
    }

    private synchronized SQLiteDatabase A00() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 != null) goto L6;
        this.A00 = new C2107lK(this.A01, this);     // Catch: Throwable -> L9
    L6:
        SQLiteDatabase r3 = this.A00.getWritableDatabase();     // Catch: Throwable -> L9
        monitor-exit(this);
        return r3;
    }

    private synchronized SQLiteDatabase A01() {
        monitor-enter(this);
        SQLiteException e3 = null;
        int r3 = 0;
    L5:
        if (r3 >= 10) goto L13;
        SQLiteDatabase r4 = A00();     // Catch: SQLiteException -> L7 Throwable -> L15
        monitor-exit(this);
        return r4;
    L7:
        e3 = e;
        Thread.sleep(100);     // Catch: InterruptedException -> L18 Throwable -> L15
    L15:
        exceptionThrown = move-exception;
        throw exceptionThrown;
    L10:
        r3 = r3 + 1;
        goto L5
    L13:
        this.A01.A08().ABz(A05(128, 8, 84), AbstractC2128lf.A0v, new C2129lg(e3));     // Catch: Throwable -> L15
        throw e3;     // Catch: Throwable -> L15
    }

    public static /* synthetic */ C0951Hb A02(C2106lJ r3) {
        return r3.A01;
    }

    public static /* synthetic */ C0950Ha A03(C2106lJ r3) {
        return r3.A02;
    }

    public static /* synthetic */ HZ A04(C2106lJ r3) {
        return r3.A03;
    }

    public static /* synthetic */ Lock A06() {
        return A08;
    }

    public final int A08(int r7) {
        A08.lock();
        int r3 = A0E().delete(A05(136, 6, 111), C0950Ha.A02.A01 + A05(3, 4, 28), new String[]{String.valueOf(r7 - 1)});     // Catch: Throwable -> L6
        A08.unlock();
        return r3;
    L6:
        th = move-exception;
        A08.unlock();
        throw th;
    }

    public final Cursor A09() {
        A07.lock();
        Cursor r3 = this.A02.A0D();     // Catch: Throwable -> L6
        A07.unlock();
        return r3;
    L6:
        th = move-exception;
        A07.unlock();
        throw th;
    }

    public final Cursor A0A() {
        A07.lock();
        Cursor r3 = this.A02.A0E();     // Catch: Throwable -> L6
        A07.unlock();
        return r3;
    L6:
        th = move-exception;
        A07.unlock();
        throw th;
    }

    public final Cursor A0B() {
        A07.lock();
        Cursor r3 = this.A03.A0D();     // Catch: Throwable -> L6
        A07.unlock();
        return r3;
    L6:
        th = move-exception;
        A07.unlock();
        throw th;
    }

    public final Cursor A0C(int r6) {
        A07.lock();
        Cursor r3 = A0E().rawQuery(A06 + A05(23, 7, 1) + String.valueOf(r6), null);     // Catch: Throwable -> L6
        A07.unlock();
        return r3;
    L6:
        th = move-exception;
        A07.unlock();
        throw th;
    }

    public final Cursor A0D(String r3) {
        A07.lock();
        Cursor r4 = this.A02.A0F(r3);     // Catch: Throwable -> L6
        A07.unlock();
        return r4;
    L6:
        th = move-exception;
        A07.unlock();
        throw th;
    }

    public final SQLiteDatabase A0E() {
        if (Looper.myLooper() == Looper.getMainLooper()) goto L7;
        return A01();
    L7:
        throw new IllegalStateException(A05(64, 43, 96));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.lM != com.facebook.ads.internal.database.AdDatabaseQuery<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.mR != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<T> */
    public final <T> AsyncTask A0F(AbstractC2109lM<T> r4, AbstractC2175mR<T> r5) {
        return AbstractC2430qe.A00(ExecutorC2433qh.A07, new AsyncTaskC2105lI(this.A01, r4, r5), new Void[0]);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.mR != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
    public final AsyncTask A0G(final String r13, final int r14, final String r15, final double r16, final double r18, final String r20, final Map<String, String> data, AbstractC2175mR<String> r22) {
        return A0F(new C7B(this, r15, r13, r14, r16, r18, r20, data), r22);
    }

    public final void A0H() {
        A08.lock();
        this.A02.A0B();     // Catch: Throwable -> L6
        this.A03.A0B();     // Catch: Throwable -> L6
        A08.unlock();
        return;
    L6:
        th = move-exception;
        A08.unlock();
        throw th;
    }

    public final void A0I() {
        A08.lock();
        this.A03.A0F(this.A01);     // Catch: Throwable -> L6
        A08.unlock();
        return;
    L6:
        th = move-exception;
        A08.unlock();
        throw th;
    }

    public final boolean A0K(String r6) {
        A08.lock();
        boolean r4 = this.A02.A0H(r6);     // Catch: Throwable -> L10
        Lock r3 = A08;
        String[] r5 = A05;
        String r7 = r5[7];
        String r8 = r5[1];
        if (r7.charAt(23) != r8.charAt(23)) goto L7;
        String[] r9 = A05;
        r9[4] = "8";
        r9[5] = "N";
        r3.unlock();
        return r4;
    L7:
        throw new RuntimeException();
    L10:
        th = move-exception;
        A08.unlock();
        throw th;
    }

    public final boolean A0L(String r6) {
        A08.lock();
        StringBuilder r4 = new StringBuilder();     // Catch: SQLiteException -> L4
        r4.append(A05(Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 7, 95)).append(A05(136, 6, 111)).append(A05(44, 5, 67)).append(C0950Ha.A02.A01).append(A05(61, 1, 83)).append(C0950Ha.A02.A01).append(A05(56, 2, 49)).append(A05(49, 7, 11)).append(C0950Ha.A04.A01).append(A05(62, 2, 26));     // Catch: SQLiteException -> L4
        A0E().execSQL(r4.toString(), new String[]{r6});     // Catch: SQLiteException -> L4
        boolean r3 = true;
    L5:
        A08.unlock();
        return r3;
    L4:
        r3 = false;
        goto L5
    }

    public final AbstractC2110lN[] A0M() {
        return new AbstractC2110lN[]{this.A03, this.A02};
    }
}
