package com.facebook.ads.redexgen.X;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9F, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C9F extends AbstractC07569n<String, List<String>> {
    public final Map<String, List<String>> A00;

    public C9F(Map<String, List<String>> headers) {
        this.A00 = headers;
    }

    private final List<String> A00(Object r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return (List) super.get(r3);
    }

    public static /* synthetic */ boolean A01(String r3) {
        if (r3 == null) goto L5;
        return true;
    L5:
        return false;
    }

    public static /* synthetic */ boolean A02(Map.Entry r3) {
        if (r3.getKey() == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1307Vo
    public final /* bridge */ /* synthetic */ Object A03() {
        return A05();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC07569n
    public final Map<String, List<String>> A05() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC07569n, java.util.Map
    public final boolean containsKey(Object r3) {
        if (r3 != null) goto L4;
    L7:
        return false;
    L4:
        if (super.containsKey(r3) == false) goto L7;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC07569n, java.util.Map
    public final boolean containsValue(Object r3) {
        return A06(r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC07569n, java.util.Map
    public final Set<Map.Entry<String, List<String>>> entrySet() {
        return VO.A07(super.entrySet(), new T5());
    }

    @Override // java.util.Map
    public final boolean equals(Object r3) {
        if (r3 != null) goto L4;
    L7:
        return false;
    L4:
        if (A07(r3) == false) goto L7;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC07569n, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object r3) {
        return A00(r3);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return A04();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC07569n, java.util.Map
    public final boolean isEmpty() {
        if (super.isEmpty() == false) goto L5;
        return true;
    L5:
        if (super.size() == 1) goto L7;
    L9:
        return false;
    L7:
        if (super.containsKey(null) == false) goto L9;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC07569n, java.util.Map
    public final Set<String> keySet() {
        return VO.A07(super.keySet(), new T6());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC07569n, java.util.Map
    public final int size() {
        return super.size() - (super.containsKey(null) ? 1 : 0);
    }
}
