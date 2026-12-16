package com.pgl.ssdk;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f58729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q f58730b;

        public a(long r3, q r4) {
            this.f58729a = r3;
            this.f58730b = r4;
        }

        public q a() {
            return this.f58730b;
        }

        public long b() {
            return this.f58729a;
        }
    }

    public static a a(q r11, t r12) {
        long r3 = r12.a();
        long r4 = r12.c() + r3;
        long r5 = r12.e();
        if (r4 != r5) goto L31;
        if (r3 < 32) goto L29;
        ByteBuffer r13 = r11.a(r3 - 24, 24);
        ByteOrder r6 = ByteOrder.LITTLE_ENDIAN;
        r13.order(r6);
        if (r13.getLong(8) != 2334950737559900225L) goto L27;
        if (r13.getLong(16) != 3617552046287187010L) goto L27;
        long r7 = r13.getLong(0);
        if (r7 < r13.capacity()) goto L25;
        if (r7 > 2147483639) goto L25;
        long r8 = (int) (8 + r7);
        long r9 = r3 - r8;
        if (r9 < 0) goto L23;
        ByteBuffer r14 = r11.a(r9, 8);
        r14.order(r6);
        long r10 = r14.getLong(0);
        if (r10 != r7) goto L21;
        return new a(r9, r11.a(r9, r8));
    L21:
        throw new b("APK Signing Block sizes in header and footer do not match: " + r10 + " vs " + r7);
    L23:
        throw new b("APK Signing Block offset out of range: ".concat(String.valueOf(r9)));
    L25:
        throw new b("APK Signing Block size out of range: ".concat(String.valueOf(r7)));
    L27:
        throw new b("No APK Signing Block before ZIP Central Directory");
    L29:
        throw new b("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(r3)));
    L31:
        throw new b("ZIP Central Directory is not immediately followed by End of Central Directory. CD end: " + r4 + ", EoCD start: " + r5);
    }

    public static t a(q r10) {
        o<ByteBuffer, Long> r11 = p.a(r10);
        if (r11 == null) goto L15;
        ByteBuffer r9 = r11.a();
        long r7 = r11.b().longValue();
        r9.order(ByteOrder.LITTLE_ENDIAN);
        long r3 = p.c(r9);
        if (r3 > r7) goto L13;
        long r4 = p.d(r9);
        long r5 = r3 + r4;
        if (r5 > r7) goto L11;
        return new t(r3, r4, p.e(r9), r7, r9);
    L11:
        throw new s("ZIP Central Directory overlaps with End of Central Directory. CD end: " + r5 + ", EoCD start: " + r7);
    L13:
        throw new s("ZIP Central Directory start offset out of range: " + r3 + ". ZIP End of Central Directory offset: " + r7);
    L15:
        throw new s("ZIP End of Central Directory record not found");
    }
}
