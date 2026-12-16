package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class LegacyProtoKey extends Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ProtoKeySerialization f39125a;

    @Immutable
    private static class LegacyProtoParametersNotForCreation extends Parameters {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ProtoKeySerialization.OutputPrefixType f39127b;

        /* synthetic */ LegacyProtoParametersNotForCreation(String r3, ProtoKeySerialization.OutputPrefixType r4, f r5) {
            this(r3, r4);
        }

        @Override // com.google.crypto.tink.Parameters
        public boolean a() {
            if (this.f39127b == ProtoKeySerialization.OutputPrefixType.f38461e) goto L6;
            return true;
        L6:
            return false;
        }

        public String toString() {
            return String.format("(typeUrl=%s, outputPrefixType=%s)", new Object[]{this.f39126a, this.f39127b.toString()});
        }

        private LegacyProtoParametersNotForCreation(String r3, ProtoKeySerialization.OutputPrefixType r4) {
            this.f39126a = r3;
            this.f39127b = r4;
        }
    }

    public LegacyProtoKey(ProtoKeySerialization r3, SecretKeyAccess r4) {
        f(r3, r4);
        this.f39125a = r3;
    }

    private static Bytes c(ProtoKeySerialization r3) {
        if (r3.d().equals(ProtoKeySerialization.OutputPrefixType.f38461e) == false) goto L7;
        return Bytes.a(new byte[0]);
    L7:
        if (r3.d().equals(ProtoKeySerialization.OutputPrefixType.f38459c) == false) goto L11;
        return OutputPrefixUtil.b(r3.b().intValue());
    L11:
        if (r3.d().equals(ProtoKeySerialization.OutputPrefixType.f38460d) == true) goto L18;
        if (r3.d().equals(ProtoKeySerialization.OutputPrefixType.f38462f) == true) goto L18;
        throw new GeneralSecurityException("Unknown output prefix type");
    L18:
        return OutputPrefixUtil.a(r3.b().intValue());
    }

    private static void f(ProtoKeySerialization r3, SecretKeyAccess r4) {
        if (r3.c().equals(ProtoKeySerialization.KeyMaterialType.f38453c) == false) goto L5;
    L8:
        SecretKeyAccess.b(r4);
        return;
    L5:
        if (r3.c().equals(ProtoKeySerialization.KeyMaterialType.f38454d) == true) goto L8;
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f39125a.b();
    }

    @Override // com.google.crypto.tink.Key
    public Parameters b() {
        return new LegacyProtoParametersNotForCreation(this.f39125a.e(), this.f39125a.d(), null);
    }

    public Bytes d() {
        return c(this.f39125a);
    }

    public ProtoKeySerialization e(SecretKeyAccess r3) {
        f(this.f39125a, r3);
        return this.f39125a;
    }
}
