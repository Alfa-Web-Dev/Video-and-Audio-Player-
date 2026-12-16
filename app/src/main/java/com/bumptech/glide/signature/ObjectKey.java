package com.bumptech.glide.signature;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectKey implements Key {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f25569b;

    public ObjectKey(Object r3) {
        this.f25569b = Preconditions.d(r3);
    }

    @Override // com.bumptech.glide.load.Key
    public void b(MessageDigest r3) {
        r3.update(this.f25569b.toString().getBytes(Key.f24562a));
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object r3) {
        if ((r3 instanceof ObjectKey) == true) goto L5;
        return false;
    L5:
        return this.f25569b.equals(((ObjectKey) r3).f25569b);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f25569b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f25569b + '}';
    }
}
