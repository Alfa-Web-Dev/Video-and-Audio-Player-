package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public class C1310Vs<K, V> extends AbstractMap<K, V> implements Serializable {
    public static byte[] A09;
    public static String[] A0A;
    public static final Object A0B = null;

    @CheckForNull
    public transient int[] A00;

    @CheckForNull
    public transient Object[] A01;

    @CheckForNull
    public transient Object[] A02;
    public transient int A03;
    public transient int A04;

    @CheckForNull
    public transient Object A05;

    @CheckForNull
    @LazyInit
    public transient Collection<V> A06;

    @CheckForNull
    @LazyInit
    public transient Set<Map.Entry<K, V>> A07;

    @CheckForNull
    @LazyInit
    public transient Set<K> A08;

    public static String A0L(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A09, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 55);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0M() {
        String[] r3 = A0A;
        String r4 = r3[4];
        String r5 = r3[2];
        if (r4.length() != r5.length()) goto L5;
        String[] r6 = A0A;
        r6[4] = "7";
        r6[2] = "J";
        A09 = new byte[]{-124, -75, -75, -92, -68, -74, 99, -92, -81, -75, -88, -92, -89, -68, 99, -92, -81, -81, -78, -90, -92, -73, -88, -89, 125, -80, -88, -99, -101, -84, -99, -100, 88, -85, -95, -78, -99, 88, -91, -83, -85, -84, 88, -102, -99, 88, 118, 117, 88, 104, -101, -64, -56, -77, -66, -69, -74, 114, -59, -69, -52, -73, -116, 114};
        return;
    L5:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final Iterator<Map.Entry<K, V>> A0d() {
        Map<K, V> r3 = A0h();
        if (r3 == null) goto L7;
        return r3.entrySet().iterator();
    L7:
        return new C07629t(this);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final Iterator<V> A0f() {
        Map<K, V> r3 = A0h();
        if (r3 == null) goto L7;
        return r3.values().iterator();
    L7:
        return new C07619s(this);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 12
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public void A0n(int dstIndex, int mask) {
        Object r7 = A0C();
        int[] r8 = A0T();
        Object[] r6 = A0V();
        Object[] r5 = A0W();
        int r4 = size() - 1;
        if (dstIndex >= r4) goto L11;
        Object r3 = r6[r4];
        r6[dstIndex] = r3;
        r5[dstIndex] = r5[r4];
        r6[r4] = null;
        r5[r4] = null;
        r8[dstIndex] = r8[r4];
        r8[r4] = 0;
        int r9 = AbstractC1306Vn.A02(r3) & mask;
        int r10 = AbstractC1309Vr.A05(r7, r9);
        int r11 = r4 + 1;
        if (r10 != r11) goto L8;
        AbstractC1309Vr.A0B(r7, r9, dstIndex + 1);
        return;
    L8:
        int r12 = r10 - 1;
        int r13 = r8[r12];
        r10 = AbstractC1309Vr.A03(r13, mask);
        if (r10 != r11) goto L8;
        r8[r12] = AbstractC1309Vr.A04(r13, dstIndex + 1, mask);
        return;
    L11:
        r6[dstIndex] = null;
        r5[dstIndex] = null;
        r8[dstIndex] = 0;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final V put(@ParametricNullness K r16, @ParametricNullness V r17) {
        if (A0p() == false) goto L5;
        A0Z();
    L5:
        Map<K, V> r3 = A0h();
        if (r3 != null) goto L8;
        int[] r9 = A0T();
        Object[] r8 = A0V();
        Object[] r7 = A0W();
        int r10 = this.A04;
        int r4 = r10 + 1;
        int r13 = AbstractC1306Vn.A02(r16);
        int r14 = A00();
        int r5 = r13 & r14;
        int r6 = AbstractC1309Vr.A05(A0C(), r5);
        if (r6 != 0) goto L16;
        if (r4 <= r14) goto L15;
        r14 = A02(r14, AbstractC1309Vr.A00(r14), r13, r10);
    L13:
        A0N(r4);
        A0o(r10, r16, r17, r13, r14);
        this.A04 = r4;
        A0j();
        return null;
    L15:
        AbstractC1309Vr.A0B(A0C(), r5, r10 + 1);
        goto L13
    L16:
        int r11 = AbstractC1309Vr.A02(r13, r14);
        int r12 = 0;
    L17:
        int r15 = r6 - 1;
        int r18 = r9[r15];
        if (AbstractC1309Vr.A02(r18, r14) == r11) goto L20;
    L23:
        r6 = AbstractC1309Vr.A03(r18, r14);
        r12 = r12 + 1;
        if (r6 != 0) goto L17;
        if (r12 < 9) goto L31;
        V r19 = A0g().put(r16, r17);
        if (A0A[7].length() != 23) goto L30;
        String[] r20 = A0A;
        r20[0] = "A7LBJNyTByumJxPJbJj7vdrx0LSH2pwL";
        r20[3] = "wP0aYqOOB84oVOZQj8DGwQj7CYv0t5Ri";
        return r19;
    L30:
        throw new RuntimeException();
    L31:
        if (r4 <= r14) goto L33;
        r14 = A02(r14, AbstractC1309Vr.A00(r14), r13, r10);
        goto L13
    L33:
        r9[r15] = AbstractC1309Vr.A04(r18, r10 + 1, r14);
        goto L13
    L20:
        if (A5.A01(r16, r8[r15]) == false) goto L23;
        V r21 = (V) r7[r15];
        r7[r15] = r17;
        A0k(r15);
        return r21;
    L8:
        return r3.put(r16, r17);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map<K, V> r3 = A0h();
        if (r3 == null) goto L7;
        return r3.size();
    L7:
        return this.A04;
    }

    static {
        A0A = new String[]{"UsCaWrpdB1tTF77WGTK8mFGQ0Mib8oUf", "3s3aN8tYra1e31e7A7NVf3fajE95FwLN", "r", "BgqZmAdPBvt7gecTqu2inC67kC4iiPhA", "u", "HTdVpPx1o5", "kYQl8LVoex1ahuHtTMzHI9ZfeCqPvw6a", "NGnZ5pZhlRv718VqGStD7Z9"};
        A0M();
        A0B = new Object();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    public C1310Vs() {
        A0l(3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    public C1310Vs(int expectedSize) {
        A0l(expectedSize);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private int A00() {
        return (1 << (this.A03 & 31)) - 1;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private int A01(int i3) {
        return A0T()[i3];
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private int A02(int oldMask, int newCapacity, int targetHash, int targetEntryIndex) {
        Object r8 = AbstractC1309Vr.A07(newCapacity);
        int hash = newCapacity - 1;
        if (targetEntryIndex == 0) goto L5;
        AbstractC1309Vr.A0B(r8, targetHash & hash, targetEntryIndex + 1);
    L5:
        Object r11 = A0C();
        int[] r7 = A0T();
        int oldTableIndex = 0;
    L6:
        if (oldTableIndex > oldMask) goto L11;
        int r5 = AbstractC1309Vr.A05(r11, oldTableIndex);
    L8:
        if (r5 == 0) goto L10;
        int r4 = r5 - 1;
        int newMask = r7[r4];
        int r3 = AbstractC1309Vr.A02(newMask, oldMask) | oldTableIndex;
        int r6 = r3 & hash;
        int r9 = AbstractC1309Vr.A05(r8, r6);
        AbstractC1309Vr.A0B(r8, r6, r5);
        r7[r4] = AbstractC1309Vr.A04(r3, r9, hash);
        r5 = AbstractC1309Vr.A03(newMask, oldMask);
        goto L8
    L10:
        oldTableIndex = oldTableIndex + 1;
        goto L6
    L11:
        this.A05 = r8;
        A0O(hash);
        return hash;
    }

    public static /* synthetic */ int A03(C1310Vs r3) {
        return r3.A03;
    }

    public static /* synthetic */ int A04(C1310Vs r3) {
        int r4 = r3.A04;
        r3.A04 = r4 - 1;
        return r4;
    }

    public static /* synthetic */ int A05(C1310Vs r3) {
        return r3.A00();
    }

    public static /* synthetic */ int A06(C1310Vs r3, Object r4) {
        return r3.A07(r4);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private int A07(@CheckForNull Object key) {
        if (A0p() == false) goto L5;
        return -1;
    L5:
        int mask = AbstractC1306Vn.A02(key);
        int entry = A00();
        int hash = AbstractC1309Vr.A05(A0C(), mask & entry);
        if (hash != 0) goto L8;
        return -1;
    L8:
        int entryIndex = AbstractC1309Vr.A02(mask, entry);
    L9:
        int hashPrefix = hash - 1;
        int next = A01(hashPrefix);
        if (AbstractC1309Vr.A02(next, entry) != entryIndex) goto L18;
        K r7 = A0E(hashPrefix);
        if (A0A[7].length() != 23) goto L14;
        String[] r3 = A0A;
        r3[0] = "PEzGMTL5BCkQPricWMENMzLCtYEroNn0";
        r3[3] = "jB1dvidXB0hgraUTqBacXOglJ6BP9uJD";
        if (A5.A01(key, r7) == false) goto L18;
        return hashPrefix;
    L14:
        throw new RuntimeException();
    L18:
        hash = AbstractC1309Vr.A03(next, entry);
        if (hash != 0) goto L9;
        return -1;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private final Set<Map.Entry<K, V>> A08() {
        return new C1313Vw(this);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private final Set<K> A09() {
        return new C1311Vu(this);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private final Collection<V> A0A() {
        return new Vt(this);
    }

    public static <K, V> C1310Vs<K, V> A0B(int expectedSize) {
        return new C1310Vs(expectedSize);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private Object A0C() {
        return Objects.requireNonNull(this.A05);
    }

    public static /* synthetic */ Object A0D() {
        return A0B;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private K A0E(int r3) {
        return (K) A0V()[r3];
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private V A0F(int r3) {
        return (V) A0W()[r3];
    }

    public static /* synthetic */ Object A0G(C1310Vs r3) {
        return r3.A0C();
    }

    public static /* synthetic */ Object A0H(C1310Vs r3, int r4) {
        return r3.A0E(r4);
    }

    public static /* synthetic */ Object A0I(C1310Vs r3, int r4) {
        return r3.A0F(r4);
    }

    public static /* synthetic */ Object A0J(C1310Vs r3, Object r4) {
        return r3.A0K(r4);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private Object A0K(@CheckForNull Object key) {
        if (A0p() == true) goto L5;
        int r5 = A00();
        Object r6 = A0C();
        int[] r7 = A0T();
        Object[] r8 = A0V();
        String[] r3 = A0A;
        String r4 = r3[0];
        String r9 = r3[3];
        int r10 = r4.charAt(8);
        int mask = r9.charAt(8);
        if (r10 != mask) goto L9;
        String[] r11 = A0A;
        r11[0] = "2dOGJDLEBwCbV7U3v9dBzdAkFKwBrrZx";
        r11[3] = "uaP3M6whB8wVrGKee0wzJxkh8mE5mkCc";
        int r12 = AbstractC1309Vr.A06(key, null, r5, r6, r7, r8, null);
        if (r12 == (-1)) goto L13;
        V r13 = A0F(r12);
        String[] r14 = A0A;
        String r15 = r14[0];
        String r16 = r14[3];
        int index = r15.charAt(8);
        int mask2 = r16.charAt(8);
        if (index == mask2) goto L18;
        A0A[7] = "4EfZxyziITZrCVNwevuOvtz";
        A0n(r12, r5);
        int mask3 = this.A04;
        this.A04 = mask3 - 1;
        A0j();
        return r13;
    L18:
        A0A[7] = "CVeuuyzdAxMOtDfTHNbTRt4";
        A0n(r12, r5);
        int mask4 = this.A04;
        this.A04 = mask4 - 1;
        A0j();
        return r13;
    L13:
        return A0B;
    L9:
        throw new RuntimeException();
    L5:
        return A0B;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private void A0N(int newSize) {
        int r3 = A0T().length;
        if (newSize <= r3) goto L8;
        int entriesSize = Math.min(1073741823, (Math.max(1, r3 >>> 1) + r3) | 1);
        if (entriesSize == r3) goto L9;
        A0m(entriesSize);
        return;
    L9:
        return;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private void A0O(int mask) {
        int r3 = 32 - Integer.numberOfLeadingZeros(mask);
        int hashTableBits = AbstractC1309Vr.A04(this.A03, r3, 31);
        this.A03 = hashTableBits;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private void A0P(int i3, int value) {
        A0T()[i3] = value;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private void A0Q(int i3, K key) {
        A0V()[i3] = key;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private void A0R(int i3, V value) {
        A0W()[i3] = value;
    }

    public static /* synthetic */ void A0S(C1310Vs r3, int r4, Object r5) {
        r3.A0R(r4, r5);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private int[] A0T() {
        return (int[]) Objects.requireNonNull(this.A00);
    }

    public static /* synthetic */ int[] A0U(C1310Vs r3) {
        return r3.A0T();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private Object[] A0V() {
        return (Object[]) Objects.requireNonNull(this.A01);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private Object[] A0W() {
        return (Object[]) Objects.requireNonNull(this.A02);
    }

    public static /* synthetic */ Object[] A0X(C1310Vs r3) {
        return r3.A0V();
    }

    public static /* synthetic */ Object[] A0Y(C1310Vs r3) {
        return r3.A0W();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    public int A0Z() {
        WZ.A0F(A0p(), A0L(0, 24, 12));
        int r3 = this.A03;
        int buckets = AbstractC1309Vr.A01(r3);
        this.A05 = AbstractC1309Vr.A07(buckets);
        int expectedSize = buckets - 1;
        A0O(expectedSize);
        this.A00 = new int[r3];
        this.A01 = new Object[r3];
        this.A02 = new Object[r3];
        return r3;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    public int A0a() {
        if (isEmpty() == false) goto L6;
        return -1;
    L6:
        return 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    public int A0b(int entryIndex) {
        if ((entryIndex + 1) < this.A04) goto L5;
        return -1;
    L5:
        return entryIndex + 1;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    public int A0c(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove - 1;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    public final Iterator<K> A0e() {
        Map<K, V> delegate = A0h();
        if (delegate == null) goto L11;
        Iterator<K> r3 = delegate.keySet().iterator();
        if (A0A[5].length() != 10) goto L7;
        String[] r4 = A0A;
        r4[0] = "5hoqquUsBOpyCTFMYsXqFIKVC8F5JZ4x";
        r4[3] = "3KFyYZ54BaIItHukIWtc8ZgRFtiEzDrv";
        return r3;
    L7:
        throw new RuntimeException();
    L11:
        return new C07639u(this);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    public Map<K, V> A0g() {
        Map<K, V> r4 = A0i(A00() + 1);
        int r3 = A0a();
    L3:
        if (r3 < 0) goto L9;
        r4.put(A0E(r3), A0F(r3));
        int i3 = A0A[7].length();
        if (i3 != 23) goto L7;
        String[] r5 = A0A;
        r5[0] = "c3M4jpS2BzPh3fY9HrYVv7MOn3pA4wzC";
        r5[3] = "duOZhIUEB6vfWFeN9fWBClK5buuxXwSC";
        r3 = A0b(r3);
        goto L3
    L7:
        throw new RuntimeException();
    L9:
        this.A05 = r4;
        this.A00 = null;
        this.A01 = null;
        this.A02 = null;
        A0j();
        return r4;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    @CheckForNull
    public final Map<K, V> A0h() {
        if ((this.A05 instanceof Map) == true) goto L5;
        return null;
    L5:
        return (Map) this.A05;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    public Map<K, V> A0i(int tableSize) {
        return new LinkedHashMap(tableSize, 1.0f);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    public final void A0j() {
        this.A03 += 32;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    public void A0k(int index) {
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    public void A0l(int expectedSize) {
        if (expectedSize < 0) goto L7;
        boolean r3 = true;
    L5:
        WZ.A0E(r3, A0L(24, 26, 1));
        this.A03 = AnonymousClass18.A01(expectedSize, 1, 1073741823);
        return;
    L7:
        r3 = false;
        goto L5
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    public void A0m(int newCapacity) {
        this.A00 = Arrays.copyOf(A0T(), newCapacity);
        this.A01 = Arrays.copyOf(A0V(), newCapacity);
        this.A02 = Arrays.copyOf(A0W(), newCapacity);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    public void A0o(@ParametricNullness int entryIndex, @ParametricNullness K key, V value, int hash, int mask) {
        A0P(entryIndex, AbstractC1309Vr.A04(hash, 0, mask));
        A0Q(entryIndex, key);
        A0R(entryIndex, value);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    public final boolean A0p() {
        if (this.A05 != null) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (A0p() == false) goto L5;
        return;
    L5:
        A0j();
        Map<K, V> r5 = A0h();
        if (r5 == null) goto L11;
        this.A03 = AnonymousClass18.A01(size(), 3, 1073741823);
        r5.clear();
        if (A0A[5].length() != 10) goto L10;
        A0A[5] = "7UyVTLp39D";
        this.A05 = null;
        this.A04 = 0;
        return;
    L10:
        throw new RuntimeException();
    L11:
        Arrays.fill(A0V(), 0, this.A04, null);
        Arrays.fill(A0W(), 0, this.A04, null);
        AbstractC1309Vr.A0A(A0C());
        Arrays.fill(A0T(), 0, this.A04, 0);
        this.A04 = 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(@CheckForNull Object key) {
        Map<K, V> delegate = A0h();
        if (delegate == null) goto L7;
        return delegate.containsKey(key);
    L7:
        if (A07(key) == (-1)) goto L9;
        return true;
    L9:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(@CheckForNull Object value) {
        Map<K, V> delegate = A0h();
        if (delegate != null) goto L5;
        int r4 = 0;
    L8:
        if (r4 >= this.A04) goto L18;
        V r3 = A0F(r4);
        String[] r5 = A0A;
        String r6 = r5[4];
        String r7 = r5[2];
        int i3 = r6.length();
        if (i3 != r7.length()) goto L12;
        A0A[7] = "jhK3uk1fEgjelnfpKfXV873";
        if (A5.A01(value, r3) == true) goto L15;
        r4 = r4 + 1;
        goto L8
    L15:
        return true;
    L12:
        throw new RuntimeException();
    L18:
        return false;
    L5:
        return delegate.containsValue(value);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.A07 != null) goto L7;
        Set<Map.Entry<K, V>> r3 = A08();
        this.A07 = r3;
        return r3;
    L7:
        return this.A07;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final V get(@CheckForNull Object key) {
        Map<K, V> delegate = A0h();
        if (delegate != null) goto L5;
        int r4 = A07(key);
        int index = A0A[5].length();
        if (index != 10) goto L9;
        A0A[5] = "VoGkazUuID";
        if (r4 != (-1)) goto L14;
        return null;
    L14:
        A0k(r4);
        return A0F(r4);
    L9:
        throw new RuntimeException();
    L5:
        return delegate.get(key);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        if (this.A08 != null) goto L7;
        Set<K> r3 = A09();
        this.A08 = r3;
        return r3;
    L7:
        return this.A08;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream stream) throws IOException, ClassNotFoundException {
        stream.defaultReadObject();
        int r4 = stream.readInt();
        if (r4 < 0) goto L9;
        A0l(r4);
        int r3 = 0;
    L5:
        if (r3 >= r4) goto L7;
        put(stream.readObject(), stream.readObject());
        r3 = r3 + 1;
        goto L5
    L7:
        return;
    L9:
        throw new InvalidObjectException(A0L(50, 14, 27) + r4);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final V remove(@CheckForNull Object r3) {
        Map<K, V> r4 = A0h();
        if (r4 != null) goto L5;
        V r5 = (V) A0K(r3);
        if (r5 != A0B) goto L10;
        return null;
    L10:
        return r5;
    L5:
        return r4.remove(r3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        if (this.A06 != null) goto L7;
        Collection<V> r3 = A0A();
        this.A06 = r3;
        return r3;
    L7:
        return this.A06;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vs != com.google.common.collect.CompactHashMap<K, V> */
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeInt(size());
        Iterator<Map.Entry<K, V>> r3 = A0d();
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry<K, V> e3 = r3.next();
        stream.writeObject(e3.getKey());
        stream.writeObject(e3.getValue());
        goto L4
    }
}
