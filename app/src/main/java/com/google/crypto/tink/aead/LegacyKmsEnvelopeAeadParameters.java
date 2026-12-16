package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class LegacyKmsEnvelopeAeadParameters extends AeadParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Variant f38639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f38640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DekParsingStrategy f38641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AeadParameters f38642d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Variant f38643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f38644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private DekParsingStrategy f38645c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private AeadParameters f38646d;

        /* synthetic */ Builder(y1 r3) {
            this();
        }

        private static boolean b(DekParsingStrategy r3, AeadParameters r4) {
            if (r3.equals(DekParsingStrategy.f38647b) == false) goto L8;
            if ((r4 instanceof AesGcmParameters) == false) goto L8;
            return true;
        L8:
            if (r3.equals(DekParsingStrategy.f38649d) == false) goto L13;
            if ((r4 instanceof ChaCha20Poly1305Parameters) == false) goto L13;
            return true;
        L13:
            if (r3.equals(DekParsingStrategy.f38648c) == false) goto L18;
            if ((r4 instanceof XChaCha20Poly1305Parameters) == false) goto L18;
            return true;
        L18:
            if (r3.equals(DekParsingStrategy.f38650e) == false) goto L23;
            if ((r4 instanceof AesCtrHmacAeadParameters) == false) goto L23;
            return true;
        L23:
            if (r3.equals(DekParsingStrategy.f38651f) == false) goto L28;
            if ((r4 instanceof AesEaxParameters) == false) goto L28;
            return true;
        L28:
            if (r3.equals(DekParsingStrategy.f38652g) == true) goto L30;
            return false;
        L30:
            if ((r4 instanceof AesGcmSivParameters) == false) goto L34;
            return true;
        L34:
            return false;
        }

        public LegacyKmsEnvelopeAeadParameters a() {
            if (this.f38643a != null) goto L6;
            this.f38643a = Variant.f38655c;
        L6:
            if (this.f38644b == null) goto L26;
            if (this.f38645c == null) goto L24;
            AeadParameters r3 = this.f38646d;
            if (r3 == null) goto L22;
            if (r3.a() == true) goto L20;
            if (b(this.f38645c, this.f38646d) == false) goto L18;
            return new LegacyKmsEnvelopeAeadParameters(this.f38643a, this.f38644b, this.f38645c, this.f38646d, null);
        L18:
            throw new GeneralSecurityException("Cannot use parsing strategy " + this.f38645c.toString() + " when new keys are picked according to " + String.valueOf(this.f38646d) + ".");
        L20:
            throw new GeneralSecurityException("dekParametersForNewKeys must not have ID Requirements");
        L22:
            throw new GeneralSecurityException("dekParametersForNewKeys must be set");
        L24:
            throw new GeneralSecurityException("dekParsingStrategy must be set");
        L26:
            throw new GeneralSecurityException("kekUri must be set");
        }

        public Builder c(AeadParameters r3) {
            this.f38646d = r3;
            return this;
        }

        public Builder d(DekParsingStrategy r3) {
            this.f38645c = r3;
            return this;
        }

        public Builder e(String r3) {
            this.f38644b = r3;
            return this;
        }

        public Builder f(Variant r3) {
            this.f38643a = r3;
            return this;
        }

        private Builder() {
        }
    }

    @Immutable
    public static final class DekParsingStrategy {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final DekParsingStrategy f38647b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final DekParsingStrategy f38648c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final DekParsingStrategy f38649d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final DekParsingStrategy f38650e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final DekParsingStrategy f38651f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final DekParsingStrategy f38652g = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38653a;

        static {
            f38647b = new DekParsingStrategy("ASSUME_AES_GCM");
            f38648c = new DekParsingStrategy("ASSUME_XCHACHA20POLY1305");
            f38649d = new DekParsingStrategy("ASSUME_CHACHA20POLY1305");
            f38650e = new DekParsingStrategy("ASSUME_AES_CTR_HMAC");
            f38651f = new DekParsingStrategy("ASSUME_AES_EAX");
            f38652g = new DekParsingStrategy("ASSUME_AES_GCM_SIV");
        }

        private DekParsingStrategy(String r3) {
            this.f38653a = r3;
        }

        public String toString() {
            return this.f38653a;
        }
    }

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f38654b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f38655c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38656a;

        static {
            f38654b = new Variant("TINK");
            f38655c = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f38656a = r3;
        }

        public String toString() {
            return this.f38656a;
        }
    }

    /* synthetic */ LegacyKmsEnvelopeAeadParameters(Variant r3, String r4, DekParsingStrategy r5, AeadParameters r6, y1 r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f38639a == Variant.f38655c) goto L6;
        return true;
    L6:
        return false;
    }

    public AeadParameters c() {
        return this.f38642d;
    }

    public String d() {
        return this.f38640b;
    }

    public Variant e() {
        return this.f38639a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof LegacyKmsEnvelopeAeadParameters) == true) goto L5;
        return false;
    L5:
        LegacyKmsEnvelopeAeadParameters r5 = (LegacyKmsEnvelopeAeadParameters) r4;
        if (r5.f38641c.equals(this.f38641c) == true) goto L8;
    L15:
        return false;
    L8:
        if (r5.f38642d.equals(this.f38642d) == false) goto L15;
        if (r5.f38640b.equals(this.f38640b) == false) goto L15;
        if (r5.f38639a.equals(this.f38639a) == false) goto L15;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{LegacyKmsEnvelopeAeadParameters.class, this.f38640b, this.f38641c, this.f38642d, this.f38639a});
    }

    public String toString() {
        return "LegacyKmsEnvelopeAead Parameters (kekUri: " + this.f38640b + ", dekParsingStrategy: " + String.valueOf(this.f38641c) + ", dekParametersForNewKeys: " + String.valueOf(this.f38642d) + ", variant: " + String.valueOf(this.f38639a) + ")";
    }

    private LegacyKmsEnvelopeAeadParameters(Variant r3, String r4, DekParsingStrategy r5, AeadParameters r6) {
        this.f38639a = r3;
        this.f38640b = r4;
        this.f38641c = r5;
        this.f38642d = r6;
    }
}
