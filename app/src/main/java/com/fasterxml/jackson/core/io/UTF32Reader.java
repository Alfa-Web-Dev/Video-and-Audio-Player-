package com.fasterxml.jackson.core.io;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.CharConversionException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class UTF32Reader extends BaseReader {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final boolean f31936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected char f31937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f31938i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f31939j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final boolean f31940k;

    public UTF32Reader(IOContext r3, InputStream r4, byte[] r5, int r6, int r7, boolean r8) {
        super(r3, r4, r5, r6, r7);
        boolean r9 = false;
        this.f31937h = 0;
        this.f31938i = 0;
        this.f31939j = 0;
        this.f31936g = r8;
        if (r4 == null) goto L5;
        r9 = true;
    L5:
        this.f31940k = r9;
    }

    private boolean j(int r7) {
        this.f31939j += this.f31887e - r7;
        if (r7 > 0) goto L5;
        this.f31886d = 0;
        InputStream r8 = this.f31884b;
        if (r8 != null) goto L14;
        int r9 = -1;
    L15:
        if (r9 >= 1) goto L23;
        this.f31887e = 0;
        if (r9 < 0) goto L19;
        h();
        goto L23
    L19:
        if (this.f31940k == false) goto L21;
        d();
    L21:
        return false;
    L23:
        this.f31887e = r9;
    L24:
        int r10 = this.f31887e;
        if (r10 >= 4) goto L38;
        InputStream r3 = this.f31884b;
        if (r3 != null) goto L29;
        int r11 = -1;
    L30:
        if (r11 >= 1) goto L37;
        if (r11 < 0) goto L33;
    L36:
        h();
        goto L37
    L33:
        if (this.f31940k == false) goto L35;
        d();
    L35:
        l(this.f31887e, 4);
    L37:
        this.f31887e += r11;
        goto L24
    L29:
        byte[] r4 = this.f31885c;
        r11 = r3.read(r4, r10, r4.length - r10);
        goto L30
    L38:
        return true;
    L14:
        r9 = r8.read(this.f31885c);
        goto L15
    L5:
        if (this.f31886d <= 0) goto L10;
        int r5 = 0;
    L7:
        if (r5 >= r7) goto L9;
        byte[] r6 = this.f31885c;
        r6[r5] = r6[this.f31886d + r5];
        r5 = r5 + 1;
        goto L7
    L9:
        this.f31886d = 0;
    L10:
        this.f31887e = r7;
        goto L24
    }

    private void k(int r5, int r6, String r7) {
        int r3 = (this.f31939j + this.f31886d) - 1;
        throw new CharConversionException("Invalid UTF-32 character 0x" + Integer.toHexString(r5) + r7 + " at char #" + (this.f31938i + r6) + ", byte #" + r3 + ")");
    }

    private void l(int r6, int r7) {
        int r3 = this.f31939j + r6;
        throw new CharConversionException("Unexpected EOF in the middle of a 4-byte UTF-32 char: got " + r6 + ", needed " + r7 + ", at char #" + this.f31938i + ", byte #" + r3 + ")");
    }

    @Override // com.fasterxml.jackson.core.io.BaseReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() {
        super.close();
    }

    @Override // com.fasterxml.jackson.core.io.BaseReader, java.io.Reader
    public /* bridge */ /* synthetic */ int read() {
        return super.read();
    }

    @Override // java.io.Reader
    public int read(char[] r7, int r8, int r9) {
        if (this.f31885c != null) goto L6;
        return -1;
    L6:
        if (r9 >= 1) goto L8;
        return r9;
    L8:
        if (r8 >= 0) goto L10;
    L11:
        e(r7, r8, r9);
    L12:
        int r10 = r9 + r8;
        char r3 = this.f31937h;
        if (r3 == 0) goto L15;
        int r4 = r8 + 1;
        r7[r8] = r3;
        this.f31937h = 0;
    L21:
        if (r4 >= r10) goto L41;
        int r5 = this.f31886d;
        if (this.f31936g == false) goto L26;
        byte[] r6 = this.f31885c;
        int r11 = ((r6[r5] << 24) | ((r6[r5 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r6[r5 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        int r12 = r6[r5 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    L25:
        int r13 = r12 | r11;
        this.f31886d = r5 + 4;
        if (r13 > 65535) goto L30;
    L37:
        int r14 = r4 + 1;
        r7[r4] = (char) r13;
        if (this.f31886d >= this.f31887e) goto L35;
        r4 = r14;
    L35:
        r4 = r14;
        goto L41
    L30:
        if (r13 <= 1114111) goto L32;
        k(r13, r4 - r8, "(above " + Integer.toHexString(1114111) + ") ");
    L32:
        int r15 = r13 - 65536;
        r14 = r4 + 1;
        r7[r4] = (char) ((r15 >> 10) + 55296);
        r13 = 56320 | (r15 & AnalyticsListener.EVENT_DRM_KEYS_LOADED);
        if (r14 >= r10) goto L34;
        r4 = r14;
        goto L37
    L34:
        this.f31937h = (char) r13;
        goto L35
    L26:
        byte[] r16 = this.f31885c;
        r11 = ((r16[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r16[r5 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r16[r5 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        r12 = r16[r5 + 3] << 24;
    L41:
        int r17 = r4 - r8;
        this.f31938i += r17;
        return r17;
    L15:
        int r18 = this.f31887e - this.f31886d;
        if (r18 < 4) goto L18;
    L20:
        r4 = r8;
        goto L21
    L18:
        if (j(r18) == true) goto L20;
        return -1;
    L10:
        if ((r8 + r9) <= r7.length) goto L12;
        goto L11
    }
}
