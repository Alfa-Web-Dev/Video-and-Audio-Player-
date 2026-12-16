package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0K, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C0K<T extends Enum<T>> extends AbstractC05490a<T> implements InterfaceC05640p<T>, Serializable {
    public static byte[] A01;
    public static String[] A02;
    public final T[] A00;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 27);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A01 = new byte[]{46, 15, 25, 15, 24, 3, 11, 6, 3, 16, 11, 30, 3, 5, 4, 74, 3, 25, 74, 25, 31, 26, 26, 5, 24, 30, 15, 14, 74, 28, 3, 11, 74, 26, 24, 5, 18, 19, 74, 5, 4, 6, 19, 66, 75, 66, 74, 66, 73, 83, 122, 113, 107, 109, 118, 122, 108};
    }

    static {
        A02 = new String[]{"g51k1HhHpYkj9VHfWZ", "EWWj4NKKEIgPKrjUtv88K0X8SPv0XOKR", "MYYix4VerB0hQ5oDwMWCCvMrCMkMejVr", "KXmmOsGIW251fyBFhdS6O0hRIquxh5d4", "FqRmXM6RsSdQrEmx7rTZy8IkaG5JdbxF", "xb9XSYIqlsKB21aN6AlwK9AyDPFMpn92", "G5eIpQ2zAIls9BeUM771c0Xq", "UoGRLNIkpvi"};
        A04();
    }

    public C0K(T[] r4) {
        C1g.A09(r4, A03(50, 7, 4));
        this.A00 = r4;
    }

    private final int A00(T r4) {
        C1g.A09(r4, A03(43, 7, 60));
        int r3 = r4.ordinal();
        if (((Enum) C0N.A01(this.A00, r3)) != r4) goto L5;
        return r3;
    L5:
        return -1;
    }

    private final int A01(T r4) {
        C1g.A09(r4, A03(43, 7, 60));
        return A00(r4);
    }

    private final T A02(int r3) {
        AbstractC05490a.A02.A03(r3, this.A00.length);
        return this.A00[r3];
    }

    private final boolean A05(T r4) {
        C1g.A09(r4, A03(43, 7, 60));
        Enum target = (Enum) C0N.A01(this.A00, r4.ordinal());
        if (target != r4) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC05730y
    public final int A0C() {
        return this.A00.length;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC05730y, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object r3) {
        if ((r3 instanceof Enum) == true) goto L7;
        return false;
    L7:
        return A05((Enum) r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC05490a, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r3) {
        return A02(r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC05490a, java.util.List
    public final /* bridge */ int indexOf(Object r3) {
        if ((r3 instanceof Enum) == true) goto L7;
        return -1;
    L7:
        return A00((Enum) r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC05490a, java.util.List
    public final /* bridge */ int lastIndexOf(Object r4) {
        if ((r4 instanceof Enum) == true) goto L6;
        return -1;
    L6:
        Enum r5 = (Enum) r4;
        if (A02[1].charAt(21) != '0') goto L9;
        String[] r3 = A02;
        r3[4] = "ilUmfbZBv6Y2f9PUf49wlGdNYrlD4EkR";
        r3[3] = "0YjmfpCo2P8nf50lJrNZDFbnB4C9VoXf";
        return A01(r5);
    L9:
        throw new RuntimeException();
    }

    private final void readObject(ObjectInputStream r4) {
        throw new InvalidObjectException(A03(0, 43, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE));
    }
}
