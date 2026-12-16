package com.facebook.ads.redexgen.X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2367pc {
    public static byte[] A0B;
    public static String[] A0C;
    public static final C2365pa A0D = null;
    public long A00;
    public long A01;
    public AnimatorSet A02;
    public boolean A03;
    public View[] A04;
    public final float A05;
    public final long A06;
    public final long A07;
    public final long A08;
    public final Handler A09;
    public final Runnable A0A;

    public C2367pc() {
        long r3 = 0;
        long r4 = 0;
        long r5 = 0;
        float r7 = 0.0f;
        this(r3, r4, r5, r7, 15, null);
    }

    public C2367pc(long r11) {
        long r3 = 0;
        long r5 = 0;
        float r7 = 0.0f;
        this(r11, r3, r5, r7, 14, null);
    }

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0B, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        int r8 = (r3[r7] ^ r6) ^ 14;
        String[] r9 = A0C;
        String r10 = r9[7];
        String r11 = r9[5];
        if (r10.charAt(20) == r11.charAt(20)) goto L9;
        String[] r12 = A0C;
        r12[0] = "AmTDAEqgWwlCe7CXgFokstrN2v3T5F0i";
        r12[4] = "N1UmiSYGCYpcHpTeJX7nG6T9gvaerqAL";
        r3[r7] = (byte) r8;
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A02() {
        A0B = new byte[]{110, 123, 104, 125, 127, 110, 76, 115, 127, 109, 105, 76, 74, 89, 86, 75, 84, 89, 76, 81, 87, 86, 97};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 13 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final void A03() {
        AnimatorSet r8 = this.A02;
        if (r8 != null) goto L5;
        return;
    L5:
        char r3 = 0;
        if (this.A04.length != 0) goto L10;
        boolean r4 = true;
    L8:
        if (r4 == false) goto L11;
        return;
    L11:
        float r9 = this.A04[0].getHeight() * this.A05;
        View[] r7 = this.A04;
        ArrayList r6 = new ArrayList(r7.length);
        int r5 = r7.length;
        int r10 = 0;
    L12:
        if (r10 >= r5) goto L14;
        View r11 = r7[r10];
        float[] r12 = new float[2];
        r12[r3] = -r9;
        r12[1] = 0.0f;
        ObjectAnimator r13 = ObjectAnimator.ofFloat(r11, A01(11, 12, 54), r12);
        r13.setInterpolator(new LinearInterpolator());
        r6.add(r13);
        r10 = r10 + 1;
        r3 = 0;
        goto L12
    L14:
        r8.playTogether(r6);
        r8.setDuration(this.A06);
        r8.start();
        return;
    L10:
        r4 = false;
        goto L8
    }

    static {
        A0C = new String[]{"CnNhEYD3lod5HVD7nnRSgaysYv1M847l", "qLryoeBRkRNzkq7WOerXpiL1kHyR4bx", "ofiky0rDOD2J78blqJbS7ho32ks4pN5", "pMkgXZDsGZBCNqo", "vOB6c8OOGx1HYyMkwsvKTqpk6v8gBddj", "wklrv2vfRzSEjI08pM3RFYLxCKg7ZoK9", "tB0dMvS0lSE6j8lWp2k27q49", "Od2IjT477tWVei3lxI3ScNznY1QSYbw4"};
        A02();
        A0D = new C2365pa(null);
    }

    public C2367pc(long r3, long r5, long r7, float r9) {
        this.A07 = r3;
        this.A08 = r5;
        this.A06 = r7;
        this.A05 = r9;
        this.A09 = new Handler(Looper.getMainLooper());
        this.A04 = new View[0];
        this.A0A = new RunnableC2366pb(this);
    }

    public /* synthetic */ C2367pc(long r9, long r11, long r13, float r15, int r16, AbstractC05801h r17) {
        float r7 = r15;
        long r5 = r13;
        long r3 = r11;
        long r4 = r9;
        if ((r16 & 1) == 0) goto L6;
        r4 = 6000;
    L6:
        if ((r16 & 2) == 0) goto L9;
        r3 = 1000;
    L9:
        if ((r16 & 4) == 0) goto L12;
        r5 = 600;
    L12:
        if ((r16 & 8) == 0) goto L14;
        r7 = 0.1f;
    L14:
        this(r4, r3, r5, r7);
    }

    public static final /* synthetic */ long A00(C2367pc r3) {
        return r3.A08;
    }

    private final void A04(long r3) {
        this.A01 = r3;
        this.A00 = SystemClock.elapsedRealtime();
        this.A09.postDelayed(this.A0A, r3);
    }

    public static final /* synthetic */ void A05(C2367pc r3) {
        r3.A03();
    }

    public static final /* synthetic */ void A06(C2367pc r3, long r4) {
        r3.A04(r4);
    }

    public static final /* synthetic */ void A07(C2367pc r3, boolean r4) {
        r3.A03 = r4;
    }

    public final void A08() {
        if (this.A00 <= 0) goto L7;
        long r5 = SystemClock.elapsedRealtime();
        if (A0C[3].length() == 30) goto L13;
        A0C[6] = "RZi7N6IKiiGHC0ZvGPrdlQ1Y";
        long r6 = r5 - this.A00;
        long elapsed = this.A01;
        this.A01 = Math.max(0, elapsed - r6);
        goto L7
    L13:
        throw new RuntimeException();
    L7:
        AnimatorSet r3 = this.A02;
        if (r3 == null) goto L10;
        r3.cancel();
    L10:
        this.A09.removeCallbacks(this.A0A);
        this.A00 = 0;
    }

    public final void A09() {
        if (this.A02 != null) goto L5;
        return;
    L5:
        boolean r3 = this.A03;
        if (A0C[6].length() != 24) goto L8;
        String[] r4 = A0C;
        r4[7] = "2ucQZw0jeXkAvtUj8aJ64VO17jjIJlN8";
        r4[5] = "XzV8r0h74uO38huaZBZnjdRgpHrgOW4S";
        if (r3 == false) goto L14;
        A04(this.A08);
        return;
    L14:
        if (this.A01 <= 0) goto L16;
        A04(this.A01);
        return;
    L16:
        return;
    L8:
        throw new RuntimeException();
    }

    public final void A0A() {
        AnimatorSet r3 = this.A02;
        if (r3 == null) goto L5;
        r3.cancel();
    L5:
        this.A09.removeCallbacks(this.A0A);
        this.A02 = null;
        this.A03 = false;
        this.A00 = 0;
        this.A01 = 0;
    }

    public final void A0B(View... r4) {
        C1g.A09(r4, A01(0, 11, 20));
        this.A04 = r4;
        this.A03 = false;
        this.A02 = new AnimatorSet();
        A04(this.A07);
    }
}
