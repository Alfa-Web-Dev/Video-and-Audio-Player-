package com.facebook.ads.redexgen.X;

import java.util.Deque;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2407qH {
    public static String[] A05;
    public String A00;
    public final int A01;
    public final int A02;
    public final Deque<String> A03;
    public final Deque<String> A04;

    static {
        A05 = new String[]{"YlFlQWjICGV8ywqag1b6Ay", "5zJBssfwfWeqrXRnFZsUzQPBIx8wM7U1", "dym1tHqC1dmHFSZgnmQvvBCyptXRCFyE", "ReBl50wuVZKzAeHcErw", "r5gi9DkEhDoZU86", "diW2RgJl9ou5SRwuprc", "1r89rpPGUWvit", "BXJhCJIGpStJQsMIN6w6cfyx8EdHGsbw"};
    }

    public C2407qH(int r3, int r4) {
        this.A02 = r3;
        this.A01 = r4;
        this.A04 = new LinkedList();
        this.A03 = new LinkedList();
        this.A00 = null;
    }

    public final Iterable<String> A00() {
        return this.A03;
    }

    public final Iterable<String> A01() {
        return this.A04;
    }

    public final String A02() {
        return this.A00;
    }

    public final void A03() {
        if (this.A00 == null) goto L8;
        this.A04.addLast(this.A00);
        if (this.A04.size() <= this.A02) goto L8;
        this.A04.removeFirst();
    L8:
        if (this.A03.size() <= 0) goto L12;
        this.A00 = this.A03.removeFirst();
        return;
    L12:
        if (A05[4].length() == 3) goto L15;
        String[] r3 = A05;
        r3[5] = "rBMTTnNnBAlsPJgH9pl";
        r3[3] = "RhxgQAx1k3YbBH8x5Ji";
        this.A00 = null;
        return;
    L15:
        throw new RuntimeException();
    }

    public final void A04(String r3) {
        this.A03.addLast(r3);
        if (this.A03.size() > this.A01) goto L6;
        return;
    L6:
        if (this.A00 == null) goto L8;
        this.A04.addLast(this.A00);
    L8:
        this.A00 = this.A03.removeFirst();
        if (this.A04.size() <= this.A02) goto L12;
        this.A04.removeFirst();
        return;
    }
}
