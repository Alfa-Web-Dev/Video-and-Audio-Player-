package com.google.firebase.database.core;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes4.dex */
public interface RunLoop {
    void a();

    void b(Runnable r3);

    ScheduledFuture c(Runnable r3, long r4);

    void shutdown();
}
