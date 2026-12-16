package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.facebook.ads.androidx.media3.exoplayer.offline.DownloadRequest;
import com.facebook.ads.androidx.media3.exoplayer.scheduler.Requirements;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1261Tr {
    public static byte[] A0G;
    public static String[] A0H;
    public static final Requirements A0I = null;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public UJ A05;
    public List<TW> A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final Context A0A;
    public final Handler A0B;
    public final HandlerC1258To A0C;
    public final InterfaceC1203Rl A0D;
    public final UF A0E;
    public final CopyOnWriteArraySet<InterfaceC1260Tq> A0F;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A0G, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A0H[1].length() != 11) goto L6;
        A0H[2] = "IT7qXUHk";
        if (r8 >= r3) goto L11;
        r7[r8] = (byte) ((r7[r8] - r6) - 16);
        r8 = r8 + 1;
        goto L3
    L11:
        return new String(r7);
    L6:
        throw new RuntimeException();
    }

    public static void A03() {
        byte[] r3 = {-81, -30, -39, -70, -42, -53, -29, -49, -36, -92, -82, -39, -31, -40, -42, -39, -53, -50, -73, -53, -40, -53, -47, -49, -36};
        String[] r4 = A0H;
        String r5 = r4[3];
        String r6 = r4[5];
        if (r5.length() == r6.length()) goto L7;
        A0H[4] = "FwviogkCPu2cZmsnt";
        A0G = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    public static /* synthetic */ void A06(C1261Tr r3, UJ r4, int r5) {
        r3.A07(r4, r5);
    }

    public static /* synthetic */ boolean A0C(C1261Tr r3, Message r4) {
        return r3.A0B(r4);
    }

    static {
        A0H = new String[]{"Oa0AxzF3H", "BtRyrqu6RTm", "N", "OPQ0Y4w6r0z03hYE8U3KqqomxIJZ2", "xfRLkNoVSAgn242Wp", "U6Rvuvos0L1tDIEEvYa", "x03fLqe", "BZ5pywAUPVBgV9E1L9uBrs1xPQCkFzfu"};
        A03();
        A0I = new Requirements(1);
    }

    public C1261Tr(Context r4, ND r5, InterfaceC1673eB r6, NN r7, Executor r8) {
        this(r4, new C8t(r5), new C1214Rw(new MT().A06(r6).A05(r7), r8));
    }

    public C1261Tr(Context r13, InterfaceC1203Rl r14, U5 r15) {
        this.A0A = r13.getApplicationContext();
        this.A0D = r14;
        this.A01 = 3;
        this.A02 = 5;
        this.A07 = true;
        this.A06 = Collections.emptyList();
        this.A0F = new CopyOnWriteArraySet();
        Handler r8 = N1.A0b(new C1254Tk(this));
        this.A0B = r8;
        HandlerThread r5 = new HandlerThread(A01(0, 25, 90));
        r5.start();
        this.A0C = new HandlerC1258To(r5, r14, r15, r8, this.A01, this.A02, this.A07);
        UF requirementsListener = new C1213Rv(this);
        this.A0E = requirementsListener;
        this.A05 = new UJ(r13, requirementsListener, A0I);
        this.A03 = this.A05.A09();
        this.A04 = 1;
        this.A0C.obtainMessage(0, this.A03, 0).sendToTarget();
    }

    public static TW A00(TW r8, DownloadRequest r9, int r10, long r11) {
        int r3 = r8.A02;
        if (r3 != 5) goto L5;
    L6:
        long r4 = r11;
    L8:
        if (r3 != 5) goto L10;
    L11:
        int r5 = 7;
    L13:
        return new TW(r8.A07.A02(r9), r5, r4, r11, -1, r10, 0);
    L10:
        if (r3 == 7) goto L11;
        if (r10 == 0) goto L16;
        r5 = 1;
        goto L13
    L16:
        r5 = 0;
        goto L13
    L5:
        if (r8.A02() == true) goto L6;
        r4 = r8.A05;
        goto L8
    }

    private void A02() {
        Iterator<InterfaceC1260Tq> r3 = this.A0F.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        InterfaceC1260Tq listener = r3.next();
        listener.AHq(this, this.A09);
        goto L4
    }

    private void A04(int r3, int r4) {
        this.A04 -= r3;
        this.A00 = r4;
        if (A0I() == false) goto L8;
        Iterator<InterfaceC1260Tq> r5 = this.A0F.iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        r5.next().AF9(this);
        goto L6
    L10:
        return;
    }

    private void A05(C1256Tm r6) {
        this.A06 = Collections.unmodifiableList(r6.A02);
        TW r4 = r6.A00;
        boolean r3 = A0A();
        if (r6.A03 == false) goto L8;
        Iterator<InterfaceC1260Tq> r5 = this.A0F.iterator();
    L6:
        if (r5.hasNext() == false) goto L12;
        r5.next().AEk(this, r4);
    L12:
        if (r3 == false) goto L17;
        A02();
        return;
    L17:
        return;
    L8:
        Iterator<InterfaceC1260Tq> r7 = this.A0F.iterator();
    L10:
        if (r7.hasNext() == false) goto L12;
        r7.next().AEj(this, r4, r6.A01);
        goto L10
    }

    private void A07(UJ r5, int r6) {
        Requirements r3 = r5.A0A();
        if (this.A03 == r6) goto L5;
        this.A03 = r6;
        this.A04++;
        this.A0C.obtainMessage(2, r6, 0).sendToTarget();
    L5:
        boolean r4 = A0A();
        Iterator<InterfaceC1260Tq> r7 = this.A0F.iterator();
    L7:
        if (r7.hasNext() == false) goto L9;
        r7.next().AGo(this, r3, r6);
        goto L7
    L9:
        if (r4 == false) goto L13;
        A02();
        return;
    }

    private void A08(List<TW> r4) {
        this.A08 = true;
        this.A06 = Collections.unmodifiableList(r4);
        boolean r3 = A0A();
        Iterator<InterfaceC1260Tq> r5 = this.A0F.iterator();
    L3:
        boolean waitingForRequirementsChanged = r5.hasNext();
        if (waitingForRequirementsChanged == false) goto L6;
        r5.next().AFE(this);
        goto L3
    L6:
        if (r3 == false) goto L10;
        A02();
        return;
    }

    private void A09(boolean r4) {
        if (this.A07 != r4) goto L5;
        return;
    L5:
        this.A07 = r4;
        this.A04++;
        this.A0C.obtainMessage(1, r4 ? 1 : 0, 0).sendToTarget();
        boolean r3 = A0A();
        Iterator<InterfaceC1260Tq> r5 = this.A0F.iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        r5.next();
        goto L7
    L9:
        if (r3 == false) goto L13;
        A02();
        return;
    }

    private boolean A0A() {
        boolean r4 = false;
        boolean waitingForRequirements = this.A07;
        if (waitingForRequirements == false) goto L5;
    L12:
        boolean r3 = this.A09;
        String[] r5 = A0H;
        String r6 = r5[3];
        String r7 = r5[5];
        if (r6.length() == r7.length()) goto L22;
        A0H[2] = "De";
        if (r3 == r4) goto L19;
        boolean waitingForRequirements2 = true;
    L17:
        this.A09 = r4;
        return waitingForRequirements2;
    L19:
        waitingForRequirements2 = false;
        goto L17
    L22:
        throw new RuntimeException();
    L5:
        if (this.A03 == 0) goto L12;
        int i3 = 0;
    L8:
        if (i3 >= this.A06.size()) goto L12;
        if (this.A06.get(i3).A02 == 0) goto L11;
        i3 = i3 + 1;
        goto L8
    L11:
        r4 = true;
        goto L12
    }

    private boolean A0B(Message r3) {
        switch(r3.what) {
            case 0: goto L8;
            case 1: goto L7;
            case 2: goto L6;
            default: goto L5;
        };
    L6:
        C1256Tm update = (C1256Tm) r3.obj;
        A05(update);
        return true;
    L7:
        int activeTaskCount = r3.arg1;
        int processedMessageCount = r3.arg2;
        A04(activeTaskCount, processedMessageCount);
        return true;
    L8:
        A08((List) r3.obj);
        return true;
    L5:
        throw new IllegalStateException();
    }

    public final List<TW> A0D() {
        return this.A06;
    }

    public final void A0E() {
        A09(false);
    }

    public final void A0F(InterfaceC1260Tq r3) {
        AbstractC1062Ln.A01(r3);
        this.A0F.add(r3);
    }

    public final void A0G(DownloadRequest r3) {
        A0H(r3, 0);
    }

    public final void A0H(DownloadRequest r4, int r5) {
        this.A04++;
        this.A0C.obtainMessage(6, r5, 0, r4).sendToTarget();
    }

    public final boolean A0I() {
        if (this.A00 == 0) goto L5;
    L8:
        return false;
    L5:
        if (this.A04 != 0) goto L8;
        return true;
    }
}
