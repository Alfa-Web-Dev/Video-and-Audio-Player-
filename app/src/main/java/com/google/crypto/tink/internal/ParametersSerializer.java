package com.google.crypto.tink.internal;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.ProtoParametersSerialization;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ParametersSerializer<ParametersT extends Parameters> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f39150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f39151b;

    public interface ParametersSerializationFunction<ParametersT extends Parameters> {
        ProtoParametersSerialization b(Parameters r3);
    }

    /* synthetic */ ParametersSerializer(Class r3, Class r4, n r5) {
        this(r3, r4);
    }

    public static ParametersSerializer a(final ParametersSerializationFunction r3, final Class r4) {
        final Class<ProtoParametersSerialization> r5 = ProtoParametersSerialization.class;
        return new AnonymousClass1(r4, r5, r3);
    }

    public Class b() {
        return this.f39150a;
    }

    public abstract ProtoParametersSerialization c(Parameters r3);

    private ParametersSerializer(Class r3, Class r4) {
        this.f39150a = r3;
        this.f39151b = r4;
    }
}
