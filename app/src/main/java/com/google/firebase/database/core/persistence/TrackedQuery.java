package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.view.QuerySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class TrackedQuery {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f43468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final QuerySpec f43469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f43470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f43471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f43472e;

    public TrackedQuery(long r3, QuerySpec r4, long r5, boolean r6, boolean r7) {
        this.f43468a = r3;
        if (r4.g() == true) goto L5;
    L9:
        this.f43469b = r4;
        this.f43470c = r5;
        this.f43471d = r6;
        this.f43472e = r7;
        return;
    L5:
        if (r4.f() == true) goto L9;
        throw new IllegalArgumentException("Can't create TrackedQuery for a non-default query that loads all data");
    }

    public TrackedQuery a(boolean r9) {
        return new TrackedQuery(this.f43468a, this.f43469b, this.f43470c, this.f43471d, r9);
    }

    public TrackedQuery b() {
        return new TrackedQuery(this.f43468a, this.f43469b, this.f43470c, true, this.f43472e);
    }

    public TrackedQuery c(long r9) {
        return new TrackedQuery(this.f43468a, this.f43469b, r9, this.f43471d, this.f43472e);
    }

    public boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L21:
        return false;
    L8:
        if (r7.getClass() != TrackedQuery.class) goto L21;
        TrackedQuery r8 = (TrackedQuery) r7;
        if (this.f43468a != r8.f43468a) goto L21;
        if (this.f43469b.equals(r8.f43469b) == false) goto L21;
        if (this.f43470c != r8.f43470c) goto L21;
        if (this.f43471d != r8.f43471d) goto L21;
        if (this.f43472e != r8.f43472e) goto L21;
        return true;
    }

    public int hashCode() {
        return (((((((Long.valueOf(this.f43468a).hashCode() * 31) + this.f43469b.hashCode()) * 31) + Long.valueOf(this.f43470c).hashCode()) * 31) + Boolean.valueOf(this.f43471d).hashCode()) * 31) + Boolean.valueOf(this.f43472e).hashCode();
    }

    public String toString() {
        return "TrackedQuery{id=" + this.f43468a + ", querySpec=" + this.f43469b + ", lastUse=" + this.f43470c + ", complete=" + this.f43471d + ", active=" + this.f43472e + "}";
    }
}
