package com.facebook.ads.redexgen.X;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1064Lp {
    public static byte[] A02;
    public final File A00;
    public final File A01;

    static {
        A02();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 109);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A02 = new byte[]{12, 88, 67, 12, 78, 77, 79, 71, 89, 92, 12, 74, 69, 64, 73, 12, 113, 61, 62, 52, 78, 123, 96, 98, 102, 108, 73, 102, 99, 106, 71, 107, 113, 104, 96, 106, 35, 112, 36, 103, 118, 97, 101, 112, 97, 36, 70, 106, 112, 105, 97, 107, 34, 113, 37, 119, 96, 107, 100, 104, 96, 37, 99, 108, 105, 96, 37};
    }

    public C1064Lp(File r5) {
        this.A01 = r5;
        this.A00 = new File(r5.getPath() + A00(16, 4, 50));
    }

    private void A01() {
        if (this.A00.exists() == false) goto L6;
        this.A01.delete();
        this.A00.renameTo(this.A01);
        return;
    }

    public final C1063Lo A03() throws IOException {
        if (this.A01.exists() == true) goto L5;
    L23:
        return new C1063Lo(this.A01);
    L11:
        e = move-exception;
        File r4 = this.A01.getParentFile();
        String r3 = A00(30, 16, 105);
        if (r4 == null) goto L22;
        if (r4.mkdirs() == false) goto L22;
        File parent = this.A01;     // Catch: FileNotFoundException -> L18
        return new C1063Lo(parent);
    L18:
        e = move-exception;
        throw new IOException(r3 + this.A01, e);
    L22:
        throw new IOException(r3 + this.A01, e);
    L5:
        if (this.A00.exists() == false) goto L7;
        this.A01.delete();
        goto L23
    L7:
        if (this.A01.renameTo(this.A00) == true) goto L23;
        MV.A07(A00(20, 10, 98), A00(46, 21, 104) + this.A01 + A00(0, 16, 65) + this.A00);
        goto L23
    }

    public final InputStream A04() throws FileNotFoundException {
        A01();
        return new FileInputStream(this.A01);
    }

    public final void A05() {
        this.A01.delete();
        this.A00.delete();
    }

    public final void A06(OutputStream r3) throws IOException {
        r3.close();
        this.A00.delete();
    }

    public final boolean A07() {
        if (this.A01.exists() == false) goto L5;
    L6:
        return true;
    L5:
        if (this.A00.exists() == true) goto L6;
        return false;
    }
}
