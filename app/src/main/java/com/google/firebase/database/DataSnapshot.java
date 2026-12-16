package com.google.firebase.database;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.encoding.CustomClassMapper;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class DataSnapshot {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IndexedNode f42811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DatabaseReference f42812b;

    DataSnapshot(DatabaseReference r3, IndexedNode r4) {
        this.f42811a = r4;
        this.f42812b = r3;
    }

    static /* synthetic */ DatabaseReference a(DataSnapshot r3) {
        return r3.f42812b;
    }

    public DataSnapshot b(String r4) {
        return new DataSnapshot(this.f42812b.l(r4), IndexedNode.e(this.f42811a.i().c(new Path(r4))));
    }

    public boolean c() {
        return !this.f42811a.i().isEmpty();
    }

    public Iterable d() {
        final Iterator<NamedNode> r3 = this.f42811a.iterator();
        return new AnonymousClass1(this, r3);
    }

    public String e() {
        return this.f42812b.m();
    }

    public DatabaseReference f() {
        return this.f42812b;
    }

    public Object g() {
        return this.f42811a.i().getValue();
    }

    public Object h(Class r3) {
        return CustomClassMapper.i(this.f42811a.i().getValue(), r3);
    }

    public Object i(boolean r3) {
        return this.f42811a.i().r(r3);
    }

    public String toString() {
        return "DataSnapshot { key = " + this.f42812b.m() + ", value = " + this.f42811a.i().r(true) + " }";
    }
}
