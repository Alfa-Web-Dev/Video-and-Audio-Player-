package com.google.crypto.tink.internal;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.ProtoParametersSerialization;
import com.google.errorprone.annotations.Immutable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class LegacyProtoParameters extends Parameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ProtoParametersSerialization f39128a;

    public LegacyProtoParameters(ProtoParametersSerialization r3) {
        this.f39128a = r3;
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return !this.f39128a.b().equals(ProtoKeySerialization.OutputPrefixType.f38461e);
    }

    public ProtoParametersSerialization b() {
        return this.f39128a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof LegacyProtoParameters) == true) goto L5;
        return false;
    L5:
        ProtoParametersSerialization r5 = ((LegacyProtoParameters) r4).f39128a;
        if (this.f39128a.b().equals(r5.b()) == true) goto L8;
    L13:
        return false;
    L8:
        if (this.f39128a.c().equals(r5.c()) == false) goto L13;
        if (this.f39128a.d().equals(r5.d()) == false) goto L13;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.f39128a.c(), this.f39128a.d(), this.f39128a.b()});
    }

    public String toString() {
        return String.format("(typeUrl=%s, outputPrefixType=%s)", new Object[]{this.f39128a.c(), this.f39128a.b()});
    }
}
