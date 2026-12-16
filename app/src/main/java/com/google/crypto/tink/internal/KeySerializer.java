package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.SecretKeyAccess;

/* JADX INFO: loaded from: classes4.dex */
public abstract class KeySerializer<KeyT extends Key> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f39116a;

    public interface KeySerializationFunction<KeyT extends Key> {
        ProtoKeySerialization a(Key r3, SecretKeyAccess r4);
    }

    /* synthetic */ KeySerializer(Class r3, e r4) {
        this(r3);
    }

    public static KeySerializer a(final KeySerializationFunction r3, final Class r4) {
        return new AnonymousClass1(r4, r3);
    }

    public Class b() {
        return this.f39116a;
    }

    public abstract ProtoKeySerialization c(Key r3, SecretKeyAccess r4);

    private KeySerializer(Class r3) {
        this.f39116a = r3;
    }
}
