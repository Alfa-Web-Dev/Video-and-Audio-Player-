package com.facebook.ads.redexgen.X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.media3.muxer.WebmConstants;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@MetaExoPlayerCustomization
public final class C1679eH {
    public static byte[] A02;
    public static final String[] A03 = null;
    public String A00;
    public final ND A01;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 72);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A02 = new byte[]{-99, -29, 41, 28, 40, 32, -37, 15, 0, 19, 15, -37, 11, 13, 4, 8, -4, 13, 20, -37, 6, 0, 20, -37, 9, 10, 15, -37, 9, 16, 7, 7, -25, 39, 32, 41, 34, 47, 35, -37, 4, 9, 15, 0, 2, 0, 13, -37, 9, 10, 15, -37, 9, 16, 7, 7, -25, 39, 28, 46, 47, 26, 47, 42, 48, 30, 35, 26, 47, 36, 40, 32, 46, 47, 28, 40, 43, -37, 4, 9, 15, 0, 2, 0, 13, -37, 9, 10, 15, -37, 9, 16, 7, 7, -28, -9, 6, -7, -11, 8, -7, -44, 8, -11, -10, 0, -7, -44, -11, 3, 0, 1, -47, 5, -14, -13, -3, -10, -47, -6, -9, -47, -10, 9, -6, 4, 5, 4, -47, -64, -13, -22, -53, -25, -36, -12, -32, -19, -66, -36, -34, -29, -32, -63, -28, -25, -32, -56, -32, -17, -36, -33, -36, -17, -36, -9, -20, -2, -1, -22, -1, -6, 0, -18, -13, -22, -1, -12, -8, -16, -2, -1, -20, -8, -5, -18, -25, -16, -23, -10, -22, 36, 23, 35, 27, 35, 22, 34, 26, -43, -14, -43, -12};
    }

    static {
        A03();
        String r4 = A01(175, 6, 58);
        String r3 = A01(155, 20, 67);
        A03 = new String[]{A01(WebmConstants.MkvEbmlElement.SAMPLING_FREQUENCY, 4, 110), r4, r3};
    }

    public C1679eH(ND r3) {
        this.A01 = r3;
    }

    private Cursor A00() {
        AbstractC1062Ln.A01(this.A00);
        return this.A01.getReadableDatabase().query(this.A00, A03, null, null, null, null, null);
    }

    public static String A02(String r4) {
        return A01(129, 26, 51) + r4;
    }

    public static void A04(SQLiteDatabase r4, String r5) {
        r4.execSQL(A01(108, 21, 105) + r5);
    }

    public final Map<String, C1678eG> A05() throws NC {
        Cursor r7 = A00();     // Catch: SQLException -> L16
        HashMap r3 = new HashMap(r7.getCount());     // Catch: Throwable -> L10
    L5:
        if (r7.moveToNext() == false) goto L7;
        r3.put((String) AbstractC1062Ln.A01(r7.getString(0)), new C1678eG(r7.getLong(1), r7.getLong(2)));     // Catch: Throwable -> L10
    L7:
        if (r7 == null) goto L9;
        r7.close();     // Catch: SQLException -> L16
    L9:
        return r3;
    L10:
        th = move-exception;
        if (r7 != null) goto L22;
    L15:
        throw th;     // Catch: SQLException -> L16
    L22:
        r7.close();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        th.addSuppressed(th);     // Catch: SQLException -> L16
    L16:
        e = move-exception;
        throw new NC(e);
    }

    public final void A06(long r6) throws NC {
        String r3 = Long.toHexString(r6);     // Catch: SQLException -> L11
        String hexUid = A02(r3);     // Catch: SQLException -> L11
        this.A00 = hexUid;     // Catch: SQLException -> L11
        if (NF.A00(this.A01.getReadableDatabase(), 2, r3) == 1) goto L10;
        SQLiteDatabase r4 = this.A01.getWritableDatabase();     // Catch: SQLException -> L11
        r4.beginTransactionNonExclusive();     // Catch: SQLException -> L11
        NF.A04(r4, 2, r3, 1);     // Catch: Throwable -> L7
        String hexUid2 = this.A00;     // Catch: Throwable -> L7
        A04(r4, hexUid2);     // Catch: Throwable -> L7
        StringBuilder r5 = new StringBuilder();     // Catch: Throwable -> L7
        String hexUid3 = A01(95, 13, 108);     // Catch: Throwable -> L7
        StringBuilder r7 = r5.append(hexUid3);     // Catch: Throwable -> L7
        String hexUid4 = this.A00;     // Catch: Throwable -> L7
        StringBuilder r8 = r7.append(hexUid4);     // Catch: Throwable -> L7
        String hexUid5 = A01(0, 1, 53);     // Catch: Throwable -> L7
        StringBuilder r9 = r8.append(hexUid5);     // Catch: Throwable -> L7
        String hexUid6 = A01(1, 94, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);     // Catch: Throwable -> L7
        String hexUid7 = r9.append(hexUid6).toString();     // Catch: Throwable -> L7
        r4.execSQL(hexUid7);     // Catch: Throwable -> L7
        r4.setTransactionSuccessful();     // Catch: Throwable -> L7
        r4.endTransaction();     // Catch: SQLException -> L11
        return;
    L7:
        th = move-exception;
        r4.endTransaction();     // Catch: SQLException -> L11
        throw th;     // Catch: SQLException -> L11
    L10:
        return;
    L11:
        e = move-exception;
        throw new NC(e);
    }

    public final void A07(String r6) throws NC {
        AbstractC1062Ln.A01(this.A00);
        this.A01.getWritableDatabase().delete(this.A00, A01(WebmConstants.MkvEbmlElement.FLAG_ENABLED, 8, 109), new String[]{r6});     // Catch: SQLException -> L5
        return;
    L5:
        e = move-exception;
        throw new NC(e);
    }

    public final void A08(String r6, long r7, long r9) throws NC {
        AbstractC1062Ln.A01(this.A00);
        SQLiteDatabase r4 = this.A01.getWritableDatabase();     // Catch: SQLException -> L5
        ContentValues r3 = new ContentValues();     // Catch: SQLException -> L5
        r3.put(A01(WebmConstants.MkvEbmlElement.SAMPLING_FREQUENCY, 4, 110), r6);     // Catch: SQLException -> L5
        r3.put(A01(175, 6, 58), Long.valueOf(r7));     // Catch: SQLException -> L5
        r3.put(A01(155, 20, 67), Long.valueOf(r9));     // Catch: SQLException -> L5
        r4.replaceOrThrow(this.A00, null, r3);     // Catch: SQLException -> L5
        return;
    L5:
        e = move-exception;
        throw new NC(e);
    }

    public final void A09(Set<String> r8) throws NC {
        AbstractC1062Ln.A01(this.A00);
        SQLiteDatabase r6 = this.A01.getWritableDatabase();     // Catch: SQLException -> L14
        r6.beginTransactionNonExclusive();     // Catch: SQLException -> L14
        Iterator<String> r5 = r8.iterator();     // Catch: Throwable -> L11
    L6:
        if (r5.hasNext() == false) goto L8;
        String r4 = r5.next();     // Catch: Throwable -> L11
        r6.delete(this.A00, A01(WebmConstants.MkvEbmlElement.FLAG_ENABLED, 8, 109), new String[]{r4});     // Catch: Throwable -> L11
        goto L6
    L8:
        r6.setTransactionSuccessful();     // Catch: Throwable -> L11
        r6.endTransaction();     // Catch: SQLException -> L14
        return;
    L11:
        th = move-exception;
        r6.endTransaction();     // Catch: SQLException -> L14
        throw th;     // Catch: SQLException -> L14
    L14:
        e = move-exception;
        throw new NC(e);
    }
}
