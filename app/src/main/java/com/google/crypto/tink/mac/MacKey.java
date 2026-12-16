package com.google.crypto.tink.mac;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.util.Bytes;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MacKey extends Key {
    public MacKey() {
    }

    @Override // com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return d();
    }

    public abstract Bytes c();

    public abstract MacParameters d();
}
