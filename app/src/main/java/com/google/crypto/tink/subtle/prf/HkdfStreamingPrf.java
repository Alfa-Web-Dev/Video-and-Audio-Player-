package com.google.crypto.tink.subtle.prf;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.internal.EnumTypeProtoConverter;
import com.google.crypto.tink.prf.HkdfPrfKey;
import com.google.crypto.tink.prf.HkdfPrfParameters;
import com.google.crypto.tink.subtle.EngineFactory;
import com.google.crypto.tink.subtle.Enums;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@AccessesPartialKey
public class HkdfStreamingPrf implements StreamingPrf {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final EnumTypeProtoConverter f41659d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Enums.HashType f41660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f41661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f41662c;

    /* JADX INFO: renamed from: com.google.crypto.tink.subtle.prf.HkdfStreamingPrf$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f41663a = null;

        static {
            int[] r3 = new int[Enums.HashType.values().length];
            f41663a = r3;
            r3[Enums.HashType.f41525a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            f41663a[Enums.HashType.f41527c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            f41663a[Enums.HashType.f41528d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            f41663a[Enums.HashType.f41529e.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    private class HkdfInputStream extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f41664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Mac f41665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f41666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ByteBuffer f41667d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f41668e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ HkdfStreamingPrf f41669f;

        public HkdfInputStream(HkdfStreamingPrf r3, byte[] r4) {
            this.f41669f = r3;
            this.f41668e = -1;
            this.f41664a = Arrays.copyOf(r4, r4.length);
        }

        private void d() {
            this.f41665b = (Mac) EngineFactory.f41518c.a(HkdfStreamingPrf.e(HkdfStreamingPrf.b(this.f41669f)));     // Catch: GeneralSecurityException -> L12
            if (HkdfStreamingPrf.d(this.f41669f) != null) goto L6;
        L9:
            this.f41665b.init(new SecretKeySpec(new byte[this.f41665b.getMacLength()], HkdfStreamingPrf.e(HkdfStreamingPrf.b(this.f41669f))));
        L10:
            this.f41665b.update(HkdfStreamingPrf.c(this.f41669f));
            this.f41666c = this.f41665b.doFinal();
            ByteBuffer r3 = ByteBuffer.allocate(0);
            this.f41667d = r3;
            HkdfStreamingPrf.f(r3).mark();
            this.f41668e = 0;
            return;
        L6:
            if (HkdfStreamingPrf.d(this.f41669f).length == 0) goto L9;
            this.f41665b.init(new SecretKeySpec(HkdfStreamingPrf.d(this.f41669f), HkdfStreamingPrf.e(HkdfStreamingPrf.b(this.f41669f))));
        L12:
            e = move-exception;
            throw new IOException("Creating HMac failed", e);
        }

        private void h() {
            this.f41665b.init(new SecretKeySpec(this.f41666c, HkdfStreamingPrf.e(HkdfStreamingPrf.b(this.f41669f))));
            HkdfStreamingPrf.f(this.f41667d).reset();
            this.f41665b.update(this.f41667d);
            this.f41665b.update(this.f41664a);
            int r3 = this.f41668e + 1;
            this.f41668e = r3;
            this.f41665b.update((byte) r3);
            ByteBuffer r4 = ByteBuffer.wrap(this.f41665b.doFinal());
            this.f41667d = r4;
            HkdfStreamingPrf.f(r4).mark();
        }

        @Override // java.io.InputStream
        public int read() {
            byte[] r3 = new byte[1];
            int r4 = read(r3, 0, 1);
            if (r4 != 1) goto L7;
            return r3[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        L7:
            if (r4 != (-1)) goto L10;
            return r4;
        L10:
            throw new IOException("Reading failed");
        }

        @Override // java.io.InputStream
        public int read(byte[] r3) {
            return read(r3, 0, r3.length);
        }

        @Override // java.io.InputStream
        public int read(byte[] r4, int r5, int r6) {
        L5:
            e = move-exception;
            this.f41665b = null;
            throw new IOException("HkdfInputStream failed", e);
        L3:
            if (this.f41668e != (-1)) goto L7;
            d();     // Catch: GeneralSecurityException -> L5
        L7:
            int r3 = 0;
        L8:
            if (r3 >= r6) goto L17;
            if (this.f41667d.hasRemaining() == false) goto L12;
        L15:
            int r7 = Math.min(r6 - r3, this.f41667d.remaining());     // Catch: GeneralSecurityException -> L5
            this.f41667d.get(r4, r5, r7);     // Catch: GeneralSecurityException -> L5
            r5 = r5 + r7;
            r3 = r3 + r7;
            goto L8
        L12:
            if (this.f41668e == 255) goto L17;
            h();     // Catch: GeneralSecurityException -> L5
        L17:
            return r3;
        }
    }

    static {
        f41659d = EnumTypeProtoConverter.a().a(Enums.HashType.f41525a, HkdfPrfParameters.HashType.f39633b).a(Enums.HashType.f41526b, HkdfPrfParameters.HashType.f39634c).a(Enums.HashType.f41527c, HkdfPrfParameters.HashType.f39635d).a(Enums.HashType.f41528d, HkdfPrfParameters.HashType.f39636e).a(Enums.HashType.f41529e, HkdfPrfParameters.HashType.f39637f).b();
    }

    public HkdfStreamingPrf(Enums.HashType r3, byte[] r4, byte[] r5) {
        this.f41660a = r3;
        this.f41661b = Arrays.copyOf(r4, r4.length);
        this.f41662c = Arrays.copyOf(r5, r5.length);
    }

    static /* bridge */ /* synthetic */ Enums.HashType b(HkdfStreamingPrf r3) {
        return r3.f41660a;
    }

    static /* bridge */ /* synthetic */ byte[] c(HkdfStreamingPrf r3) {
        return r3.f41661b;
    }

    static /* bridge */ /* synthetic */ byte[] d(HkdfStreamingPrf r3) {
        return r3.f41662c;
    }

    static /* bridge */ /* synthetic */ String e(Enums.HashType r3) {
        return h(r3);
    }

    static /* bridge */ /* synthetic */ Buffer f(ByteBuffer r3) {
        return i(r3);
    }

    public static StreamingPrf g(HkdfPrfKey r4) {
        Bytes r3 = r4.f().e();
        Enums.HashType r5 = (Enums.HashType) f41659d.c(r4.f().c());
        byte[] r6 = r4.e().d(InsecureSecretKeyAccess.a());
        if (r3 != null) goto L5;
        byte[] r7 = new byte[0];
    L7:
        return new HkdfStreamingPrf(r5, r6, r7);
    L5:
        r7 = r3.d();
        goto L7
    }

    private static String h(Enums.HashType r3) {
        int r4 = AnonymousClass1.f41663a[r3.ordinal()];
        if (r4 != 1) goto L5;
        return "HmacSha1";
    L5:
        if (r4 != 2) goto L7;
        return "HmacSha256";
    L7:
        if (r4 != 3) goto L9;
        return "HmacSha384";
    L9:
        if (r4 != 4) goto L13;
        return "HmacSha512";
    L13:
        throw new GeneralSecurityException("No getJavaxHmacName for given hash " + String.valueOf(r3) + " known");
    }

    private static Buffer i(ByteBuffer r3) {
        return r3;
    }

    @Override // com.google.crypto.tink.subtle.prf.StreamingPrf
    public InputStream a(byte[] r3) {
        return new HkdfInputStream(this, r3);
    }
}
