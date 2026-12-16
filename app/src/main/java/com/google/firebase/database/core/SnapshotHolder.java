package com.google.firebase.database.core;

import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes4.dex */
public class SnapshotHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Node f43311a;

    SnapshotHolder() {
        this.f43311a = EmptyNode.l();
    }

    public Node a(Path r3) {
        return this.f43311a.c(r3);
    }

    public Node b() {
        return this.f43311a;
    }

    public void c(Path r3, Node r4) {
        this.f43311a = this.f43311a.j(r3, r4);
    }

    public SnapshotHolder(Node r3) {
        this.f43311a = r3;
    }
}
