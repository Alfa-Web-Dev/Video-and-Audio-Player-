package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.Node;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public interface PersistenceStorageEngine {
    List a();

    void b();

    void beginTransaction();

    void c(long r3);

    void d(Path r3, Node r4, long r5);

    void e(Path r3, CompoundWrite r4, long r5);

    void endTransaction();

    void f(Path r3, Node r4);

    Set g(long r3);

    void h(long r3, Set r4, Set r5);

    void i(long r3);

    void j(Path r3, CompoundWrite r4);

    Set k(Set r3);

    void l(long r3);

    void m(TrackedQuery r3);

    long n();

    void o(Path r3, PruneForest r4);

    Node p(Path r3);

    void q(long r3, Set r4);

    void r(Path r3, Node r4);

    List s();

    void setTransactionSuccessful();
}
