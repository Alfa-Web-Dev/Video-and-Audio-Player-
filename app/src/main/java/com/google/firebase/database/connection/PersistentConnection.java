package com.google.firebase.database.connection;

import com.google.android.gms.tasks.Task;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface PersistentConnection {

    public interface Delegate {
        void a(boolean r3);

        void b();

        void c(List r3, List r4, Long r5);

        void d();

        void e(List r3, Object r4, boolean r5, Long r6);

        void f(Map r3);
    }

    void a(List r3, Map r4, ListenHashProvider r5, Long r6, RequestResultCallback r7);

    void c(List r3, Map r4);

    Task d(List r3, Map r4);

    void e();

    void g(List r3, Map r4, RequestResultCallback r5);

    void h(List r3, Object r4, RequestResultCallback r5);

    void initialize();

    void j(List r3, RequestResultCallback r4);

    void l(List r3, Map r4, RequestResultCallback r5);

    void n(List r3, Object r4, String r5, RequestResultCallback r6);

    void o(String r3);

    void p(String r3);

    void q(List r3, Object r4, RequestResultCallback r5);
}
