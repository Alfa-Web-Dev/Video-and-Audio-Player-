package com.mbridge.msdk.thrid.okio;

import com.inmobi.media.core.config.models.AdConfig;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class f implements Serializable, Comparable<f> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final char[] f56892d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f56893e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f56894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient int f56895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient String f56896c;

    static {
        f56892d = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        f56893e = a(new byte[0]);
    }

    f(byte[] r3) {
        this.f56894a = r3;
    }

    public static f a(byte... r3) {
        if (r3 == null) goto L6;
        return new f((byte[]) r3.clone());
    L6:
        throw new IllegalArgumentException("data == null");
    }

    private f b(String r3) {
        return a(MessageDigest.getInstance(r3).digest(this.f56894a));
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    public static f c(String r3) {
        if (r3 == null) goto L6;
        f r4 = new f(r3.getBytes(u.f56937a));
        r4.f56896c = r3;
        return r4;
    L6:
        throw new IllegalArgumentException("s == null");
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(f r3) {
        return a(r3);
    }

    public String d() {
        return b.a(this.f56894a);
    }

    public boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof f) == false) goto L12;
        f r7 = (f) r6;
        int r3 = r7.j();
        byte[] r4 = this.f56894a;
        if (r3 != r4.length) goto L12;
        if (r7.a(0, r4, 0, r4.length) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public String g() {
        byte[] r3 = this.f56894a;
        char[] r4 = new char[r3.length * 2];
        int r5 = r3.length;
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r6 >= r5) goto L6;
        byte r8 = r3[r6];
        int r9 = r7 + 1;
        char[] r10 = f56892d;
        r4[r7] = r10[(r8 >> 4) & 15];
        r7 = r7 + 2;
        r4[r9] = r10[r8 & 15];
        r6 = r6 + 1;
        goto L3
    L6:
        return new String(r4);
    }

    public f h() {
        return b(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
    }

    public int hashCode() {
        int r3 = this.f56895b;
        if (r3 == 0) goto L5;
        return r3;
    L5:
        int r4 = Arrays.hashCode(this.f56894a);
        this.f56895b = r4;
        return r4;
    }

    public f i() {
        return b("SHA-256");
    }

    public int j() {
        return this.f56894a.length;
    }

    public f k() {
        int r3 = 0;
    L3:
        byte[] r4 = this.f56894a;
        if (r3 >= r4.length) goto L22;
        byte r5 = r4[r3];
        if (r5 < 65) goto L21;
        if (r5 > 90) goto L21;
        byte[] r6 = (byte[]) r4.clone();
        int r7 = r3 + 1;
        r6[r3] = (byte) (r5 + 32);
    L12:
        if (r7 >= r6.length) goto L20;
        byte r8 = r6[r7];
        if (r8 < 65) goto L18;
        if (r8 > 90) goto L18;
        r6[r7] = (byte) (r8 + 32);
    L18:
        r7 = r7 + 1;
        goto L12
    L20:
        return new f(r6);
    L21:
        r3 = r3 + 1;
        goto L3
    L22:
        return this;
    }

    public byte[] l() {
        return (byte[]) this.f56894a.clone();
    }

    public String m() {
        String r3 = this.f56896c;
        if (r3 == null) goto L5;
        return r3;
    L5:
        String r4 = new String(this.f56894a, u.f56937a);
        this.f56896c = r4;
        return r4;
    }

    public String toString() {
        if (this.f56894a.length != 0) goto L6;
        return "[size=0]";
    L6:
        String r3 = m();
        int r4 = a(r3, 64);
        if (r4 == (-1)) goto L9;
        String r5 = r3.substring(0, r4).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (r4 >= r3.length()) goto L19;
        return "[size=" + this.f56894a.length + " text=" + r5 + "…]";
    L19:
        return "[text=" + r5 + "]";
    L9:
        if (this.f56894a.length > 64) goto L13;
        return "[hex=" + g() + "]";
    L13:
        return "[size=" + this.f56894a.length + " hex=" + a(0, 64).g() + "…]";
    }

    public static f a(String r5) {
        if (r5 == null) goto L13;
        if ((r5.length() % 2) != 0) goto L11;
        int r3 = r5.length() / 2;
        byte[] r4 = new byte[r3];
        int r6 = 0;
    L6:
        if (r6 >= r3) goto L9;
        int r7 = r6 * 2;
        r4[r6] = (byte) ((a(r5.charAt(r7)) << 4) + a(r5.charAt(r7 + 1)));
        r6 = r6 + 1;
        goto L6
    L9:
        return a(r4);
    L11:
        throw new IllegalArgumentException("Unexpected hex string: " + r5);
    L13:
        throw new IllegalArgumentException("hex == null");
    }

    public final boolean b(f r3) {
        return a(0, r3, 0, r3.j());
    }

    private static int a(char r3) {
        if (r3 < '0') goto L9;
        if (r3 > '9') goto L9;
        return r3 - '0';
    L9:
        if (r3 < 'a') goto L15;
        if (r3 > 'f') goto L15;
        return r3 - 'W';
    L15:
        if (r3 < 'A') goto L21;
        if (r3 > 'F') goto L21;
        return r3 - '7';
    L21:
        throw new IllegalArgumentException("Unexpected hex digit: " + r3);
    }

    public f a(int r4, int r5) {
        if (r4 < 0) goto L18;
        byte[] r3 = this.f56894a;
        if (r5 > r3.length) goto L16;
        int r6 = r5 - r4;
        if (r6 < 0) goto L14;
        if (r4 == 0) goto L9;
    L11:
        byte[] r7 = new byte[r6];
        System.arraycopy(r3, r4, r7, 0, r6);
        return new f(r7);
    L9:
        if (r5 != r3.length) goto L11;
        return this;
    L14:
        throw new IllegalArgumentException("endIndex < beginIndex");
    L16:
        throw new IllegalArgumentException("endIndex > length(" + this.f56894a.length + ")");
    L18:
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public byte a(int r3) {
        return this.f56894a[r3];
    }

    void a(c r4) {
        byte[] r3 = this.f56894a;
        r4.a(r3, 0, r3.length);
    }

    public boolean a(int r3, f r4, int r5, int r6) {
        return r4.a(r5, this.f56894a, r3, r6);
    }

    public boolean a(int r3, byte[] r4, int r5, int r6) {
        if (r3 < 0) goto L12;
        byte[] r7 = this.f56894a;
        if (r3 > (r7.length - r6)) goto L14;
        if (r5 >= 0) goto L7;
        return false;
    L7:
        if (r5 <= (r4.length - r6)) goto L9;
        return false;
    L9:
        if (u.a(r7, r3, r4, r5, r6) == false) goto L17;
        return true;
    L17:
        return false;
    L14:
        return false;
    L12:
        return false;
    }

    public int a(f r10) {
        int r3 = j();
        int r4 = r10.j();
        int r5 = Math.min(r3, r4);
        int r6 = 0;
    L4:
        if (r6 >= r5) goto L11;
        int r7 = a(r6) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r8 = r10.a(r6) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r7 != r8) goto L8;
        r6 = r6 + 1;
        goto L4
    L8:
        if (r7 >= r8) goto L10;
        return -1;
    L10:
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

    static int a(String r5, int r6) {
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
