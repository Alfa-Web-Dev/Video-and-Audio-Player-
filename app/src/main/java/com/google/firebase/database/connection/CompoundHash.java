package com.google.firebase.database.connection;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CompoundHash {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f42986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f42987b;

    public CompoundHash(List r3, List r4) {
        if (r3.size() != (r4.size() - 1)) goto L7;
        this.f42986a = r3;
        this.f42987b = r4;
        return;
    L7:
        throw new IllegalArgumentException("Number of posts need to be n-1 for n hashes in CompoundHash");
    }

    public List a() {
        return Collections.unmodifiableList(this.f42987b);
    }

    public List b() {
        return Collections.unmodifiableList(this.f42986a);
    }
}
