package com.bytedance.sdk.component.nf.qam.nf;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class sh implements Serializable, Comparable<sh> {
    public static final sh lej = null;
    public static final Charset nf = null;
    static final char[] qam = null;
    transient int jdl;
    final byte[] sh;
    transient String wc;

    static {
        qam = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        nf = Charset.forName("UTF-8");
        lej = qam(new byte[0]);
    }

    sh(byte[] r3) {
        this.sh = r3;
    }

    public static sh qam(byte... r3) {
        if (r3 == null) goto L6;
        return new sh((byte[]) r3.clone());
    L6:
        throw new IllegalArgumentException("data == null");
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(sh r3) {
        return qam(r3);
    }

    public boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof sh) == false) goto L12;
        sh r7 = (sh) r6;
        int r3 = r7.lej();
        byte[] r4 = this.sh;
        if (r3 != r4.length) goto L12;
        if (r7.qam(0, r4, 0, r4.length) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        int r3 = this.jdl;
        if (r3 == 0) goto L5;
        return r3;
    L5:
        int r4 = Arrays.hashCode(this.sh);
        this.jdl = r4;
        return r4;
    }

    public int lej() {
        return this.sh.length;
    }

    public String nf() {
        byte[] r3 = this.sh;
        char[] r4 = new char[r3.length * 2];
        int r5 = r3.length;
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r6 >= r5) goto L6;
        byte r8 = r3[r6];
        int r9 = r7 + 1;
        char[] r10 = qam;
        r4[r7] = r10[(r8 >> 4) & 15];
        r7 = r7 + 2;
        r4[r9] = r10[r8 & 15];
        r6 = r6 + 1;
        goto L3
    L6:
        return new String(r4);
    }

    public byte[] sh() {
        return (byte[]) this.sh.clone();
    }

    public String toString() {
        if (this.sh.length != 0) goto L6;
        return "[size=0]";
    L6:
        String r3 = qam();
        int r4 = qam(r3, 64);
        if (r4 == (-1)) goto L9;
        String r5 = r3.substring(0, r4).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (r4 >= r3.length()) goto L19;
        return "[size=" + this.sh.length + " text=" + r5 + "…]";
    L19:
        return "[text=" + r5 + "]";
    L9:
        if (this.sh.length > 64) goto L13;
        return "[hex=" + nf() + "]";
    L13:
        return "[size=" + this.sh.length + " hex=" + qam(0, 64).nf() + "…]";
    }

    public String qam() {
        String r3 = this.wc;
        if (r3 == null) goto L5;
        return r3;
    L5:
        String r4 = new String(this.sh, nf);
        this.wc = r4;
        return r4;
    }

    public sh qam(int r4, int r5) {
        if (r4 < 0) goto L18;
        byte[] r3 = this.sh;
        if (r5 > r3.length) goto L16;
        int r6 = r5 - r4;
        if (r6 < 0) goto L14;
        if (r4 == 0) goto L9;
    L11:
        byte[] r7 = new byte[r6];
        System.arraycopy(r3, r4, r7, 0, r6);
        return new sh(r7);
    L9:
        if (r5 != r3.length) goto L11;
        return this;
    L14:
        throw new IllegalArgumentException("endIndex < beginIndex");
    L16:
        throw new IllegalArgumentException("endIndex > length(" + this.sh.length + ")");
    L18:
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public byte qam(int r3) {
        return this.sh[r3];
    }

    public boolean qam(int r3, sh r4, int r5, int r6) {
        return r4.qam(r5, this.sh, r3, r6);
    }

    public boolean qam(int r3, byte[] r4, int r5, int r6) {
        if (r3 < 0) goto L12;
        byte[] r7 = this.sh;
        if (r3 > (r7.length - r6)) goto L14;
        if (r5 >= 0) goto L7;
        return false;
    L7:
        if (r5 <= (r4.length - r6)) goto L9;
        return false;
    L9:
        if (xi.qam(r7, r3, r4, r5, r6) == false) goto L17;
        return true;
    L17:
        return false;
    L14:
        return false;
    L12:
        return false;
    }

    public int qam(sh r10) {
        int r3 = lej();
        int r4 = r10.lej();
        int r5 = Math.min(r3, r4);
        int r6 = 0;
    L4:
        if (r6 >= r5) goto L11;
        int r7 = qam(r6) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r8 = r10.qam(r6) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r7 != r8) goto L7;
        r6 = r6 + 1;
        goto L4
    L7:
        if (r7 >= r8) goto L9;
        return -1;
    L9:
        return 1;
    L11:
        if (r3 != r4) goto L13;
        return 0;
    L13:
        if (r3 >= r4) goto L15;
        return -1;
    L15:
        return 1;
    }

    static int qam(String r5, int r6) {
        int r3 = r5.length();
        int r4 = 0;
        int r7 = 0;
    L3:
        if (r4 >= r3) goto L18;
        if (r7 == r6) goto L5;
        int r8 = r5.codePointAt(r4);
        if (Character.isISOControl(r8) == false) goto L13;
        if (r8 == 10) goto L13;
        if (r8 == 13) goto L13;
        return -1;
    L13:
        if (r8 == 65533) goto L23;
        r7 = r7 + 1;
        r4 = r4 + Character.charCount(r8);
        goto L3
    L23:
        return -1;
    L5:
        return r4;
    L18:
        return r5.length();
    }
}
