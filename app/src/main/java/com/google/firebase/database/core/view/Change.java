package com.google.firebase.database.core.view;

import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes4.dex */
public class Change {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Event.EventType f43536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IndexedNode f43537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IndexedNode f43538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ChildKey f43539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ChildKey f43540e;

    private Change(Event.EventType r3, IndexedNode r4, ChildKey r5, ChildKey r6, IndexedNode r7) {
        this.f43536a = r3;
        this.f43537b = r4;
        this.f43539d = r5;
        this.f43540e = r6;
        this.f43538c = r7;
    }

    public static Change b(ChildKey r6, IndexedNode r7) {
        return new Change(Event.EventType.f43546b, r7, r6, null, null);
    }

    public static Change c(ChildKey r3, Node r4) {
        return b(r3, IndexedNode.e(r4));
    }

    public static Change d(ChildKey r6, IndexedNode r7, IndexedNode r8) {
        return new Change(Event.EventType.f43548d, r7, r6, null, r8);
    }

    public static Change e(ChildKey r3, Node r4, Node r5) {
        return d(r3, IndexedNode.e(r4), IndexedNode.e(r5));
    }

    public static Change f(ChildKey r6, IndexedNode r7) {
        return new Change(Event.EventType.f43547c, r7, r6, null, null);
    }

    public static Change g(ChildKey r6, IndexedNode r7) {
        return new Change(Event.EventType.f43545a, r7, r6, null, null);
    }

    public static Change h(ChildKey r3, Node r4) {
        return g(r3, IndexedNode.e(r4));
    }

    public static Change n(IndexedNode r6) {
        return new Change(Event.EventType.f43549e, r6, null, null, null);
    }

    public Change a(ChildKey r7) {
        return new Change(this.f43536a, this.f43537b, this.f43539d, r7, this.f43538c);
    }

    public ChildKey i() {
        return this.f43539d;
    }

    public Event.EventType j() {
        return this.f43536a;
    }

    public IndexedNode k() {
        return this.f43537b;
    }

    public IndexedNode l() {
        return this.f43538c;
    }

    public ChildKey m() {
        return this.f43540e;
    }

    public String toString() {
        return "Change: " + this.f43536a + " " + this.f43539d;
    }
}
