package com.facebook.ads.redexgen.X;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2107lK extends SQLiteOpenHelper {
    public static byte[] A01;
    public static String[] A02;
    public static final String A03 = null;
    public final C2106lJ A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 76);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A01 = new byte[]{17, 1, 101, 100, 103, 96, 116, 109, 117, 1, 17, 48, 61, 37, 52, 35, 81, 37, 48, 51, 61, 52, 81, 20, 7, 20, 31, 5, 2, 81, 48, 53, 53, 81, 50, 62, 61, 36, 60, 63, 81, 90, 127, 95, 122, 111, 122, 121, 122, 104, 126, 83, 126, 119, 107, 126, 105, 59, 120, 122, 117, 59, 117, 116, 111, 59, 121, 126, 59, 117, 110, 119, 119, 33, 55, 42, 53, 69, 49, 36, 39, 41, 32, 69, 44, 35, 69, 32, 61, 44, 54, 49, 54, 69, 6, 23, 4, 22, 13, 0, 22, 88, 90, 73, 79, 69, 73, 40, 110, 103, 122, 109, 97, 111, 102, 87, 99, 109, 113, 123, 40, 53, 40, 71, 70, 51, 124, 121, 110, 56, 110, 51, 121, 127};
    }

    static {
        A02 = new String[]{"JShIJu3JRfHt43ypO9GqFaXtQU", "Uet3LTw8rLJmru1DFWkYPrIPq9yjzQ4", "LBYTyoU1fD8w8O4ue", "ZxNu1nQjo2XkCjw5ERk40jWGoeLjYM9V", "VhJY3C97J7J84q76u4hEYHgB0g", "Ro8Wdk2EPx5GRn22XYsr1QjtSyjSX", "SdOPztDY16h0BPmxgfN82QFEWJhjV", "9YM807W9r6X84VXv6l9L7RtBJQk8UQ"};
        A02();
        A03 = C2107lK.class.getSimpleName();
    }

    public C2107lK(C0951Hb r4, C2106lJ r5) {
        super(r4, A01(r4), null, 4);
        if (r5 == null) goto L7;
        this.A00 = r5;
        return;
    L7:
        throw new IllegalArgumentException(A00(41, 32, 87));
    }

    public static String A01(C0951Hb r8) {
        Locale r7 = Locale.US;
        Object[] r3 = {A00(0, 0, 95)};
        String r4 = A00(Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, 8, 81);
        String r5 = String.format(r7, r4, r3);
        if (C2205mv.A2n(r8) == true) goto L5;
        return r5;
    L5:
        String defaultDbName = r8.getPackageName();
        String r6 = ProcessUtils.getProcessName(r8);
        if (defaultDbName.equals(r6) == false) goto L8;
    L11:
        return r5;
    L8:
        if (TextUtils.isEmpty(r6) == true) goto L11;
        String defaultDbName2 = String.format(Locale.US, r4, new Object[]{'_' + r6});
        return defaultDbName2;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase r5) {
        AbstractC2110lN[] r3 = this.A00.A0M();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        r3[r6].A09(r5);
        r6 = r6 + 1;
        goto L3
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase r5, int r6, int r7) {
        AbstractC2110lN[] r3 = this.A00.A0M();
        int r4 = r3.length;
        int r8 = 0;
    L3:
        if (r8 >= r4) goto L5;
        AbstractC2110lN r9 = r3[r8];
        r9.A0A(r5);
        r9.A09(r5);
        r8 = r8 + 1;
        goto L3
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase r4) {
        super.onOpen(r4);
        if (r4.isReadOnly() == true) goto L6;
        r4.execSQL(A00(101, 25, 68));
        return;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase r6, int r7, int r8) {
        if (r7 != 2) goto L10;
        if (r8 < 3) goto L10;
        String r3 = A00(73, 28, 41);
        if (A02[7].length() != 30) goto L8;
        A02[3] = "Uy0CZyDaBZXeJSQ63Y80hAJR5wsAelR7";
        r6.execSQL(r3);
        goto L10
    L8:
        throw new RuntimeException();
    L10:
        if (r7 <= 3) goto L12;
        return;
    L12:
        if (r8 < 4) goto L16;
        C2104lH r4 = C0950Ha.A02;
        r6.execSQL(A00(11, 30, 61) + r4.A01 + A00(0, 1, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) + r4.A02 + A00(1, 10, 109));
        return;
    }
}
