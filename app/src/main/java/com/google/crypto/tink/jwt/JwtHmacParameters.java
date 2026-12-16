package com.google.crypto.tink.jwt;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public class JwtHmacParameters extends JwtMacParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KidStrategy f39252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Algorithm f39253c;

    @Immutable
    public static final class Algorithm {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Algorithm f39254b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Algorithm f39255c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Algorithm f39256d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39257a;

        static {
            f39254b = new Algorithm("HS256");
            f39255c = new Algorithm("HS384");
            f39256d = new Algorithm("HS512");
        }

        private Algorithm(String r3) {
            this.f39257a = r3;
        }

        public String a() {
            return this.f39257a;
        }

        public String toString() {
            return this.f39257a;
        }
    }

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Optional f39258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Optional f39259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Optional f39260c;

        /* synthetic */ Builder(y0 r3) {
            this();
        }

        public JwtHmacParameters a() {
            if (this.f39258a.isPresent() == false) goto L19;
            if (this.f39260c.isPresent() == false) goto L17;
            if (this.f39259b.isPresent() == false) goto L15;
            if (((Integer) this.f39258a.get()).intValue() < 16) goto L13;
            return new JwtHmacParameters(((Integer) this.f39258a.get()).intValue(), (KidStrategy) this.f39259b.get(), (Algorithm) this.f39260c.get(), null);
        L13:
            throw new GeneralSecurityException("Key size must be at least 16 bytes");
        L15:
            throw new GeneralSecurityException("KidStrategy must be set");
        L17:
            throw new GeneralSecurityException("Algorithm must be set");
        L19:
            throw new GeneralSecurityException("Key Size must be set");
        }

        public Builder b(Algorithm r3) {
            this.f39260c = Optional.of(r3);
            return this;
        }

        public Builder c(int r3) {
            this.f39258a = Optional.of(Integer.valueOf(r3));
            return this;
        }

        public Builder d(KidStrategy r3) {
            this.f39259b = Optional.of(r3);
            return this;
        }

        private Builder() {
            this.f39258a = Optional.empty();
            this.f39259b = Optional.empty();
            this.f39260c = Optional.empty();
        }
    }

    @Immutable
    public static final class KidStrategy {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final KidStrategy f39261b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final KidStrategy f39262c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final KidStrategy f39263d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39264a;

        static {
            f39261b = new KidStrategy("BASE64_ENCODED_KEY_ID");
            f39262c = new KidStrategy("IGNORED");
            f39263d = new KidStrategy("CUSTOM");
        }

        private KidStrategy(String r3) {
            this.f39264a = r3;
        }

        public String toString() {
            return this.f39264a;
        }
    }

    /* synthetic */ JwtHmacParameters(int r3, KidStrategy r4, Algorithm r5, y0 r6) {
        this(r3, r4, r5);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.f39252b.equals(KidStrategy.f39261b);
    }

    public Algorithm c() {
        return this.f39253c;
    }

    public int d() {
        return this.f39251a;
    }

    public KidStrategy e() {
        return this.f39252b;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof JwtHmacParameters) == true) goto L5;
        return false;
    L5:
        JwtHmacParameters r5 = (JwtHmacParameters) r4;
        if (r5.f39251a == this.f39251a) goto L8;
    L13:
        return false;
    L8:
        if (r5.f39252b.equals(this.f39252b) == false) goto L13;
        if (r5.f39253c.equals(this.f39253c) == false) goto L13;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{JwtHmacParameters.class, Integer.valueOf(this.f39251a), this.f39252b, this.f39253c});
    }

    public String toString() {
        return "JWT HMAC Parameters (kidStrategy: " + String.valueOf(this.f39252b) + ", Algorithm " + String.valueOf(this.f39253c) + ", and " + this.f39251a + "-byte key)";
    }

    private JwtHmacParameters(int r3, KidStrategy r4, Algorithm r5) {
        this.f39251a = r3;
        this.f39252b = r4;
        this.f39253c = r5;
    }
}
