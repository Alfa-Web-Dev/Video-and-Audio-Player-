package com.facebook.ads.redexgen.X;

import com.facebook.ads.redexgen.X.AbstractC2174mQ;
import com.facebook.ads.redexgen.X.C2172mO;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2173mP<T extends AbstractC2174mQ, E extends C2172mO> {
    public static String[] A02;
    public final Map<Class<E>, List<WeakReference<T>>> A00;
    public final Queue<E> A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A00(E r4) {
        if (this.A00 != null) goto L5;
        return;
    L5:
        List<WeakReference<T>> r3 = this.A00.get(r4.getClass());
        if (r3 != null) goto L8;
        return;
    L8:
        A01(r3);
        if (r3.isEmpty() == false) goto L11;
        return;
    L11:
        Iterator r5 = new ArrayList(r3).iterator();
    L13:
        if (r5.hasNext() == false) goto L19;
        AbstractC2174mQ r6 = (AbstractC2174mQ) ((WeakReference) r5.next()).get();
        if (r6 == null) goto L13;
        if (r6.A00(r4) == false) goto L13;
        r6.A03(r4);
        goto L13
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized void A02(E r3) {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.A01.isEmpty() == false) goto L9;
        this.A01.add(r3);     // Catch: Throwable -> L12
    L7:
        if (this.A01.isEmpty() == true) goto L10;
        A00(this.A01.peek());     // Catch: Throwable -> L12
        this.A01.remove();     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L9:
        this.A01.add(r3);     // Catch: Throwable -> L12
        goto L10
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized boolean A05(T r6) {
        monitor-enter(this);
        if (r6 != null) goto L24;
        monitor-exit(this);
        return false;
    L24:
        Class<E> r3 = r6.A01();     // Catch: Throwable -> L21
        List<WeakReference<T>> r4 = this.A00.get(r3);     // Catch: Throwable -> L21
        if (r4 != null) goto L10;
        r4 = new ArrayList();     // Catch: Throwable -> L21
        this.A00.put(r3, r4);     // Catch: Throwable -> L21
    L10:
        A01(r4);     // Catch: Throwable -> L21
        int r5 = 0;
        int r7 = r4.size();     // Catch: Throwable -> L21
    L11:
        if (r5 >= r7) goto L18;
        if (r4.get(r5).get() == r6) goto L16;
        r5 = r5 + 1;     // Catch: Throwable -> L21
        goto L11
    L16:
        monitor-exit(this);
        return false;
    L18:
        boolean r8 = r4.add(new WeakReference(r6));     // Catch: Throwable -> L21
        monitor-exit(this);
        return r8;
    L21:
        th = move-exception;
        throw th;
    }

    static {
        A02 = new String[]{"WBmgDKUAJnOjRPVdo459bnYJXDnRSoZA", "OZ5TpfWbSmXE", "sC9WLlq1dd0W0qrWeGI0su3O22TcCAEW", "0Ub2X", "5m4s5CvbohnvtMuC", "JEGJTDHJWZGaFE0Bjwe", "ELtjylBnyGpGsAAS3nfDjHYeujv6lcAm", "LzmA2INjpudrbI3uXcOOEdZHAsdjx9ZW"};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.mP != com.facebook.ads.internal.events.EventBus<T extends com.facebook.ads.redexgen.X.mQ, E extends com.facebook.ads.redexgen.X.mO> */
    public C2173mP() {
        this.A00 = new HashMap();
        this.A01 = new ArrayDeque();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.mP != com.facebook.ads.internal.events.EventBus<T extends com.facebook.ads.redexgen.X.mQ, E extends com.facebook.ads.redexgen.X.mO> */
    private void A01(List<WeakReference<T>> r8) {
        if (r8 == null) goto L17;
        int r4 = 0;
        int r6 = 0;
    L4:
        int writePtr = r8.size();
        if (r6 >= writePtr) goto L14;
        WeakReference<T> r5 = r8.get(r6);
        T r3 = r5.get();
        int readPtr = A02[1].length();
        if (readPtr != 12) goto L9;
        String[] r7 = A02;
        r7[6] = "MDutMibHR0xfS0kHpIX6qzWASaThPw85";
        r7[0] = "nvT9JaP2TDwXv3h3yDNvutMp299h55Zc";
        if (r3 == null) goto L13;
        int writePtr2 = r4 + 1;
        r8.set(r4, r5);
        r4 = writePtr2;
    L13:
        r6 = r6 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L14:
        int writePtr3 = r8.size();
        int writePtr4 = writePtr3 - 1;
    L15:
        if (writePtr4 < r4) goto L23;
        r8.remove(writePtr4);
        writePtr4 = writePtr4 - 1;
        goto L15
    L23:
        return;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.mP != com.facebook.ads.internal.events.EventBus<T extends com.facebook.ads.redexgen.X.mQ, E extends com.facebook.ads.redexgen.X.mO> */
    public final synchronized void A03(T... subscribers) {
        monitor-enter(this);
        if (subscribers != null) goto L14;
        monitor-exit(this);
        return;
    L14:
        int r3 = subscribers.length;     // Catch: Throwable -> L11
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L9;
        A05(subscribers[r4]);     // Catch: Throwable -> L11
        r4 = r4 + 1;     // Catch: Throwable -> L11
        goto L7
    L9:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.mP != com.facebook.ads.internal.events.EventBus<T extends com.facebook.ads.redexgen.X.mQ, E extends com.facebook.ads.redexgen.X.mO> */
    public final synchronized void A04(T... subscribers) {
        monitor-enter(this);
        if (subscribers != null) goto L14;
        monitor-exit(this);
        return;
    L14:
        int r3 = subscribers.length;     // Catch: Throwable -> L11
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L9;
        A06(subscribers[r4]);     // Catch: Throwable -> L11
        r4 = r4 + 1;     // Catch: Throwable -> L11
        goto L7
    L9:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.mP != com.facebook.ads.internal.events.EventBus<T extends com.facebook.ads.redexgen.X.mQ, E extends com.facebook.ads.redexgen.X.mO> */
    public final synchronized boolean A06(T subscriber) {
        monitor-enter(this);
        if (subscriber != null) goto L26;
        monitor-exit(this);
        return false;
    L26:
        List<WeakReference<T>> r3 = this.A00.get(subscriber.A01());     // Catch: Throwable -> L23
        if (r3 != null) goto L11;
        monitor-exit(this);
        return false;
    L11:
        int i3 = 0;
        int r4 = r3.size();     // Catch: Throwable -> L23
    L13:
        if (i3 >= r4) goto L21;
        if (r3.get(i3).get() == subscriber) goto L16;
        i3 = i3 + 1;     // Catch: Throwable -> L23
        goto L13
    L16:
        r3.get(i3).clear();     // Catch: Throwable -> L23
        monitor-exit(this);
        return true;
    L21:
        monitor-exit(this);
        return false;
    L23:
        th = move-exception;
        throw th;
    }
}
