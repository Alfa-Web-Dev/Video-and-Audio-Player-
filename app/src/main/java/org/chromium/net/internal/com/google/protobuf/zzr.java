package org.chromium.net.internal.com.google.protobuf;

import com.inmobi.media.core.config.models.AdConfig;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
abstract class zzr extends zzu {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f98535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f98536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f98537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f98538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f98539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f98540l;

    /* synthetic */ zzr(byte[] r3, int r4, int r5, boolean r6, zzq r7) {
        super(null);
        this.f98540l = Integer.MAX_VALUE;
        this.f98535g = r3;
        this.f98536h = r5;
        this.f98537i = r5;
        this.f98538j = 0;
    }

    private final void D(int r3) {
        this.f98540l = r3;
        int r4 = this.f98536h;
        if (r3 <= r4) goto L5;
        r3 = r4;
    L5:
        this.f98537i = r3;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final String A() {
        int r3 = H();
        if (r3 <= 0) goto L9;
        int r4 = this.f98537i;
        int r5 = this.f98538j;
        if (r3 > (r4 - r5)) goto L9;
        String r6 = new String(this.f98535g, r5, r3, StandardCharsets.UTF_8);
        this.f98538j += r3;
        return r6;
    L9:
        if (r3 != 0) goto L12;
        return "";
    L12:
        if (r3 >= 0) goto L16;
        throw new zzbe("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    L16:
        throw new zzbe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final String B() {
        int r3 = H();
        if (r3 <= 0) goto L9;
        int r4 = this.f98537i;
        int r5 = this.f98538j;
        if (r3 > (r4 - r5)) goto L9;
        String r6 = zzcz.c(this.f98535g, r5, r3);
        this.f98538j += r3;
        return r6;
    L9:
        if (r3 != 0) goto L12;
        return "";
    L12:
        if (r3 > 0) goto L16;
        throw new zzbe("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    L16:
        throw new zzbe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final void C(int r3) {
        if (r3 < 0) goto L8;
        int r4 = this.f98537i;
        int r5 = this.f98538j;
        if (r3 > (r4 - r5)) goto L8;
        this.f98538j = r5 + r3;
        return;
    L8:
        if (r3 >= 0) goto L12;
        throw new zzbe("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    L12:
        throw new zzbe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final byte E() {
        int r3 = this.f98538j;
        if (r3 == this.f98537i) goto L7;
        byte[] r4 = this.f98535g;
        this.f98538j = r3 + 1;
        return r4[r3];
    L7:
        throw new zzbe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final int F() {
        int r3 = this.f98538j;
        if ((this.f98537i - r3) < 4) goto L7;
        byte[] r4 = this.f98535g;
        this.f98538j = r3 + 4;
        int r5 = r4[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = r4[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r7 = r4[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r8 = r4[r3 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r9 = r8 << 24;
        return r9 | (((r6 << 8) | r5) | (r7 << 16));
    L7:
        throw new zzbe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    protected abstract int G();

    protected abstract int H();

    protected final int I() {
        int r3 = this.f98538j;
        int r4 = this.f98537i;
        if (r4 == r3) goto L41;
        byte[] r5 = this.f98535g;
        int r6 = r3 + 1;
        byte r7 = r5[r3];
        if (r7 < 0) goto L10;
        this.f98538j = r6;
        return r7;
    L10:
        if ((r4 - r6) < 9) goto L41;
        int r8 = r3 + 2;
        int r9 = (r5[r6] << 7) ^ r7;
        if (r9 >= 0) goto L14;
        int r10 = r9 ^ (-128);
    L38:
        this.f98538j = r8;
        return r10;
    L14:
        int r11 = r3 + 3;
        int r12 = (r5[r8] << 14) ^ r9;
        if (r12 < 0) goto L18;
        r10 = r12 ^ 16256;
    L17:
        r8 = r11;
        goto L38
    L18:
        int r13 = r3 + 4;
        int r14 = r12 ^ (r5[r11] << 21);
        if (r14 >= 0) goto L22;
        r10 = (-2080896) ^ r14;
    L21:
        r8 = r13;
        goto L38
    L22:
        r11 = r3 + 5;
        byte r15 = r5[r13];
        int r16 = (r14 ^ (r15 << 28)) ^ 266354560;
        if (r15 >= 0) goto L36;
        r13 = r3 + 6;
        if (r5[r11] >= 0) goto L37;
        r11 = r3 + 7;
        if (r5[r13] >= 0) goto L36;
        r13 = r3 + 8;
        if (r5[r11] >= 0) goto L37;
        r11 = r3 + 9;
        if (r5[r13] >= 0) goto L36;
        int r17 = r3 + 10;
        if (r5[r11] < 0) goto L41;
        r8 = r17;
        r10 = r16;
    L37:
        r10 = r16;
    L36:
        r10 = r16;
    L41:
        return (int) L();
    }

    public final long J() {
        int r3 = this.f98538j;
        if ((this.f98537i - r3) < 8) goto L7;
        byte[] r4 = this.f98535g;
        this.f98538j = r3 + 8;
        long r5 = r4[r3];
        long r6 = (((long) r4[r3 + 1]) & 255) << 8;
        long r10 = r4[r3 + 2];
        long r12 = r4[r3 + 3];
        long r14 = r4[r3 + 4];
        long r8 = r4[r3 + 5];
        long r7 = (((r5 & 255) | r6) | ((r10 & 255) << 16)) | ((r12 & 255) << 24);
        long r9 = r8 & 255;
        return (((r4[r3 + 6] & 255) << 48) | ((r7 | ((r14 & 255) << 32)) | (r9 << 40))) | ((((long) r4[r3 + 7]) & 255) << 56);
    L7:
        throw new zzbe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final long K() {
        int r3 = this.f98538j;
        int r4 = this.f98537i;
        if (r4 == r3) goto L44;
        byte[] r5 = this.f98535g;
        int r6 = r3 + 1;
        byte r7 = r5[r3];
        if (r7 < 0) goto L10;
        this.f98538j = r6;
        return r7;
    L10:
        if ((r4 - r6) < 9) goto L44;
        int r8 = r3 + 2;
        int r9 = (r5[r6] << 7) ^ r7;
        if (r9 >= 0) goto L14;
        long r10 = r9 ^ (-128);
    L41:
        this.f98538j = r8;
        return r10;
    L14:
        int r11 = r3 + 3;
        int r12 = (r5[r8] << 14) ^ r9;
        if (r12 < 0) goto L18;
        r10 = r12 ^ 16256;
    L17:
        r8 = r11;
        goto L41
    L18:
        int r13 = r3 + 4;
        int r14 = r12 ^ (r5[r11] << 21);
        if (r14 >= 0) goto L21;
        long r15 = (-2080896) ^ r14;
        r8 = r13;
        r10 = r15;
        goto L41
    L21:
        r11 = r3 + 5;
        long r16 = (((long) r5[r13]) << 28) ^ ((long) r14);
        if (r16 < 0) goto L24;
        r10 = r16 ^ 266354560;
        goto L17
    L24:
        r8 = r3 + 6;
        long r17 = (((long) r5[r11]) << 35) ^ r16;
        if (r17 >= 0) goto L28;
        long r18 = -34093383808L;
    L27:
        r10 = r17 ^ r18;
        goto L41
    L28:
        int r19 = r3 + 7;
        long r20 = r17 ^ (((long) r5[r8]) << 42);
        if (r20 < 0) goto L32;
        long r21 = 4363953127296L;
    L31:
        r10 = r20 ^ r21;
        r8 = r19;
        goto L41
    L32:
        r8 = r3 + 8;
        r17 = r20 ^ (((long) r5[r19]) << 49);
        if (r17 >= 0) goto L35;
        r18 = -558586000294016L;
        goto L27
    L35:
        r19 = r3 + 9;
        r20 = r17 ^ (((long) r5[r8]) << 56);
        if (r20 < 0) goto L38;
        r21 = 71499008037633920L;
        goto L31
    L38:
        r8 = r3 + 10;
        long r22 = r20 ^ (((long) r5[r19]) << 63);
        if (r22 < 0) goto L44;
        r10 = r22 ^ (-9151873028817141888L);
    L44:
        return L();
    }

    final long L() {
        int r3 = 0;
        long r4 = 0;
    L4:
        if (r3 >= 64) goto L10;
        byte r5 = E();
        r4 = r4 | (((long) (r5 & 127)) << r3);
        if ((r5 & 128) == 0) goto L7;
        r3 = r3 + 7;
        goto L4
    L7:
        return r4;
    L10:
        throw new zzbe("CodedInputStream encountered a malformed varint.");
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final zzp a() {
        int r3 = H();
        if (r3 <= 0) goto L8;
        int r4 = this.f98537i;
        int r5 = this.f98538j;
        if (r3 > (r4 - r5)) goto L8;
        zzp r6 = zzp.u(this.f98535g, r5, r3, false);
        this.f98538j += r3;
        return r6;
    L8:
        if (r3 == 0) goto L10;
        if (r3 <= 0) goto L16;
        int r7 = this.f98537i;
        int r8 = this.f98538j;
        if (r3 > (r7 - r8)) goto L16;
        int r9 = r3 + r8;
        this.f98538j = r9;
        return zzp.v(Arrays.copyOfRange(this.f98535g, r8, r9), false);
    L16:
        if (r3 > 0) goto L20;
        throw new zzbe("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    L20:
        throw new zzbe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    L10:
        return zzp.f98531b;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final void b(int r3) {
        if (this.f98539k != r3) goto L6;
        return;
    L6:
        throw new zzbe("Protocol message end-group tag did not match expected tag.");
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final void c(int r3) {
        D(r3);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final boolean d() {
        if (this.f98538j != this.f98537i) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final boolean e() {
        if (K() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final boolean f(int r7) {
        int r3 = r7 & 7;
        int r4 = 0;
        if (r3 == 0) goto L25;
        if (r3 != 1) goto L6;
        C(8);
        return true;
    L6:
        if (r3 != 2) goto L8;
        C(H());
        return true;
    L8:
        if (r3 == 3) goto L18;
        if (r3 != 4) goto L11;
        i();
        return false;
    L11:
        if (r3 != 5) goto L15;
        C(4);
        return true;
    L15:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L18:
        j();
        b(((r7 >>> 3) << 3) | 4);
        return true;
    L25:
        if ((this.f98537i - this.f98538j) < 10) goto L33;
    L26:
        if (r4 >= 10) goto L32;
        byte[] r8 = this.f98535g;
        int r5 = this.f98538j;
        this.f98538j = r5 + 1;
        if (r8[r5] >= 0) goto L37;
        r4 = r4 + 1;
    L37:
        return true;
    L32:
        throw new zzbe("CodedInputStream encountered a malformed varint.");
    L33:
        if (r4 >= 10) goto L39;
        if (E() >= 0) goto L37;
        r4 = r4 + 1;
        goto L33
    L39:
        throw new zzbe("CodedInputStream encountered a malformed varint.");
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final double k() {
        return Double.longBitsToDouble(J());
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final float l() {
        return Float.intBitsToFloat(F());
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int m() {
        return this.f98538j;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int n(int r3) {
        if (r3 < 0) goto L17;
        int r4 = this.f98538j;
        int r5 = r4 + r3;
        if (r5 >= 0) goto L10;
        r5 = Integer.MAX_VALUE;
        if (r3 <= (Integer.MAX_VALUE - r4)) goto L10;
        throw new zzbe("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    L10:
        int r6 = this.f98540l;
        if (r5 > r6) goto L15;
        D(r5);
        return r6;
    L15:
        throw new zzbe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    L17:
        throw new zzbe("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int o() {
        return G();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int p() {
        return F();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int q() {
        return G();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int r() {
        return F();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int s() {
        int r3 = H();
        int r4 = r3 >>> 1;
        return (-(r3 & 1)) ^ r4;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int t() {
        if (d() == false) goto L6;
        this.f98539k = 0;
        return 0;
    L6:
        int r3 = H();
        this.f98539k = r3;
        if ((r3 >>> 3) == 0) goto L10;
        return r3;
    L10:
        throw new zzbe("Protocol message contained an invalid tag (zero).");
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int u() {
        return H();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final long v() {
        return J();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final long w() {
        return K();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final long x() {
        return J();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final long y() {
        long r3 = K();
        long r4 = r3 >>> 1;
        return (-(r3 & 1)) ^ r4;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final long z() {
        return K();
    }
}
