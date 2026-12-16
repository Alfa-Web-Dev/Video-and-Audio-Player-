package com.google.firebase.database.core;

/* JADX INFO: loaded from: classes4.dex */
public final class Tag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f43389a;

    public Tag(long r3) {
        this.f43389a = r3;
    }

    public long a() {
        return this.f43389a;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L14:
        return false;
    L8:
        if (Tag.class != r7.getClass()) goto L14;
        if (this.f43389a == ((Tag) r7).f43389a) goto L13;
        return false;
    L13:
        return true;
    }

    public int hashCode() {
        long r3 = this.f43389a;
        return (int) (r3 ^ (r3 >>> 32));
    }

    public String toString() {
        return "Tag{tagNumber=" + this.f43389a + '}';
    }
}
