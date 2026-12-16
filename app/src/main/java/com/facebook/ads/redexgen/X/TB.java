package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class TB extends SQLiteOpenHelper implements ND {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 18);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{63, 86, 89, 63, 90, 71, 86, 76, 75, 76, 63, 95, 73, 84, 75, 59, 92, 107, 107, 118, 107, 57, 124, 97, 124, 122, 108, 109, 112, 119, 126, 57, 31, 13, 8, 45, 56, 45, 46, 45, 63, 41, 28, 62, 35, 58, 37, 40, 41, 62, 28, 1, 22, 9, 21, 24, 0, 28, 11, 38, 16, 23, 13, 28, 11, 23, 24, 21, 87, 29, 27, 7, 8, 4, 12, 110, 108, 113, 116, 105, 120, 66, 112, 124, 110, 105, 120, 111, 83, 81, 76, 73, 84, 69, 127, 83, 69, 81, 85, 69, 78, 67, 69, 18, 31, 22, 3};
    }

    public TB(Context r7) {
        super(r7.getApplicationContext(), A00(50, 21, 107), null, 1);
    }

    public static void A02(SQLiteDatabase r16) {
        Cursor r5 = r16.query(A00(75, 13, 15), new String[]{A00(103, 4, 116), A00(71, 4, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE)}, null, null, null, null, null);
    L24:
        if (r5.moveToNext() == false) goto L11;
        String r6 = r5.getString(0);     // Catch: Throwable -> L14
        String r4 = r5.getString(1);     // Catch: Throwable -> L14
        if (A00(88, 15, 50).equals(r4) == true) goto L24;
        String r7 = A00(11, 5, 9) + r6 + A00(0, 11, 13) + r4;     // Catch: Throwable -> L14
        r16.execSQL(r7);     // Catch: SQLException -> L9 Throwable -> L14
    L9:
        e = move-exception;
        String type = A00(32, 18, 94);     // Catch: Throwable -> L14
        MV.A08(type, A00(16, 16, 11) + r7, e);     // Catch: Throwable -> L14
        goto L24
    L11:
        if (r5 == null) goto L32;
        r5.close();
        return;
    L32:
        return;
    L14:
        th = move-exception;
        if (r5 != null) goto L20;
    L19:
        throw th;
    L20:
        r5.close();     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        th.addSuppressed(th);
        goto L19
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase r3) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase r3, int r4, int r5) {
        A02(r3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase r3, int r4, int r5) {
    }
}
