package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.is, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1958is {
    public static byte[] A06;
    public static String[] A07;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public InterfaceC1956iq A04;
    public ArrayList<RecyclerView.ItemAnimator.ItemAnimatorFinishedListener> A05;

    public static String A08(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A06, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 42);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A09() {
        A06 = new byte[]{85, 84, 123, 84, 83, 87, 91, 78, 83, 85, 84, 73, 124, 83, 84, 83, 73, 82, 95, 94};
    }

    public abstract void A0H();

    public abstract void A0I();

    public abstract void A0L(AbstractC1980jE r3);

    public abstract boolean A0M();

    public abstract boolean A0N(AbstractC1980jE r3);

    public abstract boolean A0O(AbstractC1980jE r3, C1957ir r4, C1957ir r5);

    public abstract boolean A0P(AbstractC1980jE r3, C1957ir r4, C1957ir r5);

    public abstract boolean A0Q(AbstractC1980jE r3, C1957ir r4, C1957ir r5);

    public abstract boolean A0R(AbstractC1980jE r3, AbstractC1980jE r4, C1957ir r5, C1957ir r6);

    static {
        A07 = new String[]{"wCFFy4v0UHolBGzubHhtaTK0KlaK5TU8", "WXL", "veTi", "n3", "rW28yUWMMTgiQlEcIz6smwE3e87Fn5Ax", "QU5acghFPGL2KQJts4swUt9W5A9MK8iM", "qIZlYUWuFA6tmX766BSANKSPkXlWbMWT", "RhPzJuizv3JTUr3AZhw4zLdz5ZpO"};
        A09();
    }

    public AbstractC1958is() {
        this.A04 = null;
        this.A05 = new ArrayList();
        this.A00 = 120;
        this.A03 = 120;
        this.A02 = 250;
        this.A01 = 250;
    }

    public static int A06(AbstractC1980jE r7) {
        int r6 = AbstractC1980jE.A0B(r7) & 14;
        if (r7.A0m() == false) goto L6;
        return 4;
    L6:
        int flags = r6 & 4;
        if (flags != 0) goto L18;
        int r5 = r7.A0U();
        int r4 = r7.A0R();
        String[] r3 = A07;
        String r8 = r3[3];
        String r9 = r3[1];
        int oldPos = r8.length();
        int flags2 = r9.length();
        if (oldPos == flags2) goto L17;
        A07[0] = "z6mPnscAmNwlAliMzxZ9cFQDVALsWjfG";
        if (r5 == (-1)) goto L19;
        if (r4 == (-1)) goto L20;
        if (r5 != r4) goto L15;
        return r6;
    L15:
        return r6 | 2048;
    L20:
        return r6;
    L19:
        return r6;
    L17:
        throw new RuntimeException();
    L18:
        return r6;
    }

    private final C1957ir A07() {
        return new C1957ir();
    }

    public final long A0A() {
        return this.A00;
    }

    public final long A0B() {
        return this.A01;
    }

    public final long A0C() {
        return this.A02;
    }

    public final long A0D() {
        return this.A03;
    }

    public final C1957ir A0E(C1977jB r3, AbstractC1980jE r4) {
        return A07().A01(r4);
    }

    public final C1957ir A0F(C1977jB r3, AbstractC1980jE r4, int r5, List<Object> payloads) {
        return A07().A01(r4);
    }

    public final void A0G() {
        int count = this.A05.size();
        if (0 >= count) goto L6;
        this.A05.get(0);
        throw new NullPointerException(A08(0, 20, 16));
    L6:
        this.A05.clear();
    }

    public final void A0J(InterfaceC1956iq r3) {
        this.A04 = r3;
    }

    public final void A0K(AbstractC1980jE r3) {
        if (this.A04 == null) goto L6;
        this.A04.ADr(r3);
        return;
    }

    public boolean A0S(AbstractC1980jE r3, List<Object> payloads) {
        return A0N(r3);
    }
}
