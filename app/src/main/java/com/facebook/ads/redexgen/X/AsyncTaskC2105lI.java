package com.facebook.ads.redexgen.X;

import android.os.AsyncTask;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class AsyncTaskC2105lI<T> extends AsyncTask<Void, Void, T> {
    public static byte[] A04;
    public static String[] A05;
    public EnumC2108lL A00;
    public final C0951Hb A01;
    public final AbstractC2109lM<T> A02;
    public final AbstractC2175mR<T> A03;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A04, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] - r6) - 116;
        if (A05[7].charAt(12) != 'P') goto L8;
        A05[6] = "VTML";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A02() {
        A04 = new byte[]{31, 28, 47, 28, 29, 28, 46, 32};
    }

    static {
        A05 = new String[]{"65r9CRdv0GoLRVNVjbjXzJK5P2ycj7FG", "0CWnyuhck9HOQgwCfxzQ09GVkx", "IEC2mc7xTTQi8lqWDODmms9jEFByhoZx", "6exEWFSZK9oTcnxcvUurXohDGqhdlb0H", "22QzghXqrFZ4DBGtDF", "dbvBYMdgslkBJuEWD9uCPJqFmtTt8cU5", "jZC4Ivj", "4jv2LQemXeCXPfpssPDUuPD2TleIiZzb"};
        A02();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.lI != com.facebook.ads.internal.database.AdDatabaseHelper$DatabaseQueryAsyncTask<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.lM != com.facebook.ads.internal.database.AdDatabaseQuery<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.mR != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<T> */
    public AsyncTaskC2105lI(C0951Hb r3, AbstractC2109lM<T> r4, AbstractC2175mR<T> r5) {
        this.A02 = r4;
        this.A03 = r5;
        this.A01 = r3;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.lI != com.facebook.ads.internal.database.AdDatabaseHelper$DatabaseQueryAsyncTask<T> */
    private final T A00(Void... r9) {
        if (AbstractC2313oi.A02(this) == false) goto L6;
        return null;
    L6:
        if (A05[6].length() == 11) goto L16;
        A05[2] = "4eGiZ19xQ4OxGjIavdFldPBRBlbWR0DL";
        T r6 = null;
        r6 = this.A02.A03();     // Catch: Exception -> L9 Throwable -> L12
        this.A00 = this.A02.A00();     // Catch: Exception -> L9 Throwable -> L12
    L20:
        return r6;
    L9:
        e = move-exception;
        this.A01.A08().ABz(A01(0, 8, 71), AbstractC2128lf.A0w, new C2129lg(e));     // Catch: Throwable -> L12
        this.A00 = EnumC2108lL.A09;     // Catch: Throwable -> L12
        return r6;
    L12:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return null;
    L16:
        throw new RuntimeException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.lI != com.facebook.ads.internal.database.AdDatabaseHelper$DatabaseQueryAsyncTask<T> */
    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Void[] r4) {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return null;
    L11:
        return A00(r4);
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return null;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.lI != com.facebook.ads.internal.database.AdDatabaseHelper$DatabaseQueryAsyncTask<T> */
    @Override // android.os.AsyncTask
    public final void onPostExecute(T result) {
        if (AbstractC2313oi.A02(this) == false) goto L14;
        return;
    L14:
    L11:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return;
    L7:
        if (this.A00 != null) goto L9;
        this.A03.A02(result);     // Catch: Throwable -> L11
        return;
    L9:
        this.A03.A01(this.A00.A03(), this.A00.A04());     // Catch: Throwable -> L11
    }
}
