package com.bumptech.glide.load;

import androidx.collection.ArrayMap;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class Options implements Key {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayMap f24569b;

    public Options() {
        this.f24569b = new CachedHashCodeArrayMap();
    }

    private static void g(Option r3, Object r4, MessageDigest r5) {
        r3.g(r4, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.Key
    public void b(MessageDigest r4) {
        int r3 = 0;
    L4:
        if (r3 >= this.f24569b.size()) goto L6;
        g((Option) this.f24569b.keyAt(r3), this.f24569b.valueAt(r3), r4);
        r3 = r3 + 1;
        goto L4
    }

    public Object c(Option r3) {
        if (this.f24569b.containsKey(r3) == false) goto L7;
        return this.f24569b.get(r3);
    L7:
        return r3.c();
    }

    public void d(Options r3) {
        this.f24569b.putAll(r3.f24569b);
    }

    public Options e(Option r3) {
        this.f24569b.remove(r3);
        return this;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object r3) {
        if ((r3 instanceof Options) == true) goto L5;
        return false;
    L5:
        return this.f24569b.equals(((Options) r3).f24569b);
    }

    public Options f(Option r3, Object r4) {
        this.f24569b.put(r3, r4);
        return this;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f24569b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f24569b + '}';
    }
}
