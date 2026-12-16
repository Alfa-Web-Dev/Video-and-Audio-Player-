package com.google.crypto.tink.internal;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.ProtoParametersSerialization;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ParametersParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f39148a;

    public interface ParametersParsingFunction {
        Parameters d(ProtoParametersSerialization r3);
    }

    /* synthetic */ ParametersParser(String r3, m r4) {
        this(r3);
    }

    public static ParametersParser a(final ParametersParsingFunction r3, final String r4) {
        return new AnonymousClass1(r4, r3);
    }

    public final String b() {
        return this.f39148a;
    }

    public abstract Parameters c(ProtoParametersSerialization r3);

    private ParametersParser(String r3) {
        this.f39148a = r3;
    }
}
