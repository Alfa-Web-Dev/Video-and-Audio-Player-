package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0u, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C05690u implements ListIterator {
    public static byte[] A00;
    public static String[] A01;
    public static final C05690u A02 = null;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] - r6) - 29);
        String[] r9 = A01;
        if (r9[3].charAt(4) != r9[6].charAt(4)) goto L8;
        A01[4] = "W86BrAWeae6d9FvxmGtwJGfWCGR1ExqG";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A03() {
        A00 = new byte[]{-42, -9, -20, -7, -24, -5, -16, -10, -11, -89, -16, -6, -89, -11, -10, -5, -89, -6, -4, -9, -9, -10, -7, -5, -20, -21, -89, -19, -10, -7, -89, -7, -20, -24, -21, -76, -10, -11, -13, 0, -89, -22, -10, -13, -13, -20, -22, -5, -16, -10, -11};
        if (A01[4].charAt(5) == 'L') goto L7;
        A01[7] = "q3Fo83D1p5TcLhnq7hcGOS";
        return;
    L7:
        throw new RuntimeException();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object r4) {
        throw new UnsupportedOperationException(A00(0, 51, 106));
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException(A00(0, 51, 106));
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object r4) {
        throw new UnsupportedOperationException(A00(0, 51, 106));
    }

    static {
        A01 = new String[]{"Lh1ctQGI3z0ICKY4sERIgObiaQXEE6st", "", "YrUNUjPJhwTFPahOnKdKEZpQqkqmkMqf", "mt1at7u7GjasOkbUIdXphgeIXmOD3c5Y", "LyUo5DTjg5p2hVh4q93CeOXeBqCAIjFA", "hXpvjK4NhCfyo6HowYXGM", "i3NXtzFRw7DPnENsvqn328A3wBeLdhIf", "5LVzMNXxt"};
        A03();
        A02 = new C05690u();
    }

    public C05690u() {
    }

    private final Void A01() {
        throw new NoSuchElementException();
    }

    private final Void A02() {
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        A01();
        throw null;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return 0;
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object previous() {
        A02();
        throw null;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return -1;
    }
}
