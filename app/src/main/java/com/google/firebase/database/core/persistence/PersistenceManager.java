package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.view.CacheNode;
import com.google.firebase.database.core.view.QuerySpec;
import com.google.firebase.database.snapshot.Node;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public interface PersistenceManager {
    List a();

    void b();

    void c(long r3);

    void d(Path r3, Node r4, long r5);

    void e(Path r3, CompoundWrite r4, long r5);

    void f(QuerySpec r3, Set r4);

    Object g(Callable r3);

    void h(QuerySpec r3);

    void i(QuerySpec r3);

    void j(Path r3, CompoundWrite r4);

    void k(QuerySpec r3, Node r4);

    void l(Path r3, CompoundWrite r4);

    CacheNode m(QuerySpec r3);

    void n(QuerySpec r3, Set r4, Set r5);

    void o(QuerySpec r3);

    void p(Path r3, Node r4);
}
