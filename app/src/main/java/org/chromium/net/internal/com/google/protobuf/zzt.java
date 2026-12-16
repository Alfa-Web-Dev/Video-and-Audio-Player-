package org.chromium.net.internal.com.google.protobuf;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
final class zzt extends zzu {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final InputStream f98541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f98542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f98543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f98544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f98545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f98546l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f98547m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f98548n;

    /* synthetic */ zzt(InputStream r3, int r4, zzq r5) {
        super(null);
        this.f98548n = Integer.MAX_VALUE;
        byte[] r6 = zzay.f98393a;
        this.f98541g = r3;
        this.f98542h = new byte[4096];
        this.f98543i = 0;
        this.f98545k = 0;
        this.f98547m = 0;
    }

    private final void C() {
        int r3 = this.f98543i + this.f98544j;
        this.f98543i = r3;
        int r4 = this.f98547m + r3;
        int r5 = this.f98548n;
        if (r4 <= r5) goto L6;
        int r6 = r4 - r5;
        this.f98544j = r6;
        this.f98543i = r3 - r6;
        return;
    L6:
        this.f98544j = 0;
    }

    private final void D(int r3) {
        if (F(r3) == false) goto L5;
        return;
    L5:
        if (r3 <= ((Integer.MAX_VALUE - this.f98547m) - this.f98545k)) goto L9;
        throw new zzbe("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    L9:
        throw new zzbe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    private static boolean E(int r3, int r4, int r5) {
        if (r5 >= r3) goto L4;
        return true;
    L4:
        if (r4 > (r5 - r3)) goto L10;
        return false;
    L10:
        return true;
    }

    private final boolean F(int r8) {
        int r3 = this.f98545k;
        int r4 = r3 + r8;
        int r5 = this.f98543i;
        if (r4 <= r5) goto L37;
        int r6 = this.f98547m;
        int r7 = r6 + r3;
        if (E(r7, r8, Integer.MAX_VALUE) == false) goto L8;
        return false;
    L8:
        if (E(r7, r8, this.f98548n) == false) goto L10;
        return false;
    L10:
        if (r3 <= 0) goto L38;
        if (r5 <= r3) goto L13;
        byte[] r9 = this.f98542h;
        System.arraycopy(r9, r3, r9, 0, r5 - r3);
    L13:
        r6 = this.f98547m + r3;
        this.f98547m = r6;
        r5 = this.f98543i - r3;
        this.f98543i = r5;
        this.f98545k = 0;
    L38:
        int r10 = this.f98541g.read(this.f98542h, r5, Math.min(4096 - r5, (Integer.MAX_VALUE - r6) - r5));     // Catch: zzbe -> L33
        if (r10 == 0) goto L32;
        if (r10 < (-1)) goto L32;
        if (r10 > 4096) goto L32;
        if (r10 <= 0) goto L30;
        this.f98543i += r10;
        C();
        if (this.f98543i < r8) goto L25;
        return true;
    L25:
        if (F(r8) == true) goto L40;
        return false;
    L40:
        return true;
    L30:
        return false;
    L32:
        throw new IllegalStateException(this.f98541g.getClass() + "#read(byte[]) returned invalid result: " + r10 + "\nThe InputStream implementation is buggy.");
    L33:
        e = move-exception;
        e.d();
        throw e;
    L37:
        throw new IllegalStateException("refillBuffer() called when " + r8 + " bytes were already available in buffer");
    }

    private final byte[] G(int r5, boolean r6) {
        byte[] r7 = H(r5);
        if (r7 == null) goto L5;
        return r7;
    L5:
        int r8 = this.f98545k;
        int r3 = this.f98543i;
        int r4 = r3 - r8;
        this.f98547m += r3;
        this.f98545k = 0;
        this.f98543i = 0;
        List r9 = P(r5 - r4);
        byte[] r10 = new byte[r5];
        System.arraycopy(this.f98542h, r8, r10, 0, r4);
        Iterator r11 = r9.iterator();
    L7:
        if (r11.hasNext() == false) goto L9;
        byte[] r12 = (byte[]) r11.next();
        int r13 = r12.length;
        System.arraycopy(r12, 0, r10, r4, r13);
        r4 = r4 + r13;
        goto L7
    L9:
        return r10;
    }

    private final byte[] H(int r7) {
        if (r7 == 0) goto L4;
        int r3 = this.f98547m;
        int r4 = this.f98545k;
        int r5 = r3 + r4;
        if (E(r5, r7, Integer.MAX_VALUE) == true) goto L38;
        int r6 = this.f98548n;
        if (E(r5, r7, r6) == false) goto L13;
        if (r6 < r5) goto L12;
        O(r6 - r5);
    L12:
        throw new zzbe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    L13:
        int r8 = this.f98543i - r4;
        int r9 = r7 - r8;
        if (r9 >= 4096) goto L41;
    L24:
        byte[] r10 = new byte[r7];
        System.arraycopy(this.f98542h, this.f98545k, r10, 0, r8);
        this.f98547m += this.f98543i;
        this.f98545k = 0;
        this.f98543i = 0;
    L25:
        if (r8 >= r7) goto L36;
        int r11 = this.f98541g.read(r10, r8, r7 - r8);     // Catch: zzbe -> L33
        if (r11 == (-1)) goto L32;
        this.f98547m += r11;
        r8 = r8 + r11;
        goto L25
    L32:
        throw new zzbe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    L33:
        e = move-exception;
        e.d();
        throw e;
    L36:
        return r10;
    L41:
        if (r9 <= this.f98541g.available()) goto L24;
        return null;
    L21:
        e = move-exception;
        e.d();
        throw e;
    L38:
        throw new zzbe("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    L4:
        return zzay.f98393a;
    }

    private final List P(int r7) {
        ArrayList r3 = new ArrayList();
    L3:
        if (r7 <= 0) goto L17;
        int r4 = Math.min(r7, 4096);
        byte[] r5 = new byte[r4];
        int r6 = 0;
    L5:
        if (r6 >= r4) goto L16;
        int r8 = this.f98541g.read(r5, r6, r4 - r6);     // Catch: zzbe -> L13
        if (r8 == (-1)) goto L12;
        this.f98547m += r8;
        r6 = r6 + r8;
        goto L5
    L12:
        throw new zzbe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    L13:
        e = move-exception;
        e.d();
        throw e;
    L16:
        r7 = r7 - r4;
        r3.add(r5);
        goto L3
    L17:
        return r3;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final String A() {
        int r3 = K();
        if (r3 <= 0) goto L9;
        int r4 = this.f98543i;
        int r5 = this.f98545k;
        if (r3 > (r4 - r5)) goto L9;
        String r6 = new String(this.f98542h, r5, r3, StandardCharsets.UTF_8);
        this.f98545k += r3;
        return r6;
    L9:
        if (r3 != 0) goto L12;
        return "";
    L12:
        if (r3 < 0) goto L20;
        if (r3 > this.f98543i) goto L18;
        D(r3);
        String r7 = new String(this.f98542h, this.f98545k, r3, StandardCharsets.UTF_8);
        this.f98545k += r3;
        return r7;
    L18:
        return new String(G(r3, false), StandardCharsets.UTF_8);
    L20:
        throw new zzbe("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final String B() {
        int r3 = K();
        int r4 = this.f98545k;
        int r5 = this.f98543i;
        if (r3 > (r5 - r4)) goto L6;
        if (r3 <= 0) goto L6;
        byte[] r6 = this.f98542h;
        this.f98545k = r4 + r3;
    L15:
        return zzcz.c(r6, r4, r3);
    L6:
        if (r3 != 0) goto L9;
        return "";
    L9:
        if (r3 < 0) goto L17;
        r4 = 0;
        if (r3 > r5) goto L13;
        D(r3);
        r6 = this.f98542h;
        this.f98545k = r3;
        goto L15
    L13:
        r6 = G(r3, false);
        goto L15
    L17:
        throw new zzbe("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public final byte I() {
        if (this.f98545k != this.f98543i) goto L5;
        D(1);
    L5:
        byte[] r3 = this.f98542h;
        int r4 = this.f98545k;
        this.f98545k = r4 + 1;
        return r3[r4];
    }

    public final int J() {
        int r3 = this.f98545k;
        if ((this.f98543i - r3) >= 4) goto L5;
        D(4);
        r3 = this.f98545k;
    L5:
        byte[] r4 = this.f98542h;
        this.f98545k = r3 + 4;
        int r5 = r4[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = r4[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r7 = r4[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r8 = r4[r3 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r9 = r8 << 24;
        return r9 | (((r6 << 8) | r5) | (r7 << 16));
    }

    public final int K() {
        int r3 = this.f98545k;
        int r4 = this.f98543i;
        if (r4 == r3) goto L41;
        byte[] r5 = this.f98542h;
        int r6 = r3 + 1;
        byte r7 = r5[r3];
        if (r7 < 0) goto L10;
        this.f98545k = r6;
        return r7;
    L10:
        if ((r4 - r6) < 9) goto L41;
        int r8 = r3 + 2;
        int r9 = (r5[r6] << 7) ^ r7;
        if (r9 >= 0) goto L14;
        int r10 = r9 ^ (-128);
    L38:
        this.f98545k = r8;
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
        return (int) N();
    }

    public final long L() {
        int r3 = this.f98545k;
        if ((this.f98543i - r3) >= 8) goto L5;
        D(8);
        r3 = this.f98545k;
    L5:
        byte[] r4 = this.f98542h;
        this.f98545k = r3 + 8;
        long r5 = r4[r3];
        long r6 = (((long) r4[r3 + 1]) & 255) << 8;
        long r10 = r4[r3 + 2];
        long r12 = r4[r3 + 3];
        long r14 = r4[r3 + 4];
        long r8 = r4[r3 + 5];
        long r7 = (((r5 & 255) | r6) | ((r10 & 255) << 16)) | ((r12 & 255) << 24);
        long r9 = r8 & 255;
        return (((r4[r3 + 6] & 255) << 48) | ((r7 | ((r14 & 255) << 32)) | (r9 << 40))) | ((((long) r4[r3 + 7]) & 255) << 56);
    }

    public final long M() {
        int r3 = this.f98545k;
        int r4 = this.f98543i;
        if (r4 == r3) goto L44;
        byte[] r5 = this.f98542h;
        int r6 = r3 + 1;
        byte r7 = r5[r3];
        if (r7 < 0) goto L10;
        this.f98545k = r6;
        return r7;
    L10:
        if ((r4 - r6) < 9) goto L44;
        int r8 = r3 + 2;
        int r9 = (r5[r6] << 7) ^ r7;
        if (r9 >= 0) goto L14;
        long r10 = r9 ^ (-128);
    L41:
        this.f98545k = r8;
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
        return N();
    }

    final long N() {
        int r3 = 0;
        long r4 = 0;
    L4:
        if (r3 >= 64) goto L10;
        byte r5 = I();
        r4 = r4 | (((long) (r5 & 127)) << r3);
        if ((r5 & 128) == 0) goto L7;
        r3 = r3 + 7;
        goto L4
    L7:
        return r4;
    L10:
        throw new zzbe("CodedInputStream encountered a malformed varint.");
    }

    public final void O(int r9) {
        int r3 = this.f98543i;
        int r4 = this.f98545k;
        int r5 = r3 - r4;
        if (r9 > r5) goto L8;
        if (r9 < 0) goto L8;
        this.f98545k = r4 + r9;
        return;
    L8:
        if (r9 < 0) goto L49;
        int r6 = this.f98547m + r4;
        if (E(r6, r9, Integer.MAX_VALUE) == true) goto L47;
        int r7 = this.f98548n;
        if (E(r6, r9, r7) == false) goto L17;
        if (r7 < r6) goto L16;
        O(r7 - r6);
    L16:
        throw new zzbe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    L17:
        this.f98547m = r6;
        this.f98543i = 0;
        this.f98545k = 0;
    L18:
        if (r5 >= r9) goto L38;
    L31:
        th = move-exception;
        this.f98547m += r5;
        C();
        throw th;
    L20:
        long r8 = r9 - r5;
        long r10 = this.f98541g.skip(r8);     // Catch: Throwable -> L31 zzbe -> L33
    L23:
        if (r10 < 0) goto L30;
        if (r10 > r8) goto L30;
        if (r10 == 0) goto L38;
        r5 = r5 + ((int) r10);
    L30:
        throw new IllegalStateException(this.f98541g.getClass() + "#skip returned invalid result: " + r10 + "\nThe InputStream implementation is buggy.");     // Catch: Throwable -> L31
    L33:
        e = move-exception;
        e.d();     // Catch: Throwable -> L31
        throw e;     // Catch: Throwable -> L31
    L38:
        this.f98547m += r5;
        C();
        if (r5 >= r9) goto L58;
        int r11 = this.f98543i;
        int r12 = r11 - this.f98545k;
        this.f98545k = r11;
        D(1);
    L41:
        int r13 = r9 - r12;
        int r14 = this.f98543i;
        if (r13 <= r14) goto L44;
        r12 = r12 + r14;
        this.f98545k = r14;
        D(1);
        goto L41
    L44:
        this.f98545k = r13;
        return;
    L58:
        return;
    L47:
        throw new zzbe("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    L49:
        throw new zzbe("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final zzp a() {
        int r3 = K();
        int r4 = this.f98543i;
        int r5 = this.f98545k;
        if (r3 > (r4 - r5)) goto L7;
        if (r3 <= 0) goto L7;
        zzp r6 = zzp.u(this.f98542h, r5, r3, false);
        this.f98545k += r3;
        return r6;
    L7:
        if (r3 == 0) goto L9;
        if (r3 < 0) goto L25;
        byte[] r7 = H(r3);
        if (r7 != null) goto L14;
        int r8 = this.f98545k;
        int r9 = this.f98543i;
        int r10 = r9 - r8;
        this.f98547m += r9;
        this.f98545k = 0;
        this.f98543i = 0;
        List r11 = P(r3 - r10);
        byte[] r12 = new byte[r3];
        System.arraycopy(this.f98542h, r8, r12, 0, r10);
        Iterator r13 = r11.iterator();
    L17:
        if (r13.hasNext() == false) goto L26;
        byte[] r14 = (byte[]) r13.next();
        int r15 = r14.length;
        System.arraycopy(r14, 0, r12, r10, r15);
        r10 = r10 + r15;
        goto L17
    L26:
        return zzp.v(r12, false);
    L21:
        e = move-exception;
        throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
    L14:
        return zzp.u(r7, 0, r7.length, false);
    L25:
        throw new zzbe("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    L9:
        return zzp.f98531b;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final void b(int r3) {
        if (this.f98546l != r3) goto L6;
        return;
    L6:
        throw new zzbe("Protocol message end-group tag did not match expected tag.");
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final void c(int r3) {
        this.f98548n = r3;
        C();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final boolean d() {
        if (this.f98545k == this.f98543i) goto L5;
        return false;
    L5:
        if (F(1) == true) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final boolean e() {
        if (M() == 0) goto L6;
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
        O(8);
        return true;
    L6:
        if (r3 != 2) goto L8;
        O(K());
        return true;
    L8:
        if (r3 == 3) goto L18;
        if (r3 != 4) goto L11;
        i();
        return false;
    L11:
        if (r3 != 5) goto L15;
        O(4);
        return true;
    L15:
        throw new zzbd("Protocol message tag had invalid wire type.");
    L18:
        j();
        b(((r7 >>> 3) << 3) | 4);
        return true;
    L25:
        if ((this.f98543i - this.f98545k) < 10) goto L33;
    L26:
        if (r4 >= 10) goto L32;
        byte[] r8 = this.f98542h;
        int r5 = this.f98545k;
        this.f98545k = r5 + 1;
        if (r8[r5] >= 0) goto L37;
        r4 = r4 + 1;
    L37:
        return true;
    L32:
        throw new zzbe("CodedInputStream encountered a malformed varint.");
    L33:
        if (r4 >= 10) goto L39;
        if (I() >= 0) goto L37;
        r4 = r4 + 1;
        goto L33
    L39:
        throw new zzbe("CodedInputStream encountered a malformed varint.");
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final double k() {
        return Double.longBitsToDouble(L());
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final float l() {
        return Float.intBitsToFloat(J());
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int m() {
        return this.f98547m + this.f98545k;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int n(int r4) {
        if (r4 < 0) goto L14;
        int r3 = this.f98547m + this.f98545k;
        if (r4 > (Integer.MAX_VALUE - r3)) goto L12;
        int r5 = this.f98548n;
        if (E(r3, r4, r5) == true) goto L10;
        this.f98548n = r3 + r4;
        C();
        return r5;
    L10:
        throw new zzbe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    L12:
        throw new zzbe("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    L14:
        throw new zzbe("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int o() {
        return K();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int p() {
        return J();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int q() {
        return K();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int r() {
        return J();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int s() {
        int r3 = K();
        int r4 = r3 >>> 1;
        return (-(r3 & 1)) ^ r4;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int t() {
        if (d() == false) goto L6;
        this.f98546l = 0;
        return 0;
    L6:
        int r3 = K();
        this.f98546l = r3;
        if ((r3 >>> 3) == 0) goto L10;
        return r3;
    L10:
        throw new zzbe("Protocol message contained an invalid tag (zero).");
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final int u() {
        return K();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final long v() {
        return L();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final long w() {
        return M();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final long x() {
        return L();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final long y() {
        long r3 = M();
        long r4 = r3 >>> 1;
        return (-(r3 & 1)) ^ r4;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzu
    public final long z() {
        return M();
    }
}
