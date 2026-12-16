package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0s, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C05670s implements Map, Serializable {
    public static byte[] A00 = null;
    public static String[] A01 = null;
    public static final C05670s A02 = null;
    public static final long serialVersionUID = 8246714829545688274L;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A01[5].charAt(30) != '8') goto L6;
        A01[5] = "mrV9kyACm2xpHM8eCjuIPl7hA10yrt8S";
        if (r8 >= r3) goto L11;
        r7[r8] = (byte) ((r7[r8] - r6) - 91);
        r8 = r8 + 1;
        goto L3
    L11:
        return new String(r7);
    L6:
        throw new RuntimeException();
    }

    private final Void A03(Object r4) {
        throw new UnsupportedOperationException(A01(0, 51, 108));
    }

    public static void A07() {
        A00 = new byte[]{22, 55, 44, 57, 40, 59, 48, 54, 53, -25, 48, 58, -25, 53, 54, 59, -25, 58, 60, 55, 55, 54, 57, 59, 44, 43, -25, 45, 54, 57, -25, 57, 44, 40, 43, -12, 54, 53, 51, 64, -25, 42, 54, 51, 51, 44, 42, 59, 48, 54, 53, 77, 56, 67, 76, 60, -35, -33};
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException(A01(0, 51, 108));
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object r4, Object r5) {
        throw new UnsupportedOperationException(A01(0, 51, 108));
    }

    @Override // java.util.Map
    public final void putAll(Map r4) {
        throw new UnsupportedOperationException(A01(0, 51, 108));
    }

    @Override // java.util.Map
    public final boolean remove(Object r4, Object r5) {
        throw new UnsupportedOperationException(A01(0, 51, 108));
    }

    static {
        A01 = new String[]{"7NhkmnJBrUjFOiPwmV46aWlHJ7MRJjVL", "U1LI2NCxqslKktqOW84xEiosdnIP6jgq", "7lfiVBIv3xViRBi1ic3NfxlxSgoybUfT", "dinAoGdhsGNlBia8EMdtZQOUU6yLLifn", "bGdf9OzUt52YhuZLalPyZpeaiXtKmBCs", "QHaTxu4Qnqps8SaJsbSsXAaponwmsq8v", "NY6wRbn5ZuVtH82xgLXMG2TJ8oEghtgU", "BqtUoqNSnVsmGwaf64IkwrbvHk4wyszZ"};
        A07();
        A02 = new C05670s();
    }

    public C05670s() {
    }

    private final int A00() {
        return 0;
    }

    private final Void A02(Object r3) {
        return null;
    }

    private final Collection A04() {
        return C05680t.A02;
    }

    private final Set<Map.Entry> A05() {
        return C05660r.A02;
    }

    private final Set<Object> A06() {
        return C05660r.A02;
    }

    private final boolean A08(Void r4) {
        C1g.A09(r4, A01(51, 5, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE));
        return false;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object r3) {
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsValue(Object r3) {
        if (0 != 0) goto L7;
        return false;
    L7:
        return A08(null);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry> entrySet() {
        return A05();
    }

    @Override // java.util.Map
    public final boolean equals(Object r3) {
        if ((r3 instanceof Map) == true) goto L5;
    L8:
        return false;
    L5:
        if (((Map) r3).isEmpty() == false) goto L8;
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object r3) {
        return A02(r3);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return 0;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Object> keySet() {
        return A06();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object r3) {
        A03(r3);
        throw null;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return A00();
    }

    public final String toString() {
        return A01(56, 2, 7);
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return A04();
    }
}
