package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
final class DataCacheKey implements Key {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Key f24638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Key f24639c;

    DataCacheKey(Key r3, Key r4) {
        this.f24638b = r3;
        this.f24639c = r4;
    }

    @Override // com.bumptech.glide.load.Key
    public void b(MessageDigest r3) {
        this.f24638b.b(r3);
        this.f24639c.b(r3);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object r4) {
        if ((r4 instanceof DataCacheKey) == false) goto L10;
        DataCacheKey r5 = (DataCacheKey) r4;
        if (this.f24638b.equals(r5.f24638b) == false) goto L10;
        if (this.f24639c.equals(r5.f24639c) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return (this.f24638b.hashCode() * 31) + this.f24639c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f24638b + ", signature=" + this.f24639c + '}';
    }
}
