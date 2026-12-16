package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0943Gt implements InterfaceC1810gQ {
    public static C0943Gt A01;
    public static byte[] A02;
    public static String[] A03;
    public static final String A04 = null;
    public final LinkedHashMap<String, C2218n8> A00;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 1);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A02 = new byte[]{19, 4, 31, 21, 29, 20, 14, 20, 9, 5, 3, 16, 2, 14, 26, 20, 8, 66, 99, 117, 114, 116, 105, 127, 99, 98, 38, 71, 98, 38, 84, 83, 85, 88, 70, 67, 88, 78, 67, 88, 76, 66, 94};
    }

    static {
        A03 = new String[]{"F9VPCRzHFTAYh6WHGcx0Jd90Enb3hSh2", "fH8nu2kqsRdgHbOq", "0ARAQCTuMPQjF7tJb0MjvB18yGPry4Qu", "N48QVONPfFEZdhqNPTKHT8FFB7x206Ht", "sPSH6DBrw2hyfCGwQm6LEVZ2ITL2jpSj", "gRA8laRbRDS4iSEHtkOaasMfi52gbS0", "x", "ATQcDE"};
        A02();
        A04 = C0943Gt.class.getSimpleName();
    }

    public C0943Gt() {
        this.A00 = new LinkedHashMap();
    }

    public static C0943Gt A00() {
        C0943Gt r3 = A01;
        if (A03[3].charAt(18) != 'K') goto L5;
        A03[1] = "1qA3QfWMYYAsctqz";
        if (r3 != null) goto L9;
        A01 = new C0943Gt();
    L9:
        C0943Gt r4 = A01;
        String[] r5 = A03;
        String r6 = r5[5];
        String r7 = r5[6];
        if (r6.length() == r7.length()) goto L14;
        A03[3] = "jddXnAGVDmATkeoPPEKFEO5X5Iu6IeIG";
        return r4;
    L14:
        throw new RuntimeException();
    L5:
        throw new RuntimeException();
    }

    public final InterfaceC1791g7 A03(String r3) {
        C2218n8 adRecord = this.A00.get(r3);
        if (adRecord != null) goto L5;
        return null;
    L5:
        return adRecord.A00;
    }

    public final C2218n8 A04(String r3) {
        return this.A00.get(r3);
    }

    public final C2218n8 A05(String r3, Messenger r4, String r5) {
        C2218n8 r6 = new C2218n8(r3, r4, r5);
        this.A00.put(r3, r6);
        return r6;
    }

    public final void A06() {
        Iterator<Map.Entry<String, C2218n8>> r4 = this.A00.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L13;
        Map.Entry<String, C2218n8> r3 = r4.next();
        if (A03[0].charAt(11) == 'O') goto L12;
        A03[1] = "vlvRe5nph1i3Qvfj";
        InterfaceC1791g7 r5 = r3.getValue().A00;
        if (r5 == null) goto L10;
        r5.destroy();
    L10:
        r4.remove();
        goto L4
    L12:
        throw new RuntimeException();
    }

    public final void A07(int r6, String r7, Bundle r8, Messenger r9) {
        Message r4 = Message.obtain(null, r6);     // Catch: RemoteException -> L9
        if (r7 == null) goto L6;
        r4.getData().putString(A01(30, 13, 6), r7);     // Catch: RemoteException -> L9
    L6:
        if (r8 == null) goto L8;
        r4.getData().putBundle(A01(0, 17, 80), r8);     // Catch: RemoteException -> L9
    L8:
        r9.send(r4);     // Catch: RemoteException -> L9
        return;
    L9:
        if (r7 == null) goto L15;
        A08(r7);
        return;
    }

    public final void A08(String r6) {
        C2218n8 r4 = this.A00.get(r6);
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.A00 == null) goto L9;
        String r3 = A01(17, 13, 7) + r6;
        r4.A00.destroy();
        this.A00.remove(r6);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1810gQ
    public final void AFx(int r6, String r7, Bundle r8) {
        C2218n8 adRecord = A04(r7);
        if (adRecord == null) goto L5;
        A07(r6, r7, r8, adRecord.A02);
    L5:
        HashSet r4 = new HashSet();
        Iterator<Map.Entry<String, C2218n8>> r3 = this.A00.entrySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L11;
        C2218n8 r5 = r3.next().getValue();
        Message r9 = Message.obtain(null, 3);     // Catch: RemoteException -> L10
        r5.A02.send(r9);     // Catch: RemoteException -> L10
    L10:
        r4.add(r5.A03);
        goto L7
    L11:
        Iterator r10 = r4.iterator();
    L13:
        if (r10.hasNext() == false) goto L15;
        A08((String) r10.next());
        goto L13
    }
}
