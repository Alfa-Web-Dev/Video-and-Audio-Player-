package com.google.crypto.tink.internal;

import com.google.errorprone.annotations.Immutable;
import java.lang.Enum;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class EnumTypeProtoConverter<E extends Enum<E>, O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f39099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f39100b;

    public static final class Builder<E extends Enum<E>, O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Map f39101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map f39102b;

        /* synthetic */ Builder(b r3) {
            this();
        }

        public Builder a(Enum r3, Object r4) {
            this.f39101a.put(r3, r4);
            this.f39102b.put(r4, r3);
            return this;
        }

        public EnumTypeProtoConverter b() {
            return new EnumTypeProtoConverter(Collections.unmodifiableMap(this.f39101a), Collections.unmodifiableMap(this.f39102b), null);
        }

        private Builder() {
            this.f39101a = new HashMap();
            this.f39102b = new HashMap();
        }
    }

    /* synthetic */ EnumTypeProtoConverter(Map r3, Map r4, b r5) {
        this(r3, r4);
    }

    public static Builder a() {
        return new Builder(null);
    }

    public Object b(Enum r4) {
        Object r3 = this.f39099a.get(r4);
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new GeneralSecurityException("Unable to convert proto enum: " + String.valueOf(r4));
    }

    public Enum c(Object r4) {
        Enum r3 = (Enum) this.f39100b.get(r4);
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new GeneralSecurityException("Unable to convert object enum: " + String.valueOf(r4));
    }

    private EnumTypeProtoConverter(Map r3, Map r4) {
        this.f39099a = r3;
        this.f39100b = r4;
    }
}
