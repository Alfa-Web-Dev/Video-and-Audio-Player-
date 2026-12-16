package com.google.firebase.database;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.SnapshotHolder;
import com.google.firebase.database.core.ValidationPath;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Node;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class MutableData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SnapshotHolder f42870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f42871b;

    /* JADX INFO: renamed from: com.google.firebase.database.MutableData$1, reason: invalid class name */
    class AnonymousClass1 implements Iterable<MutableData> {
        @Override // java.lang.Iterable
        public Iterator<MutableData> iterator() {
            return new C01911(this);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.database.MutableData$2, reason: invalid class name */
    class AnonymousClass2 implements Iterable<MutableData> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f42873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MutableData f42874b;

        @Override // java.lang.Iterable
        public Iterator<MutableData> iterator() {
            return new AnonymousClass1(this);
        }
    }

    /* synthetic */ MutableData(SnapshotHolder r3, Path r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    static /* synthetic */ SnapshotHolder a(MutableData r3) {
        return r3.f42870a;
    }

    static /* synthetic */ Path b(MutableData r3) {
        return r3.f42871b;
    }

    Node c() {
        return this.f42870a.a(this.f42871b);
    }

    public Object d() {
        return c().getValue();
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof MutableData) == false) goto L10;
        MutableData r4 = (MutableData) r3;
        if (this.f42870a.equals(r4.f42870a) == true) goto L7;
        return false;
    L7:
        if (this.f42871b.equals(r4.f42871b) == false) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    public String toString() {
        ChildKey r3 = this.f42871b.s();
        StringBuilder r4 = new StringBuilder();
        r4.append("MutableData { key = ");
        if (r3 == null) goto L5;
        String r5 = r3.d();
    L6:
        r4.append(r5);
        r4.append(", value = ");
        r4.append(this.f42870a.b().r(true));
        r4.append(" }");
        return r4.toString();
    L5:
        r5 = "<none>";
        goto L6
    }

    MutableData(Node r3) {
        this(new SnapshotHolder(r3), new Path(""));
    }

    private MutableData(SnapshotHolder r3, Path r4) {
        this.f42870a = r3;
        this.f42871b = r4;
        ValidationPath.g(r4, d());
    }
}
