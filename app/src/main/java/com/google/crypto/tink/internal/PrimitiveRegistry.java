package com.google.crypto.tink.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeysetHandleInterface;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class PrimitiveRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f39163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f39164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f39165c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f39166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f39167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f39168c;

        /* synthetic */ Builder(t r3) {
            this();
        }

        static /* bridge */ /* synthetic */ Map a(Builder r3) {
            return r3.f39166a;
        }

        static /* bridge */ /* synthetic */ Map b(Builder r3) {
            return r3.f39167b;
        }

        static /* bridge */ /* synthetic */ boolean c(Builder r3) {
            return r3.f39168c;
        }

        public PrimitiveRegistry d() {
            return new PrimitiveRegistry(this, null);
        }

        public Builder e(PrimitiveConstructor r5) {
            if (r5 == null) goto L15;
            PrimitiveConstructorIndex r3 = new PrimitiveConstructorIndex(r5.c(), r5.d(), null);
            if (this.f39166a.containsKey(r3) == false) goto L12;
            PrimitiveConstructor r4 = (PrimitiveConstructor) this.f39166a.get(r3);
            if (r4.equals(r5) == false) goto L11;
            if (r5.equals(r4) == false) goto L11;
            return this;
        L11:
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: " + String.valueOf(r3));
        L12:
            this.f39166a.put(r3, r5);
            return this;
        L15:
            throw new NullPointerException("primitive constructor must be non-null");
        }

        public Builder f(PrimitiveWrapper r4) {
            if (r4 == null) goto L15;
            Class r3 = r4.a();
            if (this.f39167b.containsKey(r3) == false) goto L12;
            PrimitiveWrapper r5 = (PrimitiveWrapper) this.f39167b.get(r3);
            if (r5.equals(r4) == false) goto L11;
            if (r4.equals(r5) == false) goto L11;
            return this;
        L11:
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type" + String.valueOf(r3));
        L12:
            this.f39167b.put(r3, r4);
            return this;
        L15:
            throw new NullPointerException("wrapper must be non-null");
        }

        /* synthetic */ Builder(PrimitiveRegistry r3, t r4) {
            this(r3);
        }

        private Builder() {
            this.f39168c = false;
            this.f39166a = new HashMap();
            this.f39167b = new HashMap();
        }

        private Builder(PrimitiveRegistry r3) {
            this.f39168c = false;
            this.f39166a = new HashMap(PrimitiveRegistry.b(r3));
            this.f39167b = new HashMap(PrimitiveRegistry.c(r3));
        }
    }

    private static final class PrimitiveConstructorIndex {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f39169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f39170b;

        /* synthetic */ PrimitiveConstructorIndex(Class r3, Class r4, t r5) {
            this(r3, r4);
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof PrimitiveConstructorIndex) == true) goto L5;
            return false;
        L5:
            PrimitiveConstructorIndex r5 = (PrimitiveConstructorIndex) r4;
            if (r5.f39169a.equals(this.f39169a) == true) goto L8;
        L11:
            return false;
        L8:
            if (r5.f39170b.equals(this.f39170b) == false) goto L11;
            return true;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.f39169a, this.f39170b});
        }

        public String toString() {
            return this.f39169a.getSimpleName() + " with primitive type: " + this.f39170b.getSimpleName();
        }

        private PrimitiveConstructorIndex(Class r3, Class r4) {
            this.f39169a = r3;
            this.f39170b = r4;
        }
    }

    /* synthetic */ PrimitiveRegistry(Builder r3, t r4) {
        this(r3);
    }

    public static /* synthetic */ Object a(PrimitiveRegistry r3, PrimitiveWrapper r4, KeysetHandleInterface.Entry r5) {
        r3.getClass();
        return r3.f(r5.getKey(), r4.c());
    }

    static /* bridge */ /* synthetic */ Map b(PrimitiveRegistry r3) {
        return r3.f39163a;
    }

    static /* bridge */ /* synthetic */ Map c(PrimitiveRegistry r3) {
        return r3.f39164b;
    }

    public static Builder d() {
        return new Builder(null);
    }

    public static Builder e(PrimitiveRegistry r3) {
        return new Builder(r3, null);
    }

    private Object g(Key r4, Class r5) {
        PrimitiveConstructorIndex r3 = new PrimitiveConstructorIndex(r4.getClass(), r5, null);
        if (this.f39163a.containsKey(r3) == false) goto L7;
        return ((PrimitiveConstructor) this.f39163a.get(r3)).a(r4);
    L7:
        throw new GeneralSecurityException("No PrimitiveConstructor for " + String.valueOf(r3) + " available, see https://developers.google.com/tink/faq/registration_errors");
    }

    private Object i(KeysetHandleInterface r3, final PrimitiveWrapper r4) {
        return r4.b(r3, new s(this, r4));
    }

    public Object f(Key r3, Class r4) {
        if (this.f39165c == false) goto L9;
        if ((r3 instanceof LegacyProtoKey) == false) goto L9;
        return g(MutableSerializationRegistry.c().f(((LegacyProtoKey) r3).e(InsecureSecretKeyAccess.a()), InsecureSecretKeyAccess.a()), r4);
    L9:
        return g(r3, r4);
    }

    public Object h(KeysetHandleInterface r3, Class r4) {
        if (this.f39164b.containsKey(r4) == false) goto L7;
        return i(r3, (PrimitiveWrapper) this.f39164b.get(r4));
    L7:
        throw new GeneralSecurityException("No wrapper found for " + String.valueOf(r4));
    }

    private PrimitiveRegistry(Builder r3) {
        this.f39163a = new HashMap(Builder.a(r3));
        this.f39164b = new HashMap(Builder.b(r3));
        this.f39165c = Builder.c(r3);
    }
}
