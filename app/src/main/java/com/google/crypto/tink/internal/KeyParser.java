package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.ProtoKeySerialization;
import com.google.crypto.tink.SecretKeyAccess;

/* JADX INFO: loaded from: classes4.dex */
public abstract class KeyParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f39114a;

    public interface KeyParsingFunction {
        Key c(ProtoKeySerialization r3, SecretKeyAccess r4);
    }

    /* synthetic */ KeyParser(String r3, d r4) {
        this(r3);
    }

    public static KeyParser a(final KeyParsingFunction r3, final String r4) {
        return new AnonymousClass1(r4, r3);
    }

    public final String b() {
        return this.f39114a;
    }

    public abstract Key c(ProtoKeySerialization r3, SecretKeyAccess r4);

    private KeyParser(String r3) {
        this.f39114a = r3;
    }
}
