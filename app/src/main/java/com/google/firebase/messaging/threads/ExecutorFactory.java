package com.google.firebase.messaging.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes4.dex */
public interface ExecutorFactory {
    ExecutorService a(ThreadFactory r3, ThreadPriority r4);
}
