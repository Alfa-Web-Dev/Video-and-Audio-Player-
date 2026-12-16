package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ov, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2326ov {
    public static String[] A01;
    public static final ThreadLocal<C2326ov> A02 = null;
    public final C2309oe A00;

    static {
        A01 = new String[]{"vWOWhJ9TqiA1ty478f", "MWb8A3Nd6tPLcAimCp0hVAmYX6QHiaZm", "Xd3YBUkiMhOleC4V056rVyOXhinwtSii", "tT8mJINbcEXXPPmKiWyTepfA0JHaFg93", "WoudJsrKOqRuVhNYSdRTZjqc00A0B3WY", "YTheXaZSxrm1KPF5Yd", "huHeChgRkwF7QVPgKoMeW6tLhEc13T9K", "ASVM8zHOtJrSOKsDwpZwweqDqvgS8KFW"};
        A02 = new ThreadLocal();
    }

    public C2326ov() {
        this.A00 = new C2309oe();
    }

    public static C2309oe A00() {
        return A02().A00;
    }

    public static C2309oe A01(C2325ou r3) {
        C2309oe currentStackTraces = new C2309oe(A00());
        currentStackTraces.add(r3);
        return currentStackTraces;
    }

    public static C2326ov A02() {
        C2326ov r3 = A02.get();
        String[] r4 = A01;
        String r5 = r4[6];
        String r6 = r4[2];
        if (r5.charAt(1) == r6.charAt(1)) goto L9;
        String[] r7 = A01;
        r7[7] = "JnfSkSuIf6osqUQGv4Nkh0Vi2QZsQFPV";
        r7[4] = "e9u3CRl6fKpCeCDR9nRPR0cml03xK1Bs";
        if (r3 != null) goto L10;
        C2326ov r8 = new C2326ov();
        A02.set(r8);
        return r8;
    L10:
        return r3;
    L9:
        throw new RuntimeException();
    }

    public static void A03(AbstractRunnableC2321oq r3) {
        C2309oe r4 = r3.A06();
        if (r4 == null) goto L6;
        C2309oe createRunnableAsyncStackTrace = A02().A00;
        createRunnableAsyncStackTrace.addAll(r4);
        return;
    }

    public static void A04(AbstractRunnableC2321oq r3) {
        C2309oe r4 = r3.A06();
        if (r4 == null) goto L6;
        C2309oe createRunnableAsyncStackTrace = A02().A00;
        createRunnableAsyncStackTrace.removeAll(r4);
        return;
    }
}
