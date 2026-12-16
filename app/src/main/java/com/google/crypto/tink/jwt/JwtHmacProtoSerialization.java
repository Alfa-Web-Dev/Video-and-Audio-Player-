package com.google.crypto.tink.jwt;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.LowLevelCryptoCaller;
import com.google.crypto.tink.internal.KeyParser;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.ParametersParser;
import com.google.crypto.tink.internal.ParametersSerializer;

/* JADX INFO: loaded from: classes4.dex */
@LowLevelCryptoCaller
@AccessesPartialKey
final class JwtHmacProtoSerialization {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ParametersSerializer f39265a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ParametersParser f39266b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final KeySerializer f39267c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final KeyParser f39268d = null;

    static {
        f39265a = ParametersSerializer.a(new z0(), JwtHmacParameters.class);
        f39266b = ParametersParser.a(new a1(), "type.googleapis.com/google.crypto.tink.JwtHmacKey");
        f39267c = KeySerializer.a(new b1(), JwtHmacKey.class);
        f39268d = KeyParser.a(new c1(), "type.googleapis.com/google.crypto.tink.JwtHmacKey");
    }
}
