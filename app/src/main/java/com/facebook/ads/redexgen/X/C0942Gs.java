package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0942Gs extends AbstractRunnableC2321oq {
    public static String[] A01;
    public final /* synthetic */ C0940Gq A00;

    static {
        A01 = new String[]{"Ghau2wrk1frvp21ETj6mp24XqInrZhWz", "17fIRlTyn5cqQeNpKhzMID", "pR32sk291HY6M3I9Rqv7DOtrmJFLMHGG", "lklFRXjqHO02dLIfiJk5MunT6DW2lX4u", "pu6rG6tzkOYAls8kWhwJFGkhlkg8qDKn", "lnKlSHHeiiV2wTMqAgm3Jfjv4MIuVQTY", "NrilDOC5Woxhobx5Zl8i48KFnKR1bBLL", "sE8NFlpROkCeKIAQdfQPoEsulpgCWNDW"};
    }

    public C0942Gs(C0940Gq r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2321oq
    public final void A07() {
        C0940Gq.A00(this.A00);
        if (C0940Gq.A01(this.A00) > 0) goto L12;
    L5:
        this.A00.A0B();
        String[] r3 = A01;
        String r4 = r3[5];
        String r5 = r3[6];
        if (r4.charAt(14) == r5.charAt(14)) goto L10;
        String[] r6 = A01;
        r6[5] = "LjJXLz5e9h3DI08dt7Kr5SwInwXqLWiO";
        r6[6] = "Pc0bl4Jkvuydlkjlb12SvYG2JTb7UQAm";
        return;
    L10:
        throw new RuntimeException();
    L12:
        Thread.sleep(C0940Gq.A01(this.A00));     // Catch: InterruptedException -> L11
        goto L5
    }
}
