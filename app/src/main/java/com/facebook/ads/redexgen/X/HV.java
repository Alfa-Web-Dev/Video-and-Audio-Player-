package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.SharedPreferences;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class HV implements InterfaceC2114lR {
    public static byte[] A04;
    public static String[] A05;
    public Context A00;
    public C2111lO A01;
    public final InterfaceC2113lQ A02;
    public final AtomicBoolean A03;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A04 = new byte[]{107, 127, 96, 112, 124, 106, 123, 123, 102, 97, 104, 124, 112, 100, 106, 118};
    }

    static {
        A05 = new String[]{"D3PJ2GNcgNGI4MtKfCaHjqEOfdHoPcVQ", "EJL0aGmI3i0Imoz4UWgpTxwTxGm9WRxT", "tfWCUNw0WGkvc5ldnWfg2BDK3aY0ceq2", "VYnzwe", "FWw4Dif8pFGferaZg4Cc6MDYh6zRU5", "BYQArfMrHiqwTG3fAjpcYjBOCFZN2nO4", "ZJiZak5asVL", "k4pPkd4ODWsyAa7ylPFb6IMORyuDH4"};
        A03();
    }

    public HV(Context r3, InterfaceC2113lQ r4) {
        this.A03 = new AtomicBoolean(false);
        this.A00 = r3;
        this.A02 = r4;
        this.A01 = A00();
    }

    private C2111lO A00() {
        return C2111lO.A00(AbstractC2299oU.A00(this.A00).getString(A01(0, 16, 81), null));
    }

    private void A02() {
        this.A02.ADM(new HW(this));
    }

    public final void A04(String[] r6, Integer r7, Integer r8) {
        C2111lO r3 = new C2111lO(r6, r7, r8);
        C2111lO newSettings = this.A01;
        if (r3.equals(newSettings) == false) goto L5;
        return;
    L5:
        this.A01 = r3;
        this.A03.set(true);
        SharedPreferences r4 = AbstractC2299oU.A00(this.A00);
        if (A05[2].charAt(16) != 'n') goto L8;
        String[] r5 = A05;
        r5[7] = "txsFPtaRD11LyA3dzoyK5U0Vbdrctz";
        r5[4] = "NLpqiEYsaOJ6LGl2A1qehjxsg53G43";
        SharedPreferences.Editor r9 = r4.edit();
        C2111lO newSettings2 = this.A01;
        String r10 = newSettings2.A07();
        r9.putString(A01(0, 16, 81), r10).apply();
        return;
    L8:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2114lR
    public final C2111lO A8L() {
        A02();
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2114lR
    public final boolean ABP() {
        A02();
        if (this.A01 != null) goto L5;
        return false;
    L5:
        Set<String> r3 = C2205mv.A0Y(this.A00);
        String identifier = this.A01.A07();
        Iterator<String> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L12;
        if (identifier.contains(r4.next()) == false) goto L7;
        return true;
    L12:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2114lR
    public final boolean ALF() {
        A02();
        return this.A03.getAndSet(false);
    }
}
