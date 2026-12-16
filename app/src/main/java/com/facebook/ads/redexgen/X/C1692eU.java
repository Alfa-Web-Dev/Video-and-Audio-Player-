package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.vungle.ads.internal.protos.Sdk;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@MetaExoPlayerCustomization
public final class C1692eU {
    public static byte[] A06;
    public static String[] A07;
    public InterfaceC1691eT A00;
    public InterfaceC1691eT A01;
    public final SparseArray<String> A02;
    public final SparseBooleanArray A03;
    public final SparseBooleanArray A04;
    public final HashMap<String, C1690eS> A05;

    public static String A04(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A06, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A07;
        if (r9[5].charAt(20) != r9[4].charAt(20)) goto L6;
        String[] r10 = A07;
        r10[5] = "MgLVgui2fPxNExckRiC5VXYbEawkpgwZ";
        r10[4] = "qGMfynRLhhDVceSncoRPVQigUZh8yRBE";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 65);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A07() {
        A06 = new byte[]{-31, -27, -13, -49, -29, -30, -29, -49, -16, -21, -29, -13, -43, -16, -31, -28, -28, -23, -18, -25, -118, -117, -16, 21, 29, 8, 19, 16, 11, -57, 29, 8, 19, 28, 12, -57, 26, 16, 33, 12, -31, -57, 23, 21, 23, 28, 25, 24, 19, 23, 35, 34, 40, 25, 34, 40, 19, 29, 34, 24, 25, 44, -30, 25, 44, 29};
    }

    static {
        A07 = new String[]{"uCLNqHbvUbwpkTMVOdq8Ax", "5gQ54", "yhjbU1", "eNcf7", "T0VlcLw5DR5PRhsfdvDAVu3stwC9yT9n", "4MdHmKt40ylS0JNbgRQnV7YVt1eOrGpS", "QCD5gpimh1JgBoNbXFIs8WNpeJpo1ZES", "jW155fMl75uIKo88X2q8iVtfsWToKp6t"};
        A07();
    }

    public C1692eU(ND r5, File r6, byte[] r7, boolean r8, boolean r9) {
        if (r5 != null) goto L5;
        if (r6 != null) goto L5;
        boolean r3 = false;
    L6:
        AbstractC1062Ln.A08(r3);
        this.A05 = new HashMap();
        this.A02 = new SparseArray();
        this.A04 = new SparseBooleanArray();
        this.A03 = new SparseBooleanArray();
        InterfaceC1691eT databaseStorage = null;
        if (r5 == null) goto L17;
        MI r4 = new MI(r5);
    L9:
        if (r6 == null) goto L11;
        databaseStorage = new MH(new File(r6, A04(42, 24, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE)), r7, r8);
    L11:
        if (r4 == null) goto L14;
        if (databaseStorage == null) goto L16;
        if (r9 == true) goto L14;
    L16:
        this.A01 = r4;
        this.A00 = databaseStorage;
        return;
    L14:
        InterfaceC1691eT legacyStorage = (InterfaceC1691eT) N1.A0f(databaseStorage);
        this.A01 = legacyStorage;
        this.A00 = r4;
        return;
    L17:
        r4 = null;
    L5:
        r3 = true;
        goto L6
    }

    public static int A00(SparseArray<String> idToKey) {
        int r3 = idToKey.size();
        if (r3 != 0) goto L12;
        int id = 0;
    L5:
        if (id >= 0) goto L10;
        id = 0;
    L7:
        if (id >= r3) goto L10;
        int size = idToKey.keyAt(id);
        if (id != size) goto L10;
        id = id + 1;
    L10:
        return id;
    L12:
        int size2 = r3 - 1;
        id = idToKey.keyAt(size2) + 1;
        goto L5
    }

    private C1690eS A01(String r5) {
        int r3 = A00(this.A02);
        C1690eS r4 = new C1690eS(r3, r5);
        this.A05.put(r5, r4);
        this.A02.put(r3, r5);
        this.A03.put(r3, true);
        this.A01.AHV(r4);
        return r4;
    }

    public static MG A02(DataInputStream r10) throws IOException {
        int r9 = r10.readInt();
        HashMap r8 = new HashMap();
        int nextBytesToRead = 0;
    L3:
        if (nextBytesToRead >= r9) goto L13;
        String r6 = r10.readUTF();
        int bytesRead = r10.readInt();
        if (bytesRead < 0) goto L11;
        int valueSize = 0;
        int i3 = Math.min(bytesRead, 10485760);
        byte[] r3 = N1.A07;
    L7:
        if (valueSize == bytesRead) goto L9;
        int size = valueSize + i3;
        r3 = Arrays.copyOf(r3, size);
        r10.readFully(r3, valueSize, i3);
        valueSize = valueSize + i3;
        int size2 = bytesRead - valueSize;
        i3 = Math.min(size2, 10485760);
        goto L7
    L9:
        r8.put(r6, r3);
        nextBytesToRead = nextBytesToRead + 1;
        goto L3
    L11:
        throw new IOException(A04(22, 20, 102) + bytesRead);
    L13:
        return new MG(r8);
    }

    public static /* synthetic */ MG A03(DataInputStream r3) throws IOException {
        return A02(r3);
    }

    public static Cipher A05() throws NoSuchPaddingException, NoSuchAlgorithmException {
        int r5 = N1.A02;
        String r3 = A04(0, 20, 95);
        if (r5 != 18) goto L7;
        return Cipher.getInstance(r3, A04(20, 2, 7));
    L7:
        return Cipher.getInstance(r3);
    }

    public static /* synthetic */ Cipher A06() throws NoSuchPaddingException, NoSuchAlgorithmException {
        return A05();
    }

    public static void A08(MG r3, DataOutputStream r4) throws IOException {
        Set<Map.Entry<String, byte[]>> r5 = r3.A06();
        r4.writeInt(r5.size());
        Iterator<Map.Entry<String, byte[]>> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        Map.Entry<String, byte[]> r7 = r6.next();
        r4.writeUTF(r7.getKey());
        byte[] r8 = r7.getValue();
        r4.writeInt(r8.length);
        r4.write(r8);
        goto L4
    }

    public static /* synthetic */ void A09(MG r3, DataOutputStream r4) throws IOException {
        A08(r3, r4);
    }

    public static boolean A0A(String r3) {
        return r3.startsWith(A04(42, 24, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE));
    }

    public final int A0B(String r3) {
        return A0D(r3).A01;
    }

    public final C1690eS A0C(String r3) {
        return this.A05.get(r3);
    }

    public final C1690eS A0D(String r3) {
        C1690eS cachedContent = this.A05.get(r3);
        if (cachedContent == null) goto L5;
        return cachedContent;
    L5:
        return A01(r3);
    }

    public final MG A0E(String r3) {
        C1690eS cachedContent = A0C(r3);
        if (cachedContent == null) goto L7;
        return cachedContent.A03();
    L7:
        return MG.A03;
    }

    public final String A0F(int r3) {
        return this.A02.get(r3);
    }

    public final Collection<C1690eS> A0G() {
        return Collections.unmodifiableCollection(this.A05.values());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A0H() {
        VM r3 = AbstractC07529j.A07(this.A05.keySet()).A0N();
    L4:
        if (r3.hasNext() == false) goto L6;
        A0K((String) r3.next());
        goto L4
    }

    public final void A0I() throws IOException {
        this.A01.ALd(this.A05);
        int r3 = this.A04.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        SparseArray<String> r5 = this.A02;
        int removedIdCount = this.A04.keyAt(r4);
        r5.remove(removedIdCount);
        r4 = r4 + 1;
        goto L3
    L5:
        this.A04.clear();
        this.A03.clear();
    }

    public final void A0J(long r5) throws IOException {
        this.A01.AAt(r5);
        if (this.A00 == null) goto L6;
        this.A00.AAt(r5);
    L6:
        if (this.A01.A71() == false) goto L8;
    L15:
        this.A01.ABa(this.A05, this.A02);
    L18:
        if (this.A00 == null) goto L21;
        this.A00.A6O();
        this.A00 = null;
        return;
    L21:
        return;
    L8:
        if (this.A00 == null) goto L15;
        if (this.A00.A71() == false) goto L15;
        InterfaceC1691eT r3 = this.A00;
        String[] r4 = A07;
        String r6 = r4[3];
        String r7 = r4[1];
        if (r6.length() != r7.length()) goto L14;
        String[] r8 = A07;
        r8[3] = "RJ3xR";
        r8[1] = "XYRnk";
        r3.ABa(this.A05, this.A02);
        this.A01.ALc(this.A05);
        goto L18
    L14:
        throw new RuntimeException();
    }

    public final void A0K(String r5) {
        C1690eS r3 = this.A05.get(r5);
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.A09() == true) goto L7;
        return;
    L7:
        if (r3.A0A() == false) goto L15;
        this.A05.remove(r5);
        int r4 = r3.A01;
        boolean r6 = this.A03.get(r4);
        this.A01.AGl(r3, r6);
        if (r6 == false) goto L12;
        this.A02.remove(r4);
        this.A03.delete(r4);
        return;
    L12:
        this.A02.put(r4, null);
        this.A04.put(r4, true);
        return;
    }

    public final void A0L(String r3, C1695eX r4) {
        C1690eS r5 = A0D(r3);
        if (r5.A0E(r4) == false) goto L6;
        this.A01.AHV(r5);
        return;
    }
}
