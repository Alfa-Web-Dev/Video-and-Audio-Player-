package com.facebook.ads.redexgen.X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class MI implements InterfaceC1691eT {
    public static byte[] A04;
    public static String[] A05;
    public static final String[] A06 = null;
    public String A00;
    public String A01;
    public final SparseArray<C1690eS> A02;
    public final ND A03;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 60);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A04 = new byte[]{57, 20, 85, 88, 28, 117, 114, 104, 121, 123, 121, 110, 28, 108, 110, 117, 113, 125, 110, 101, 28, 119, 121, 101, 28, 114, 115, 104, 28, 114, 105, 112, 112, 16, 87, 89, 69, 28, 104, 121, 100, 104, 28, 114, 115, 104, 28, 114, 105, 112, 112, 16, 81, 89, 72, 93, 88, 93, 72, 93, 28, 126, 112, 115, 126, 28, 114, 115, 104, 28, 114, 105, 112, 112, 21, 16, 1, 22, 18, 7, 22, 115, 7, 18, 17, 31, 22, 115, 2, 20, 9, 22, 102, 18, 7, 4, 10, 3, 102, 15, 0, 102, 3, 30, 15, 21, 18, 21, 102, 122, 71, 80, 111, 83, 94, 70, 90, 77, 124, 94, 92, 87, 90, 118, 81, 91, 90, 71, 48, 61, 112, 125, 57, 36, 57, 38, 100, 106, 118, 115, 123, 106, 127, 122, 127, 106, 127};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1691eT
    public final void ABa(HashMap<String, C1690eS> r9, SparseArray<String> r10) throws IOException {
        if (this.A02.size() != 0) goto L6;
        boolean r3 = true;
    L5:
        AbstractC1062Ln.A08(r3);
    L28:
        e = move-exception;
        r9.clear();
        r10.clear();
        throw new NC(e);
    L8:
        if (NF.A00(this.A03.getReadableDatabase(), 1, (String) AbstractC1062Ln.A01(this.A00)) == 1) goto L15;
        SQLiteDatabase r4 = this.A03.getWritableDatabase();     // Catch: SQLiteException -> L28
        r4.beginTransactionNonExclusive();     // Catch: SQLiteException -> L28
        A04(r4);     // Catch: Throwable -> L11
        r4.setTransactionSuccessful();     // Catch: Throwable -> L11
        r4.endTransaction();     // Catch: SQLiteException -> L28
        goto L15
    L11:
        th = move-exception;
        r4.endTransaction();     // Catch: SQLiteException -> L28
        throw th;     // Catch: SQLiteException -> L28
    L15:
        Cursor r5 = A00();     // Catch: SQLiteException -> L28
    L31:
    L22:
        th = move-exception;
        if (r5 != null) goto L35;
    L27:
        throw th;     // Catch: SQLiteException -> L28
    L35:
        r5.close();     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        th.addSuppressed(th);     // Catch: SQLiteException -> L28
        goto L27
    L17:
        if (r5.moveToNext() == false) goto L19;
        C1690eS r6 = new C1690eS(r5.getInt(0), (String) AbstractC1062Ln.A01(r5.getString(1)), C1692eU.A03(new DataInputStream(new ByteArrayInputStream(r5.getBlob(2)))));     // Catch: Throwable -> L22
        r9.put(r6.A02, r6);     // Catch: Throwable -> L22
        r10.put(r6.A01, r6.A02);     // Catch: Throwable -> L22
    L19:
        if (r5 == null) goto L40;
        r5.close();     // Catch: SQLiteException -> L28
        return;
    L40:
        return;
    L6:
        r3 = false;
        goto L5
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1691eT
    public final void ALd(HashMap<String, C1690eS> r4) throws IOException {
        if (this.A02.size() != 0) goto L24;
        return;
    L24:
        SQLiteDatabase r3 = this.A03.getWritableDatabase();     // Catch: SQLException -> L19
        r3.beginTransactionNonExclusive();     // Catch: SQLException -> L19
        int r5 = 0;
    L22:
    L16:
        th = move-exception;
        r3.endTransaction();     // Catch: SQLException -> L19
        throw th;     // Catch: SQLException -> L19
    L7:
        if (r5 >= this.A02.size()) goto L13;
        C1690eS r6 = this.A02.valueAt(r5);     // Catch: Throwable -> L16
        if (r6 != null) goto L11;
        A05(r3, this.A02.keyAt(r5));     // Catch: Throwable -> L16
    L12:
        r5 = r5 + 1;     // Catch: Throwable -> L16
        goto L22
    L11:
        A06(r3, r6);     // Catch: Throwable -> L16
        goto L12
    L13:
        r3.setTransactionSuccessful();     // Catch: Throwable -> L16
        this.A02.clear();     // Catch: Throwable -> L16
        r3.endTransaction();     // Catch: SQLException -> L19
        return;
    L19:
        e = move-exception;
        throw new NC(e);
    }

    static {
        A05 = new String[]{"sJQAW5c5DPGeqfaTKloN8HnIawjXSAi7", "KX8tDyuyKUtKLi0go8fNyrupbs1kyWcO", "rOe0dKhy42lcjNmavxerJTFhkIzZBp", "fD79gXVUMyuCIv3ecwHU41uCMZf4ujIb", "OnqJwKlm54vIppwdWOd4nJvD", "TaflJC8J4vUXfVc4i4WCvaJWCI", "BeOmvHuymbxF0RAS6IwRSQ2rHE", "Rx4KLI2DeSsKUt9swQyWGmycfOeiduN6"};
        A03();
        A06 = new String[]{A01(128, 2, 101), A01(136, 3, 51), A01(139, 8, 34)};
    }

    public MI(ND r3) {
        this.A03 = r3;
        this.A02 = new SparseArray();
    }

    private Cursor A00() {
        return this.A03.getReadableDatabase().query((String) AbstractC1062Ln.A01(this.A01), A06, null, null, null, null, null);
    }

    public static String A02(String r4) {
        return A01(109, 19, 3) + r4;
    }

    private void A04(SQLiteDatabase r5) throws NC {
        NF.A04(r5, 1, (String) AbstractC1062Ln.A01(this.A00), 1);
        A07(r5, (String) AbstractC1062Ln.A01(this.A01));
        r5.execSQL(A01(75, 13, 111) + this.A01 + A01(0, 1, 37) + A01(1, 74, 0));
    }

    private void A05(SQLiteDatabase r6, int r7) {
        String r4 = (String) AbstractC1062Ln.A01(this.A01);
        String[] r3 = {Integer.toString(r7)};
        r6.delete(r4, A01(130, 6, 37), r3);
    }

    private void A06(SQLiteDatabase r7, C1690eS r8) throws IOException {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        C1692eU.A09(r8.A03(), new DataOutputStream(r3));
        byte[] r4 = r3.toByteArray();
        ContentValues r5 = new ContentValues();
        Integer r6 = Integer.valueOf(r8.A01);
        r5.put(A01(128, 2, 101), r6);
        r5.put(A01(136, 3, 51), r8.A02);
        r5.put(A01(139, 8, 34), r4);
        r7.replaceOrThrow((String) AbstractC1062Ln.A01(this.A01), null, r5);
    }

    public static void A07(SQLiteDatabase r4, String r5) {
        r4.execSQL(A01(88, 21, 122) + r5);
    }

    public static void A08(ND r3, String r4) throws NC {
        String r5 = A02(r4);     // Catch: SQLException -> L9
        SQLiteDatabase writableDatabase = r3.getWritableDatabase();     // Catch: SQLException -> L9
        writableDatabase.beginTransactionNonExclusive();     // Catch: SQLException -> L9
        NF.A03(writableDatabase, 1, r4);     // Catch: Throwable -> L6
        A07(writableDatabase, r5);     // Catch: Throwable -> L6
        writableDatabase.setTransactionSuccessful();     // Catch: Throwable -> L6
        writableDatabase.endTransaction();     // Catch: SQLException -> L9
        return;
    L6:
        th = move-exception;
        writableDatabase.endTransaction();     // Catch: SQLException -> L9
        throw th;     // Catch: SQLException -> L9
    L9:
        e = move-exception;
        throw new NC(e);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1691eT
    public final void A6O() throws NC {
        A08(this.A03, (String) AbstractC1062Ln.A01(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1691eT
    public final boolean A71() throws NC {
        int r4 = NF.A00(this.A03.getReadableDatabase(), 1, (String) AbstractC1062Ln.A01(this.A00));     // Catch: SQLException -> L11
        if (A05[7].charAt(5) != 'I') goto L6;
        A05[0] = "dWmfIsrHdrS2YlTFWvlcEy75jPPsblzL";
        if (r4 == (-1)) goto L10;
        return true;
    L10:
        return false;
    L6:
        throw new RuntimeException();
    L11:
        e = move-exception;
        throw new NC(e);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1691eT
    public final void AAt(long r3) {
        this.A00 = Long.toHexString(r3);
        this.A01 = A02(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1691eT
    public final void AGl(C1690eS r4, boolean r5) {
        if (r5 == false) goto L5;
        this.A02.delete(r4.A01);
        return;
    L5:
        this.A02.put(r4.A01, null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1691eT
    public final void AHV(C1690eS r3) {
        this.A02.put(r3.A01, r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1691eT
    public final void ALc(HashMap<String, C1690eS> r4) throws IOException {
        SQLiteDatabase r3 = this.A03.getWritableDatabase();     // Catch: SQLException -> L13
        r3.beginTransactionNonExclusive();     // Catch: SQLException -> L13
        A04(r3);     // Catch: Throwable -> L10
        Iterator<C1690eS> r5 = r4.values().iterator();     // Catch: Throwable -> L10
    L5:
        if (r5.hasNext() == false) goto L7;
        A06(r3, r5.next());     // Catch: Throwable -> L10
        goto L5
    L7:
        r3.setTransactionSuccessful();     // Catch: Throwable -> L10
        this.A02.clear();     // Catch: Throwable -> L10
        r3.endTransaction();     // Catch: SQLException -> L13
        return;
    L10:
        th = move-exception;
        r3.endTransaction();     // Catch: SQLException -> L13
        throw th;     // Catch: SQLException -> L13
    L13:
        e = move-exception;
        throw new NC(e);
    }
}
