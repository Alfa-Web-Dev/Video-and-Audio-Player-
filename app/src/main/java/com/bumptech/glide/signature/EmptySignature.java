package com.bumptech.glide.signature;

import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class EmptySignature implements Key {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final EmptySignature f25565b = null;

    static {
        f25565b = new EmptySignature();
    }

    private EmptySignature() {
    }

    public static EmptySignature c() {
        return f25565b;
    }

    @Override // com.bumptech.glide.load.Key
    public void b(MessageDigest r3) {
    }

    public String toString() {
        return "EmptySignature";
    }
}
