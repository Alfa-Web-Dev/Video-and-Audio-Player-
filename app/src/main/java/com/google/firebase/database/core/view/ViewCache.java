package com.google.firebase.database.core.view;

import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes4.dex */
public class ViewCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CacheNode f43580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CacheNode f43581b;

    public ViewCache(CacheNode r3, CacheNode r4) {
        this.f43580a = r3;
        this.f43581b = r4;
    }

    public Node a() {
        if (this.f43580a.f() == true) goto L5;
        return null;
    L5:
        return this.f43580a.b();
    }

    public Node b() {
        if (this.f43581b.f() == true) goto L5;
        return null;
    L5:
        return this.f43581b.b();
    }

    public CacheNode c() {
        return this.f43580a;
    }

    public CacheNode d() {
        return this.f43581b;
    }

    public ViewCache e(IndexedNode r3, boolean r4, boolean r5) {
        return new ViewCache(new CacheNode(r3, r4, r5), this.f43581b);
    }

    public ViewCache f(IndexedNode r4, boolean r5, boolean r6) {
        return new ViewCache(this.f43580a, new CacheNode(r4, r5, r6));
    }
}
