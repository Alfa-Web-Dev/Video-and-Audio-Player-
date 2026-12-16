package com.facebook.ads.redexgen.X;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1313Vw<K, V> extends AbstractSet<Map.Entry<K, V>> {
    public static String[] A01;
    public final /* synthetic */ C1310Vs A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object o3) {
        Map<K, V> r3 = this.A00.A0h();
        if (r3 == null) goto L11;
        boolean r4 = r3.entrySet().contains(o3);
        String[] r5 = A01;
        String r6 = r5[5];
        String r7 = r5[2];
        if (r6.length() != r7.length()) goto L7;
        A01[6] = "FpCjpgmyESJyu6z0fuva3OnAmLys7XVv";
        return r4;
    L7:
        throw new RuntimeException();
    L11:
        if ((o3 instanceof Map.Entry) == false) goto L18;
        Map.Entry r8 = (Map.Entry) o3;
        int r9 = C1310Vs.A06(this.A00, r8.getKey());
        if (r9 != (-1)) goto L15;
        return false;
    L15:
        if (A5.A01(C1310Vs.A0I(this.A00, r9), r8.getValue()) == false) goto L20;
        return true;
    L20:
        return false;
    L18:
        return false;
    }

    static {
        A01 = new String[]{"WodfJ9zhEnlXNtqdV", "y0kWzKoaH0eMYeNB35wHkc7qqJzFWN0", "tpy6", "", "7nQRkIlYhCKQBMnXyW4Er", "ww9Z", "RpAcaNkygWJa3mpBy5ICAZSZh27fiMgF", ""};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vw != com.google.common.collect.CompactHashMap<K, V>$EntrySetView */
    public C1313Vw(final C1310Vs this$0) {
        this.A00 = this$0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vw != com.google.common.collect.CompactHashMap<K, V>$EntrySetView */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.A00.clear();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vw != com.google.common.collect.CompactHashMap<K, V>$EntrySetView */
    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return this.A00.A0d();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vw != com.google.common.collect.CompactHashMap<K, V>$EntrySetView */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(@CheckForNull Object o3) {
        Map<K, V> delegate = this.A00.A0h();
        if (delegate == null) goto L11;
        Set<Map.Entry<K, V>> r3 = delegate.entrySet();
        if (A01[6].charAt(10) != 'J') goto L7;
        String[] r4 = A01;
        r4[3] = "";
        r4[7] = "";
        return r3.remove(o3);
    L7:
        throw new RuntimeException();
    L11:
        if ((o3 instanceof Map.Entry) == false) goto L20;
        Map.Entry r11 = (Map.Entry) o3;
        if (this.A00.A0p() == false) goto L15;
        return false;
    L15:
        int r5 = C1310Vs.A05(this.A00);
        int r6 = AbstractC1309Vr.A06(r11.getKey(), r11.getValue(), r5, C1310Vs.A0G(this.A00), C1310Vs.A0U(this.A00), C1310Vs.A0X(this.A00), C1310Vs.A0Y(this.A00));
        if (r6 != (-1)) goto L18;
        return false;
    L18:
        this.A00.A0n(r6, r5);
        C1310Vs.A04(this.A00);
        this.A00.A0j();
        return true;
    L20:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vw != com.google.common.collect.CompactHashMap<K, V>$EntrySetView */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.A00.size();
    }
}
