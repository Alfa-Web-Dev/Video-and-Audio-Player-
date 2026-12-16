package com.google.crypto.tink;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class ProtoParametersSerialization {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteString f38465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f38466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ProtoKeySerialization.OutputPrefixType f38467c;

    private ProtoParametersSerialization(ByteString r3, String r4, ProtoKeySerialization.OutputPrefixType r5) {
        this.f38465a = r3;
        this.f38466b = r4;
        this.f38467c = r5;
    }

    public static ProtoParametersSerialization a(String r3, ProtoKeySerialization.OutputPrefixType r4, ByteString r5) {
        com.google.crypto.tink.internal.Util.b(r3);
        return new ProtoParametersSerialization(r5, r3, r4);
    }

    public ProtoKeySerialization.OutputPrefixType b() {
        return this.f38467c;
    }

    public String c() {
        return this.f38466b;
    }

    public ByteString d() {
        return this.f38465a;
    }
}
