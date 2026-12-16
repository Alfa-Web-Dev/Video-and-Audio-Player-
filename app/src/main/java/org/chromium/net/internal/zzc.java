package org.chromium.net.internal;

/* JADX INFO: loaded from: classes7.dex */
public final class zzc {
    public static void a(String r3, boolean r4) {
        zzf.a().c(r3, r4);
    }

    public static void b(String r3, long r4, long r5, long r6, int r7) {
        int r8 = d(r4);
        int r9 = d(1);
        int r10 = d(1000000);
        zzf.a().a("Net.ProxyChangeListener.RegistrationTime", r8, r9, r10, 50);
    }

    public static void c(String r6, int r7, int r8) {
        zzf.a().b(r6, r7, 1, r8, r8 + 1);
    }

    private static int d(long r3) {
        if (r3 <= 2147483647L) goto L7;
        return Integer.MAX_VALUE;
    L7:
        if (r3 >= (-2147483648L)) goto L11;
        return Integer.MIN_VALUE;
    L11:
        return (int) r3;
    }
}
