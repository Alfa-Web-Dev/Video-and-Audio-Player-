package com.google.firebase.database.core.view;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes4.dex */
public class CacheNode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IndexedNode f43530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f43531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f43532c;

    public CacheNode(IndexedNode r3, boolean r4, boolean r5) {
        this.f43530a = r3;
        this.f43531b = r4;
        this.f43532c = r5;
    }

    public IndexedNode a() {
        return this.f43530a;
    }

    public Node b() {
        return this.f43530a.i();
    }

    public boolean c(ChildKey r3) {
        if (f() == false) goto L7;
        if (this.f43532c == true) goto L7;
        return true;
    L7:
        if (this.f43530a.i().w0(r3) == true) goto L12;
        return false;
    L12:
        return true;
    }

    public boolean d(Path r3) {
        if (r3.isEmpty() == false) goto L13;
        if (f() == true) goto L7;
        return false;
    L7:
        if (this.f43532c == true) goto L14;
        return true;
    L14:
        return false;
    L13:
        return c(r3.s());
    }

    public boolean e() {
        return this.f43532c;
    }

    public boolean f() {
        return this.f43531b;
    }
}
