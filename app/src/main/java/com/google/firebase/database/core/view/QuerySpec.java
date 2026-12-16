package com.google.firebase.database.core.view;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.Index;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class QuerySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f43571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final QueryParams f43572b;

    public QuerySpec(Path r3, QueryParams r4) {
        this.f43571a = r3;
        this.f43572b = r4;
    }

    public static QuerySpec a(Path r3) {
        return new QuerySpec(r3, QueryParams.f43558i);
    }

    public static QuerySpec b(Path r3, Map r4) {
        return new QuerySpec(r3, QueryParams.a(r4));
    }

    public Index c() {
        return this.f43572b.b();
    }

    public QueryParams d() {
        return this.f43572b;
    }

    public Path e() {
        return this.f43571a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (QuerySpec.class != r5.getClass()) goto L17;
        QuerySpec r6 = (QuerySpec) r5;
        if (this.f43571a.equals(r6.f43571a) == true) goto L14;
        return false;
    L14:
        if (this.f43572b.equals(r6.f43572b) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public boolean f() {
        return this.f43572b.m();
    }

    public boolean g() {
        return this.f43572b.o();
    }

    public int hashCode() {
        return (this.f43571a.hashCode() * 31) + this.f43572b.hashCode();
    }

    public String toString() {
        return this.f43571a + ":" + this.f43572b;
    }
}
