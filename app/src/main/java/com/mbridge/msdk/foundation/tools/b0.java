package com.mbridge.msdk.foundation.tools;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes5.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f54110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f54111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private char[] f54112c;

    public b0(int r3) {
        this(new byte[r3], 0);
    }

    public static int b(String r6) {
        int r3 = r6.length();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L18;
        int r7 = r4 + 1;
        char r8 = r6.charAt(r4);
        if (r8 < 128) goto L6;
        if (r8 < 2048) goto L10;
        if (r8 < 55296) goto L17;
        if (r8 > 57343) goto L17;
        r4 = r4 + 2;
        r5 = r5 + 4;
    L17:
        r5 = r5 + 3;
    L7:
        r4 = r7;
        goto L3
    L10:
        r5 = r5 + 2;
        goto L7
    L6:
        r5 = r5 + 1;
        goto L7
    L18:
        return r5;
    }

    public static int f(int r3) {
        if ((r3 >> 7) != 0) goto L7;
        return 1;
    L7:
        if ((r3 >> 14) != 0) goto L11;
        return 2;
    L11:
        if ((r3 >> 21) != 0) goto L15;
        return 3;
    L15:
        if ((r3 >> 28) != 0) goto L18;
        return 4;
    L18:
        return 5;
    }

    public byte a() {
        byte[] r3 = this.f54110a;
        int r4 = this.f54111b;
        this.f54111b = r4 + 1;
        return r3[r4];
    }

    public float c() {
        return Float.intBitsToFloat(d());
    }

    public long d(int r10) {
        byte[] r3 = this.f54110a;
        long r4 = ((((long) r3[r10]) & 255) | ((((long) r3[r10 + 1]) & 255) << 8)) | ((((long) r3[r10 + 2]) & 255) << 16);
        long r5 = r4 | ((((long) r3[r10 + 3]) & 255) << 24);
        long r6 = r5 | ((((long) r3[r10 + 4]) & 255) << 32);
        int r7 = r10 + 6;
        long r8 = r6 | ((((long) r3[r10 + 5]) & 255) << 40);
        return (r8 | ((((long) r3[r7]) & 255) << 48)) | (((long) r3[r10 + 7]) << 56);
    }

    public long e() {
        long r3 = d(this.f54111b);
        this.f54111b += 8;
        return r3;
    }

    public int g() {
        byte[] r3 = this.f54110a;
        int r4 = this.f54111b;
        int r5 = r4 + 1;
        this.f54111b = r5;
        byte r6 = r3[r4];
        if ((r6 >> 7) != 0) goto L5;
        return r6;
    L5:
        int r7 = r4 + 2;
        this.f54111b = r7;
        int r8 = r3[r5] << 7;
        int r9 = r8 | (r6 & 127);
        if ((r9 >> 14) != 0) goto L8;
        return r9;
    L8:
        int r10 = r4 + 3;
        this.f54111b = r10;
        int r11 = (r9 & 16383) | (r3[r7] << 14);
        if ((r11 >> 21) != 0) goto L11;
        return r11;
    L11:
        int r12 = r4 + 4;
        this.f54111b = r12;
        int r13 = (r11 & 2097151) | (r3[r10] << 21);
        if ((r13 >> 28) != 0) goto L14;
        return r13;
    L14:
        this.f54111b = r4 + 5;
        int r14 = r3[r12] << 28;
        return r14 | (r13 & 268435455);
    }

    public void h(int r3) {
        this.f54111b = c(this.f54111b, r3);
    }

    public b0(byte[] r3, int r4) {
        this.f54112c = null;
        this.f54110a = r3;
        this.f54111b = r4;
    }

    private char[] c(int r3) {
        char[] r4 = this.f54112c;
        if (r4 != null) goto L9;
        if (r3 > 256) goto L7;
        this.f54112c = new char[256];
    L12:
        return this.f54112c;
    L7:
        this.f54112c = new char[2048];
        goto L12
    L9:
        if (r4.length >= r3) goto L12;
        this.f54112c = new char[2048];
        goto L12
    }

    long a(int r10, int r11) {
        long r3 = 0;
        if (r11 > 0) goto L5;
        return 0;
    L5:
        int r4 = r11 >> 3;
        int r12 = r11 & 7;
        int r5 = 0;
        int r6 = r10;
        int r7 = 0;
    L6:
        if (r7 >= r4) goto L8;
        r3 = r3 ^ d(r6);
        r6 = r6 + 8;
        r7 = r7 + 1;
        goto L6
    L8:
        int r13 = r12 << 3;
    L9:
        if (r5 >= r13) goto L11;
        r3 = r3 ^ ((((long) this.f54110a[r6]) & 255) << r5);
        r5 = r5 + 8;
        r6 = r6 + 1;
        goto L9
    L11:
        int r14 = (r10 & 7) << 3;
        return (r3 >>> (64 - r14)) | (r3 << r14);
    }

    public int d() {
        byte[] r3 = this.f54110a;
        int r4 = this.f54111b;
        int r5 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r5;
        int r7 = r4 + 3;
        int r8 = r6 | ((r3[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        this.f54111b = r4 + 4;
        return (r3[r7] << 24) | r8;
    }

    public short f() {
        byte[] r3 = this.f54110a;
        int r4 = this.f54111b;
        int r5 = r4 + 1;
        int r6 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.f54111b = r4 + 2;
        return (short) ((r3[r5] << 8) | r6);
    }

    public byte[] b(int r5) {
        byte[] r3 = new byte[r5];
        System.arraycopy(this.f54110a, this.f54111b, r3, 0, r5);
        this.f54111b += r5;
        return r3;
    }

    public String e(int r3) {
        if (r3 >= 0) goto L5;
        return null;
    L5:
        if (r3 != 0) goto L8;
        return "";
    L8:
        String r4 = a(r3);
        this.f54111b += r3;
        return r4;
    }

    private String a(int r10) {
        if (r10 > 2048) goto L5;
        char[] r3 = c(r10);
        byte[] r4 = this.f54110a;
        int r5 = this.f54111b;
        int r11 = r10 + r5;
        int r6 = 0;
    L7:
        if (r5 >= r11) goto L18;
        int r7 = r5 + 1;
        byte r8 = r4[r5];
        if (r8 > 0) goto L10;
        if (r8 < (-32)) goto L13;
        if (r8 < (-16)) goto L16;
        byte r9 = r4[r7];
        int r12 = r5 + 3;
        byte r13 = r4[r5 + 2];
        r5 = r5 + 4;
        int r14 = ((((r9 & 63) << 12) | ((r8 & 7) << 18)) | ((r13 & 63) << 6)) | (r4[r12] & 63);
        int r15 = r6 + 1;
        r3[r6] = (char) ((r14 >>> 10) + 55232);
        r6 = r6 + 2;
        r3[r15] = (char) ((r14 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + 56320);
        goto L7
    L16:
        int r16 = r5 + 2;
        r5 = r5 + 3;
        r3[r6] = (char) ((((r4[r7] & 63) << 6) | ((r8 & 15) << 12)) | (r4[r16] & 63));
        r6 = r6 + 1;
        goto L7
    L13:
        r5 = r5 + 2;
        r3[r6] = (char) ((r4[r7] & 63) | ((r8 & 31) << 6));
        r6 = r6 + 1;
        goto L7
    L10:
        r3[r6] = (char) r8;
        r6 = r6 + 1;
        r5 = r7;
        goto L7
    L18:
        if (r5 > r11) goto L22;
        return new String(r3, 0, r6);
    L22:
        throw new IllegalArgumentException("Invalid String");
    L5:
        return new String(this.f54110a, this.f54111b, r10, StandardCharsets.UTF_8);
    }

    public b0(byte[] r3) {
        this(r3, 0);
    }

    public double b() {
        return Double.longBitsToDouble(e());
    }

    public void g(int r6) {
        byte[] r3 = this.f54110a;
        int r4 = this.f54111b;
        r3[r4] = (byte) r6;
        r3[r4 + 1] = (byte) (r6 >> 8);
        int r5 = r4 + 3;
        r3[r4 + 2] = (byte) (r6 >> 16);
        this.f54111b = r4 + 4;
        r3[r5] = (byte) (r6 >> 24);
    }

    public void b(int r5, int r6) {
        byte[] r3 = this.f54110a;
        r3[r5] = (byte) r6;
        int r4 = r5 + 2;
        r3[r5 + 1] = (byte) (r6 >> 8);
        r3[r4] = (byte) (r6 >> 16);
        r3[r5 + 3] = (byte) (r6 >> 24);
    }

    public void c(String r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.isEmpty() == true) goto L8;
        a(r3);
        return;
    }

    public int c(int r4, int r5) {
    L3:
        if ((r5 & (-128)) == 0) goto L5;
        this.f54110a[r4] = (byte) ((r5 & 127) | 128);
        r5 = r5 >>> 7;
        r4 = r4 + 1;
        goto L3
    L5:
        int r3 = r4 + 1;
        this.f54110a[r4] = (byte) r5;
        return r3;
    }

    public final void a(byte r4) {
        byte[] r3 = this.f54110a;
        int r5 = this.f54111b;
        this.f54111b = r5 + 1;
        r3[r5] = r4;
    }

    public void a(byte[] r5) {
        int r3 = r5.length;
        if (r3 <= 0) goto L6;
        System.arraycopy(r5, 0, this.f54110a, this.f54111b, r3);
        this.f54111b += r3;
        return;
    }

    public void a(long r3) {
        a(this.f54111b, r3);
        this.f54111b += 8;
    }

    public void a(int r6, long r7) {
        byte[] r3 = this.f54110a;
        r3[r6] = (byte) r7;
        r3[r6 + 1] = (byte) (r7 >> 8);
        r3[r6 + 2] = (byte) (r7 >> 16);
        r3[r6 + 3] = (byte) (r7 >> 24);
        r3[r6 + 4] = (byte) (r7 >> 32);
        r3[r6 + 5] = (byte) (r7 >> 40);
        r3[r6 + 6] = (byte) (r7 >> 48);
        r3[r6 + 7] = (byte) (r7 >> 56);
    }

    public void a(short r5) {
        byte[] r3 = this.f54110a;
        int r4 = this.f54111b;
        int r6 = r4 + 1;
        r3[r4] = (byte) r5;
        this.f54111b = r4 + 2;
        r3[r6] = (byte) (r5 >> 8);
    }

    private void a(String r10) {
        byte[] r3 = this.f54110a;
        int r4 = this.f54111b;
        int r5 = r10.length();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L18;
        int r7 = r6 + 1;
        char r8 = r10.charAt(r6);
        if (r8 < 128) goto L6;
        if (r8 < 2048) goto L10;
        if (r8 < 55296) goto L17;
        if (r8 > 57343) goto L17;
        r6 = r6 + 2;
        int r9 = ((r8 << '\n') + r10.charAt(r7)) - 56613888;
        r3[r4] = (byte) ((r9 >>> 18) | 240);
        r3[r4 + 1] = (byte) (((r9 >>> 12) & 63) | 128);
        int r11 = r4 + 3;
        r3[r4 + 2] = (byte) (((r9 >>> 6) & 63) | 128);
        r4 = r4 + 4;
        r3[r11] = (byte) ((r9 & 63) | 128);
    L17:
        r3[r4] = (byte) ((r8 >>> '\f') | 224);
        int r12 = r4 + 2;
        r3[r4 + 1] = (byte) (((r8 >>> 6) & 63) | 128);
        r4 = r4 + 3;
        r3[r12] = (byte) ((r8 & '?') | 128);
    L7:
        r6 = r7;
        goto L3
    L10:
        int r13 = r4 + 1;
        r3[r4] = (byte) ((r8 >>> 6) | 192);
        r4 = r4 + 2;
        r3[r13] = (byte) ((r8 & '?') | 128);
        goto L7
    L6:
        r3[r4] = (byte) r8;
        r4 = r4 + 1;
        goto L7
    L18:
        this.f54111b = r4;
    }
}
