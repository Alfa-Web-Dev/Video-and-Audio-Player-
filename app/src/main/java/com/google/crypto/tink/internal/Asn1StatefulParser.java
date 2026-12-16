package com.google.crypto.tink.internal;

import com.inmobi.media.core.config.models.AdConfig;
import java.math.BigInteger;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class Asn1StatefulParser implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f39057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f39058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f39059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f39060d;

    public static class Asn1ParserException extends Exception {
        public Asn1ParserException(String r3) {
            super(r3);
        }
    }

    public Asn1StatefulParser(byte[] r3) {
        this.f39057a = r3;
        this.f39058b = 0;
        this.f39059c = r3.length;
        this.f39060d = false;
    }

    private void d() {
        if (this.f39060d == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Parser is closed");
    }

    private int k() {
        int r3 = this.f39058b;
        if (r3 >= this.f39059c) goto L7;
        byte[] r4 = this.f39057a;
        this.f39058b = r3 + 1;
        return r4[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    L7:
        throw new Asn1ParserException("Failed to parse ASN.1 DER encoded key");
    }

    private int m() {
        int r3 = k();
        if ((r3 & 128) == 0) goto L5;
        int r4 = r3 & 127;
        if (r4 == 0) goto L37;
        if (r4 > 4) goto L35;
        if ((this.f39058b + r4) > this.f39059c) goto L33;
        int r5 = 0;
        int r6 = 0;
    L16:
        if (r5 >= r4) goto L25;
        int r7 = k();
        if (r5 != 0) goto L23;
        if (r7 != 0) goto L23;
        throw new Asn1ParserException("Failed to parse ASN.1 DER encoded key");
    L23:
        r6 = (r6 << 8) | r7;
        r5 = r5 + 1;
        goto L16
    L25:
        if (r6 < 128) goto L31;
        if (r6 < 0) goto L31;
        if ((this.f39058b + r6) > this.f39059c) goto L31;
        return r6;
    L31:
        throw new Asn1ParserException("Failed to parse ASN.1 DER encoded key");
    L33:
        throw new Asn1ParserException("Failed to parse ASN.1 DER encoded key");
    L35:
        throw new Asn1ParserException("Failed to parse ASN.1 DER encoded key");
    L37:
        throw new Asn1ParserException("Failed to parse ASN.1 DER encoded key");
    L5:
        if ((this.f39058b + r3) > this.f39059c) goto L8;
        return r3;
    L8:
        throw new Asn1ParserException("Failed to parse ASN.1 DER encoded key");
    }

    private int r(byte r3) {
        if (((byte) k()) != r3) goto L7;
        return m();
    L7:
        throw new Asn1ParserException("Failed to parse ASN.1 DER encoded key");
    }

    public byte B() {
        d();
        int r3 = this.f39058b;
        if (r3 >= this.f39059c) goto L7;
        return this.f39057a[r3];
    L7:
        throw new Asn1ParserException("Failed to parse ASN.1 DER encoded key");
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.f39060d == true) goto L10;
        this.f39060d = true;
        if (this.f39058b < this.f39059c) goto L9;
        return;
    L9:
        throw new Asn1ParserException("Failed to parse ASN.1 DER encoded key");
    }

    public byte[] h() {
        d();
        int r3 = r((byte) 3);
        if (r3 == 0) goto L11;
        byte[] r4 = this.f39057a;
        int r5 = this.f39058b;
        byte r6 = r4[r5];
        if (r6 != 0) goto L9;
        byte[] r7 = Arrays.copyOfRange(r4, r5 + 1, r5 + r3);
        this.f39058b += r3;
        return r7;
    L9:
        throw new Asn1ParserException("Non-zero number of unused bits in ASN.1 DER BIT STRING is not supported. Number of unused bits provided was: " + r6);
    L11:
        throw new Asn1ParserException("Invalid ASN.1 DER: BIT STRING length is 0");
    }

    public BigInteger l() {
        d();
        int r3 = r((byte) 2);
        if (r3 == 0) goto L23;
        if (r3 <= 1) goto L20;
        byte[] r4 = this.f39057a;
        int r5 = this.f39058b;
        byte r6 = r4[r5];
        byte r7 = r4[r5 + 1];
        if (r6 != 0) goto L14;
        if ((r7 & 128) != 0) goto L14;
        throw new Asn1ParserException("Failed to parse ASN.1 DER encoded key");
    L14:
        if (r6 != (-1)) goto L20;
        if ((r7 & 128) == 0) goto L20;
        throw new Asn1ParserException("Failed to parse ASN.1 DER encoded key");
    L20:
        byte[] r8 = this.f39057a;
        int r9 = this.f39058b;
        byte[] r10 = Arrays.copyOfRange(r8, r9, r9 + r3);
        this.f39058b += r3;
        return new BigInteger(r10);
    L23:
        throw new Asn1ParserException("Failed to parse ASN.1 DER encoded key");
    }

    public byte[] n() {
        d();
        int r3 = r((byte) 4);
        byte[] r4 = this.f39057a;
        int r5 = this.f39058b;
        byte[] r6 = Arrays.copyOfRange(r4, r5, r5 + r3);
        this.f39058b += r3;
        return r6;
    }

    public byte[] p() {
        d();
        int r3 = r((byte) 6);
        byte[] r4 = this.f39057a;
        int r5 = this.f39058b;
        byte[] r6 = Arrays.copyOfRange(r4, r5, r5 + r3);
        this.f39058b += r3;
        return r6;
    }

    public Asn1StatefulParser q() {
        d();
        int r3 = r((byte) 48);
        int r4 = this.f39058b;
        this.f39058b = r4 + r3;
        return new Asn1StatefulParser(this.f39057a, r4, r3 + r4);
    }

    public Asn1StatefulParser t(byte r4) {
        d();
        int r5 = r(r4);
        int r3 = this.f39058b;
        this.f39058b = r3 + r5;
        return new Asn1StatefulParser(this.f39057a, r3, r5 + r3);
    }

    public boolean y() {
        d();
        if (this.f39058b >= this.f39059c) goto L6;
        return true;
    L6:
        return false;
    }

    private Asn1StatefulParser(byte[] r3, int r4, int r5) {
        this.f39057a = r3;
        this.f39058b = r4;
        this.f39059c = r5;
    }
}
