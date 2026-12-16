package com.facebook.ads.redexgen.X;

import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class MS<T> {
    public static byte[] A09;
    public boolean A00;
    public boolean A01;
    public final InterfaceC1069Lu A02;
    public final MM A03;
    public final MQ<T> A04;
    public final Object A05;
    public final ArrayDeque<Runnable> A06;
    public final ArrayDeque<Runnable> A07;
    public final CopyOnWriteArraySet<MR<T>> A08;

    static {
        A03();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public MS(CopyOnWriteArraySet<MR<T>> r3, Looper r4, InterfaceC1069Lu r5, MQ<T> r6) {
        this.A02 = r5;
        this.A08 = r3;
        this.A04 = r6;
        this.A05 = new Object();
        this.A06 = new ArrayDeque();
        this.A07 = new ArrayDeque();
        this.A03 = r5.A5y(r4, new MO(this));
        this.A01 = true;
        this.A00 = C1339Wy.A03(XA.A0E);
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A09, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 52);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A09 = new byte[]{-91, -86, -78, -85, -89, -95, 2, 13, -2, 11, -6, 13, 2, 8, 7, -33, 2, 7, 2, 12, 1, -2, -3};
    }

    public static /* synthetic */ boolean A06(MS r3, Message r4) {
        return r3.A05(r4);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.MQ != com.facebook.ads.androidx.media3.common.util.ListenerSet$IterationFinishedEvent<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.MS != com.facebook.ads.androidx.media3.common.util.ListenerSet<T> */
    public MS(Looper r3, InterfaceC1069Lu r4, MQ<T> r5) {
        this(new CopyOnWriteArraySet(), r3, r4, r5);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.MQ != com.facebook.ads.androidx.media3.common.util.ListenerSet$IterationFinishedEvent<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.MS != com.facebook.ads.androidx.media3.common.util.ListenerSet<T> */
    private final MS<T> A00(Looper r3, InterfaceC1069Lu r4, MQ<T> r5) {
        return new MS(this.A08, r3, r4, r5);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.MS != com.facebook.ads.androidx.media3.common.util.ListenerSet<T> */
    private void A02() {
        if (this.A01 == true) goto L6;
        return;
    L6:
        if (Thread.currentThread() != this.A03.A93().getThread()) goto L10;
        boolean r3 = true;
    L8:
        AbstractC1062Ln.A08(r3);
        return;
    L10:
        r3 = false;
        goto L8
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.MR != com.facebook.ads.androidx.media3.common.util.ListenerSet$ListenerHolder<T> */
    public static /* synthetic */ void A04(CopyOnWriteArraySet r3, int r4, MP r5) {
        Iterator r6 = r3.iterator();
        if (r6.hasNext() == false) goto L6;
        r6.next();
        throw new NullPointerException(A01(0, 6, 8));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.MR != com.facebook.ads.androidx.media3.common.util.ListenerSet$ListenerHolder<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.MS != com.facebook.ads.androidx.media3.common.util.ListenerSet<T> */
    private boolean A05(Message r4) {
        Iterator<MR<T>> r3 = this.A08.iterator();
        if (r3.hasNext() == false) goto L6;
        r3.next();
        throw new NullPointerException(A01(6, 17, 101));
    L6:
        return true;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.MQ != com.facebook.ads.androidx.media3.common.util.ListenerSet$IterationFinishedEvent<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.MS != com.facebook.ads.androidx.media3.common.util.ListenerSet<T> */
    public final MS<T> A07(Looper r3, MQ<T> r4) {
        return A00(r3, this.A02, r4);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.MS != com.facebook.ads.androidx.media3.common.util.ListenerSet<T> */
    public final void A08() {
        A02();
        if (this.A07.isEmpty() == false) goto L6;
        return;
    L6:
        if (this.A03.AAR(0) == true) goto L8;
        this.A03.AKW(this.A03.ADX(0));
    L8:
        boolean r3 = !this.A06.isEmpty();
        this.A06.addAll(this.A07);
        this.A07.clear();
        if (r3 == false) goto L11;
        return;
    L11:
        boolean recursiveFlushInProgress = this.A06.isEmpty();
        if (recursiveFlushInProgress == true) goto L14;
        this.A06.peekFirst().run();
        this.A06.removeFirst();
        goto L11
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.MP != com.facebook.ads.androidx.media3.common.util.ListenerSet$Event<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.MR != com.facebook.ads.androidx.media3.common.util.ListenerSet$ListenerHolder<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.MS != com.facebook.ads.androidx.media3.common.util.ListenerSet<T> */
    public final void A09(final int r4, final MP<T> r5) {
        A02();
        final CopyOnWriteArraySet r3 = new CopyOnWriteArraySet(this.A08);
        if (this.A00 == false) goto L9;
        Iterator r6 = r3.iterator();
        if (r6.hasNext() == false) goto L8;
        r6.next();
        throw new NullPointerException(A01(0, 6, 8));
    L8:
        return;
    L9:
        this.A07.add(new MN(r3, r4, r5));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.MP != com.facebook.ads.androidx.media3.common.util.ListenerSet$Event<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.MS != com.facebook.ads.androidx.media3.common.util.ListenerSet<T> */
    public final void A0A(int r3, MP<T> r4) {
        A09(r3, r4);
        A08();
    }
}
