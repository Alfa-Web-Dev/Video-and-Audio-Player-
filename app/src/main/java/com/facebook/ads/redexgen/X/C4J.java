package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4J, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C4J extends C9I {
    public static byte[] A04;
    public static String[] A05;
    public long A00;
    public Uri A01;
    public RandomAccessFile A02;
    public boolean A03;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A04, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] ^ r6) ^ 97;
        if (A05[3].length() == 2) goto L9;
        A05[1] = "BiFtKsTsKHuTzxx7WRivUc2wwuFB0nwx";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A02() {
        A04 = new byte[]{34, 45, 40, 33, 23, 54, 39, 22, 33, 37, 32, 11, 52, 33, 42, 45, 34, 39, 46, 24, 57, 40, 25, 46, 42, 47, 25, 10, 13, 3, 92, 91, 64, 9, 65, 72, 90, 9, 88, 92, 76, 91, 80, 9, 72, 71, 77, 6, 70, 91, 9, 79, 91, 72, 78, 68, 76, 71, 93, 5, 9, 94, 65, 64, 74, 65, 9, 72, 91, 76, 9, 71, 70, 93, 9, 90, 92, 89, 89, 70, 91, 93, 76, 77, 7, 9, 109, 64, 77, 9, 80, 70, 92, 9, 74, 72, 69, 69, 9, 124, 91, 64, 7, 89, 72, 91, 90, 76, 1, 0, 9, 70, 71, 9, 72, 9, 90, 93, 91, 64, 71, 78, 9, 74, 70, 71, 93, 72, 64, 71, 64, 71, 78, 9, 14, 22, 14, 9, 70, 91, 9, 14, 10, 14, 22, 9, 124, 90, 76, 9, 124, 91, 64, 7, 79, 91, 70, 68, 111, 64, 69, 76, 1, 71, 76, 94, 9, 111, 64, 69, 76, 1, 89, 72, 93, 65, 0, 0, 9, 93, 70, 9, 72, 95, 70, 64, 77, 9, 93, 65, 64, 90, 7, 9, 89, 72, 93, 65, 20, 12, 90, 5, 88, 92, 76, 91, 80, 20, 12, 90, 5, 79, 91, 72, 78, 68, 76, 71, 93, 20, 12, 90};
        String[] r3 = A05;
        String r4 = r3[7];
        String r5 = r3[2];
        if (r4.length() == r5.length()) goto L7;
        A05[1] = "s4LqZs2EifV3KCLXXJ3kh5WphwR6HAJv";
        return;
    L7:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.T8
    @MetaExoPlayerCustomization
    public final long AHw(NX r6) throws T3 {
        AbstractC1093Mt.A02(A01(0, 15, 37));
        Uri r3 = r6.A06;
        this.A01 = r3;
        A0G(r6);
        this.A02 = A00(r3);
        this.A02.seek(r6.A04);     // Catch: IOException -> L14 Throwable -> L17
        if (r6.A03 != (-1)) goto L7;
        long r4 = this.A02.length() - r6.A04;     // Catch: IOException -> L14 Throwable -> L17
    L6:
        this.A00 = r4;     // Catch: IOException -> L14 Throwable -> L17
        AbstractC1093Mt.A00();
        if (this.A00 < 0) goto L13;
        this.A03 = true;
        A0H(r6);
        return this.A00;
    L13:
        throw new T3(null, null, 2008);
    L7:
        r4 = r6.A03;     // Catch: IOException -> L14 Throwable -> L17
    L14:
        e = move-exception;
        throw new T3(e, 2000);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        AbstractC1093Mt.A00();
        throw th;
    }

    static {
        A05 = new String[]{"Yc4WoaZdFJMJ9uTba3tQwWrY6eh33xr", "5u9VAsqQgD7mlDRuRSNULE8mOn0eCSCg", "7J4CRjncvNSgpi2BI", "PiLFj8GUqvFKlc1xVERBwXj", "zArSeAjUxVRmJ9PPxMGa9BQ3Fh66uXY2", "RfEK3IcwKyNQIjLi55njmQOR4", "Ol1KGNVkUDNpsZMjKv6JCJ3BA9AF9dzY", "Ew0ukZtT7"};
        A02();
    }

    public C4J() {
        super(false);
    }

    public static RandomAccessFile A00(Uri r6) throws T3 {
        int r3 = 2006;
        return new RandomAccessFile((String) AbstractC1062Ln.A01(r6.getPath()), A01(29, 1, 16));
    L11:
        e = move-exception;
        if (TextUtils.isEmpty(r6.getQuery()) == false) goto L24;
        if (TextUtils.isEmpty(r6.getFragment()) == false) goto L24;
        if (N1.A02 >= 21) goto L19;
    L22:
        r3 = 2005;
    L21:
        throw new T3(e, r3);
    L19:
        if (NZ.A01(e.getCause()) == false) goto L22;
    L24:
        throw new T3(String.format(A01(30, 192, 72), new Object[]{r6.getPath(), r6.getQuery(), r6.getFragment()}), e, 1004);
    L8:
        e = move-exception;
        throw new T3(e, 2006);
    L5:
        e = move-exception;
        throw new T3(e, 2000);
    }

    @Override // com.facebook.ads.redexgen.X.T8
    public final Uri AA2() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.T8
    public final void close() throws T3 {
        this.A01 = null;
    L10:
        e = move-exception;
        throw new T3(e, 2000);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        this.A02 = null;
        if (this.A03 == false) goto L17;
        this.A03 = false;
        A0E();
    L17:
        throw th;
    L4:
        if (this.A02 == null) goto L6;
        this.A02.close();     // Catch: IOException -> L10 Throwable -> L13
    L6:
        this.A02 = null;
        if (this.A03 == false) goto L21;
        this.A03 = false;
        A0E();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.KR
    @MetaExoPlayerCustomization
    public final int read(byte[] r6, int r7, int r8) throws T3 {
        if (r8 != 0) goto L24;
        return 0;
    L24:
        if (this.A00 != 0) goto L25;
        return -1;
    L25:
        AbstractC1093Mt.A02(A01(15, 14, 42));     // Catch: IOException -> L18 Throwable -> L21
        int r4 = ((RandomAccessFile) N1.A0f(this.A02)).read(r6, r7, (int) Math.min(this.A00, r8));     // Catch: IOException -> L18 Throwable -> L21
        AbstractC1093Mt.A00();
        String[] r3 = A05;
        String r5 = r3[7];
        String r9 = r3[2];
        int r10 = r5.length();
        int bytesRead = r9.length();
        if (r10 == bytesRead) goto L17;
        A05[6] = "ZcR3PPQ1h9JeS6ZEzkV1vzLetiegvzmd";
        if (r4 <= 0) goto L15;
        this.A00 -= (long) r4;
        A0F(r4);
    L15:
        return r4;
    L17:
        throw new RuntimeException();
    L18:
        e = move-exception;
        throw new T3(e, 2000);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        AbstractC1093Mt.A00();
        throw th;
    }
}
