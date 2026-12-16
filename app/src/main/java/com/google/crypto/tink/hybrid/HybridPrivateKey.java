package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.PrivateKey;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public abstract class HybridPrivateKey extends Key implements PrivateKey {
    public HybridPrivateKey() {
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return e().a();
    }

    @Override // com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return d();
    }

    public final Bytes c() {
        return e().c();
    }

    public HybridParameters d() {
        return e().d();
    }

    public abstract HybridPublicKey e();
}
